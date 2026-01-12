package com.poslic.features.profile.domain.model

/**
 * Domain model representing a user's profile.
 */
data class UserProfile(
    val uid: String,
    val email: String,
    val displayName: String,
    val firstName: String,
    val lastName: String,
    val phone: String,
    val bio: String,
    val address: String,
    val photoUrl: String?,
    val clientRating: Float,
    val taskerRating: Float,
    val clientReviewCount: Int,
    val taskerReviewCount: Int,
    val jobsCreated: Int,
    val completedJobs: Int
) {
    companion object {
        fun empty() = UserProfile(
            uid = "",
            email = "",
            displayName = "",
            firstName = "",
            lastName = "",
            phone = "",
            bio = "",
            address = "",
            photoUrl = null,
            clientRating = 0f,
            taskerRating = 0f,
            clientReviewCount = 0,
            taskerReviewCount = 0,
            jobsCreated = 0,
            completedJobs = 0
        )
    }
}
