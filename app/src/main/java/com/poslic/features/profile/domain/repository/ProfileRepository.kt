package com.poslic.features.profile.domain.repository

import android.net.Uri
import com.poslic.features.profile.domain.model.Review
import com.poslic.features.profile.domain.model.ReviewRole
import com.poslic.features.profile.domain.model.UserProfile

/**
 * Repository interface for profile operations.
 * Implementations throw exceptions on failure.
 */
interface ProfileRepository {
    /**
     * Get the current user's profile.
     * @throws Exception if user not authenticated or profile not found
     */
    suspend fun getCurrentUserProfile(): UserProfile

    /**
     * Get a user profile by ID.
     * @param userId The ID of the user to fetch
     * @param checkContactPrivacy If true, contact info will be hidden unless there's an active/completed job
     * @throws Exception if profile not found
     */
    suspend fun getUserProfile(userId: String, checkContactPrivacy: Boolean = true): UserProfile

    /**
     * Update the current user's profile.
     * @throws Exception if update fails
     */
    suspend fun updateProfile(
        firstName: String,
        lastName: String,
        phone: String,
        bio: String,
        address: String
    )

    /**
     * Upload a profile photo and update the user's photoURL.
     * @param imageUri The local URI of the image to upload
     * @return The download URL of the uploaded image
     * @throws Exception if upload fails
     */
    suspend fun uploadProfilePhoto(imageUri: Uri): String

    /**
     * Get reviews for a user.
     * @param userId The ID of the user
     * @param role Filter by role (CLIENT or TASKER), or null for all reviews
     * @throws Exception if fetch fails
     */
    suspend fun getUserReviews(userId: String, role: ReviewRole? = null): List<Review>

    /**
     * Check if there is an active or completed job between current user and another user.
     * Used for contact privacy logic.
     */
    suspend fun hasActiveOrCompletedJob(otherUserId: String): Boolean

    /**
     * Get the current user's favorite job categories.
     * @return List of category names (e.g., ["CLEANING", "DELIVERY"])
     */
    suspend fun getFavoriteCategories(): List<String>

    /**
     * Update the current user's favorite job categories.
     * @param categories List of category names to save
     */
    suspend fun updateFavoriteCategories(categories: List<String>)

    /**
     * Get the current user's favorite job subcategories.
     * @return List of subcategory names (e.g., ["PLUMBING", "ELECTRICAL"])
     */
    suspend fun getFavoriteSubcategories(): List<String>

    /**
     * Update the current user's favorite job subcategories.
     * @param subcategories List of subcategory names to save
     */
    suspend fun updateFavoriteSubcategories(subcategories: List<String>)
}
