package com.poslic.features.profile.data

/**
 * Data layer constants for Profile feature.
 * Contains Firestore collection names, field names, and storage paths.
 */
object ProfileDataConstants {
    // Collection names
    const val COLLECTION_USERS = "users"
    const val COLLECTION_REVIEWS = "reviews"

    // User fields
    const val FIELD_UID = "uid"
    const val FIELD_EMAIL = "email"
    const val FIELD_DISPLAY_NAME = "displayName"
    const val FIELD_PHONE = "phone"
    const val FIELD_BIO = "bio"
    const val FIELD_ADDRESS = "address"
    const val FIELD_PHOTO_URL = "photoURL"
    const val FIELD_CLIENT_RATING = "clientRating"
    const val FIELD_TASKER_RATING = "taskerRating"
    const val FIELD_CLIENT_REVIEW_COUNT = "clientReviewCount"
    const val FIELD_TASKER_REVIEW_COUNT = "taskerReviewCount"
    const val FIELD_JOBS_CREATED = "jobsCreated"
    const val FIELD_COMPLETED_JOBS = "completedJobs"
    const val FIELD_CREATED_AT = "createdAt"
    const val FIELD_FAVORITE_CATEGORIES = "favoriteCategories"
    const val FIELD_FAVORITE_SUBCATEGORIES = "favoriteSubcategories"

    // Review fields
    const val FIELD_REVIEWEE_ID = "revieweeId"
    const val FIELD_REVIEWER_ID = "reviewerId"
    const val FIELD_REVIEWER_NAME = "reviewerName"
    const val FIELD_JOB_ID = "jobId"
    const val FIELD_JOB_TITLE = "jobTitle"
    const val FIELD_RATING = "rating"
    const val FIELD_COMMENT = "comment"
    const val FIELD_ROLE = "role"

    // Role values
    const val ROLE_CLIENT = "client"
    const val ROLE_TASKER = "tasker"

    // Storage paths
    const val STORAGE_PROFILE_PHOTOS = "profile_photos"

    // Log messages
    const val LOG_REVIEW_CREATED = "Review created for user %s on job %s"
    const val LOG_RATING_UPDATED = "Updated %s rating for user %s: %.2f (%d reviews)"
}
