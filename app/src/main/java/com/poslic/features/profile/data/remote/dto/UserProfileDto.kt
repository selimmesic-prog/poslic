package com.poslic.features.profile.data.remote.dto

import com.poslic.features.profile.domain.model.UserProfile
import kotlinx.datetime.Instant
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * DTO for user profile data from Supabase.
 */
@Serializable
data class UserProfileDto(
    val id: String,
    val email: String,
    @SerialName("display_name")
    val displayName: String? = null,
    @SerialName("first_name")
    val firstName: String? = null,
    @SerialName("last_name")
    val lastName: String? = null,
    val phone: String? = null,
    val bio: String? = null,
    val address: String? = null,
    @SerialName("photo_url")
    val photoUrl: String? = null,
    @SerialName("client_rating")
    val clientRating: Float = 0f,
    @SerialName("tasker_rating")
    val taskerRating: Float = 0f,
    @SerialName("client_review_count")
    val clientReviewCount: Int = 0,
    @SerialName("tasker_review_count")
    val taskerReviewCount: Int = 0,
    @SerialName("jobs_created")
    val jobsCreated: Int = 0,
    @SerialName("completed_jobs")
    val completedJobs: Int = 0,
    @SerialName("favorite_categories")
    val favoriteCategories: List<String>? = null,
    @SerialName("favorite_subcategories")
    val favoriteSubcategories: List<String>? = null,
    @SerialName("created_at")
    val createdAt: Instant? = null,
    @SerialName("updated_at")
    val updatedAt: Instant? = null
) {
    fun toDomain(): UserProfile {
        val name = displayName ?: ""
        val nameParts = name.split(" ", limit = 2)
        return UserProfile(
            uid = id,
            email = email,
            displayName = name,
            firstName = firstName ?: nameParts.getOrElse(0) { "" },
            lastName = lastName ?: nameParts.getOrElse(1) { "" },
            phone = phone ?: "",
            bio = bio ?: "",
            address = address ?: "",
            photoUrl = photoUrl,
            clientRating = clientRating,
            taskerRating = taskerRating,
            clientReviewCount = clientReviewCount,
            taskerReviewCount = taskerReviewCount,
            jobsCreated = jobsCreated,
            completedJobs = completedJobs
        )
    }
}
