package com.poslic.features.auth.data.remote.dto

import com.poslic.core.domain.model.User
import com.poslic.core.domain.model.UserLocation
import kotlinx.datetime.Instant
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Data Transfer Object for User records in Supabase.
 * Maps to/from the domain User model.
 */
@Serializable
data class UserDto(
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
    @SerialName("email_verified")
    val emailVerified: Boolean = false,
    @SerialName("phone_verified")
    val phoneVerified: Boolean = false,
    @SerialName("push_token")
    val pushToken: String? = null,
    @SerialName("favorite_categories")
    val favoriteCategories: List<String>? = null,
    @SerialName("favorite_subcategories")
    val favoriteSubcategories: List<String>? = null,
    @SerialName("created_at")
    val createdAt: Instant? = null,
    @SerialName("updated_at")
    val updatedAt: Instant? = null
) {
    /**
     * Convert DTO to domain model
     */
    fun toDomain(): User = User(
        uid = id,
        email = email,
        displayName = displayName ?: "",
        firstName = firstName ?: "",
        lastName = lastName ?: "",
        phone = phone ?: "",
        bio = bio ?: "",
        location = address?.let { UserLocation(address = it) },
        photoUrl = photoUrl,
        clientRating = clientRating,
        taskerRating = taskerRating,
        clientReviewCount = clientReviewCount,
        taskerReviewCount = taskerReviewCount,
        jobsCreated = jobsCreated,
        completedJobs = completedJobs,
        emailVerified = emailVerified,
        phoneVerified = phoneVerified,
        createdAt = createdAt?.toEpochMilliseconds() ?: System.currentTimeMillis(),
        favoriteCategories = favoriteCategories ?: emptyList()
    )

    companion object {
        /**
         * Create DTO from domain model for insertion
         */
        fun fromDomain(user: User): UserDto = UserDto(
            id = user.uid,
            email = user.email,
            displayName = user.displayName,
            firstName = user.firstName,
            lastName = user.lastName,
            phone = user.phone,
            bio = user.bio,
            address = user.location?.address,
            photoUrl = user.photoUrl,
            clientRating = user.clientRating,
            taskerRating = user.taskerRating,
            clientReviewCount = user.clientReviewCount,
            taskerReviewCount = user.taskerReviewCount,
            jobsCreated = user.jobsCreated,
            completedJobs = user.completedJobs,
            emailVerified = user.emailVerified,
            phoneVerified = user.phoneVerified,
            favoriteCategories = user.favoriteCategories.ifEmpty { null }
        )
    }
}

/**
 * DTO for inserting a new user (excludes auto-generated fields)
 */
@Serializable
data class UserInsertDto(
    val id: String,
    val email: String,
    @SerialName("display_name")
    val displayName: String,
    @SerialName("first_name")
    val firstName: String,
    @SerialName("last_name")
    val lastName: String,
    val phone: String
)
