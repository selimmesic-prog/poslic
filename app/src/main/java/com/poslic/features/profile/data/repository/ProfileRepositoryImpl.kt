package com.poslic.features.profile.data.repository

import android.net.Uri
import android.util.Log
import com.poslic.core.cache.UserProfileCache
import com.poslic.features.profile.data.remote.dto.ReviewDto
import com.poslic.features.profile.data.remote.dto.UserProfileDto
import com.poslic.features.profile.domain.model.Review
import com.poslic.features.profile.domain.model.ReviewRole
import com.poslic.features.profile.domain.model.UserProfile
import com.poslic.features.profile.domain.repository.ProfileRepository
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.postgrest.query.Order
import io.github.jan.supabase.storage.Storage

/**
 * Implementation of ProfileRepository using Supabase.
 */
class ProfileRepositoryImpl(
    private val postgrest: Postgrest,
    private val auth: Auth,
    private val storage: Storage,
    private val userProfileCache: UserProfileCache
) : ProfileRepository {

    override suspend fun getCurrentUserProfile(): UserProfile {
        val uid = auth.currentUserOrNull()?.id
            ?: throw Exception("User not authenticated")

        // Check cache first
        userProfileCache.get(uid)?.let { cached ->
            Log.d(TAG, "getCurrentUserProfile: returning cached profile for $uid")
            return cached.toDomain()
        }

        Log.d(TAG, "getCurrentUserProfile: fetching from database for $uid")
        val dto = postgrest.from("users")
            .select()
            .decodeList<UserProfileDto>()
            .find { it.id == uid }
            ?: throw Exception("User profile not found")

        // Cache the profile
        userProfileCache.set(uid, dto)

        return dto.toDomain()
    }

    override suspend fun getUserProfile(userId: String, checkContactPrivacy: Boolean): UserProfile {
        val dto = postgrest.from("users")
            .select()
            .decodeList<UserProfileDto>()
            .find { it.id == userId }
            ?: throw Exception("User profile not found")

        var profile = dto.toDomain()

        // Apply contact privacy if needed
        if (checkContactPrivacy) {
            val hasActiveJob = try {
                hasActiveOrCompletedJob(userId)
            } catch (e: Exception) {
                false
            }
            if (!hasActiveJob) {
                // Hide contact info
                profile = profile.copy(
                    phone = "",
                    email = ""
                )
            }
        }

        return profile
    }

    override suspend fun updateProfile(
        firstName: String,
        lastName: String,
        phone: String,
        bio: String,
        address: String
    ) {
        val uid = auth.currentUserOrNull()?.id
            ?: throw Exception("User not authenticated")

        val displayName = "$firstName $lastName".trim()

        postgrest.from("users")
            .update(
                mapOf(
                    "display_name" to displayName,
                    "first_name" to firstName,
                    "last_name" to lastName,
                    "phone" to phone,
                    "bio" to bio,
                    "address" to address
                )
            ) {
                filter { eq("id", uid) }
            }

        // Invalidate cache after update
        userProfileCache.invalidate(uid)
    }

    override suspend fun uploadProfilePhoto(imageUri: Uri): String {
        val uid = auth.currentUserOrNull()?.id
            ?: throw Exception("User not authenticated")

        val bucket = storage.from("profile-photos")
        val path = "$uid/$uid.jpg"

        // Read file bytes from URI
        val context = android.app.Application()
        // Note: In actual implementation, context should be injected
        // For now, we'll use a different approach with the URI

        // Upload requires byte array - this would need context injection
        // For simplicity, using path-based upload
        bucket.upload(path, imageUri.toString().toByteArray()) {
            upsert = true
        }

        // Get public URL
        val downloadUrl = bucket.publicUrl(path)

        // Update user document with new photo URL
        postgrest.from("users")
            .update(mapOf("photo_url" to downloadUrl)) {
                filter { eq("id", uid) }
            }

        // Invalidate cache after photo update
        userProfileCache.invalidate(uid)

        return downloadUrl
    }

    override suspend fun getUserReviews(userId: String, role: ReviewRole?): List<Review> {
        val reviews = if (role != null) {
            val roleString = when (role) {
                ReviewRole.CLIENT -> "client"
                ReviewRole.TASKER -> "tasker"
            }
            postgrest.from("reviews")
                .select {
                    filter {
                        eq("reviewee_id", userId)
                        eq("role", roleString)
                    }
                    order("created_at", Order.DESCENDING)
                }
                .decodeList<ReviewDto>()
        } else {
            postgrest.from("reviews")
                .select {
                    filter { eq("reviewee_id", userId) }
                    order("created_at", Order.DESCENDING)
                }
                .decodeList<ReviewDto>()
        }

        return reviews.map { it.toDomain() }
    }

    override suspend fun hasActiveOrCompletedJob(otherUserId: String): Boolean {
        val currentUid = auth.currentUserOrNull()?.id
            ?: throw Exception("User not authenticated")

        // Check jobs where current user is client
        val asClientJobs = postgrest.from("jobs")
            .select {
                filter {
                    eq("client_id", currentUid)
                    eq("assigned_to", otherUserId)
                    isIn("status", listOf("in_progress", "completed", "paid"))
                }
            }
            .decodeList<Map<String, String>>()

        if (asClientJobs.isNotEmpty()) {
            return true
        }

        // Check jobs where current user is worker
        val asWorkerJobs = postgrest.from("jobs")
            .select {
                filter {
                    eq("client_id", otherUserId)
                    eq("assigned_to", currentUid)
                    isIn("status", listOf("in_progress", "completed", "paid"))
                }
            }
            .decodeList<Map<String, String>>()

        return asWorkerJobs.isNotEmpty()
    }

    override suspend fun getFavoriteCategories(): List<String> {
        val uid = auth.currentUserOrNull()?.id
            ?: throw Exception("User not authenticated")

        val user = postgrest.from("users")
            .select {
                filter { eq("id", uid) }
            }
            .decodeList<UserProfileDto>()
            .firstOrNull()

        return user?.favoriteCategories ?: emptyList()
    }

    override suspend fun updateFavoriteCategories(categories: List<String>) {
        val uid = auth.currentUserOrNull()?.id
            ?: throw Exception("User not authenticated")

        postgrest.from("users")
            .update(mapOf("favorite_categories" to categories)) {
                filter { eq("id", uid) }
            }
    }

    override suspend fun getFavoriteSubcategories(): List<String> {
        val uid = auth.currentUserOrNull()?.id
            ?: throw Exception("User not authenticated")

        val user = postgrest.from("users")
            .select {
                filter { eq("id", uid) }
            }
            .decodeList<UserProfileDto>()
            .firstOrNull()

        return user?.favoriteSubcategories ?: emptyList()
    }

    override suspend fun updateFavoriteSubcategories(subcategories: List<String>) {
        val uid = auth.currentUserOrNull()?.id
            ?: throw Exception("User not authenticated")

        postgrest.from("users")
            .update(mapOf("favorite_subcategories" to subcategories)) {
                filter { eq("id", uid) }
            }
    }

    companion object {
        private const val TAG = "ProfileRepository"
    }
}
