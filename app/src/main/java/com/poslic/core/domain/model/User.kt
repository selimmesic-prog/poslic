package com.poslic.core.domain.model

/**
 * Domain model representing a user in the application.
 * This is the clean domain representation used across the app.
 */
data class User(
    val uid: String,
    val email: String,
    val displayName: String,
    val firstName: String,
    val lastName: String,
    val phone: String,
    val bio: String = "",
    val location: UserLocation? = null,
    val photoUrl: String? = null,
    val clientRating: Float = 0f,
    val taskerRating: Float = 0f,
    val clientReviewCount: Int = 0,
    val taskerReviewCount: Int = 0,
    val jobsCreated: Int = 0,
    val completedJobs: Int = 0,
    val emailVerified: Boolean = false,
    val phoneVerified: Boolean = false,
    val createdAt: Long = System.currentTimeMillis(),
    val favoriteCategories: List<String> = emptyList()
) {
    val fullName: String
        get() = "$firstName $lastName".trim()
}

/**
 * User location information
 */
data class UserLocation(
    val address: String,
    val city: String = "",
    val region: String = "",
    val lat: Double? = null,
    val lng: Double? = null
)
