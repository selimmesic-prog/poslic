package com.poslic.features.home.data

import com.poslic.core.utils.ApplicationStatus
import com.poslic.core.utils.JobStatus

/**
 * Data layer constants for Home feature.
 */
object HomeDataConstants {
    // Collection names
    const val COLLECTION_JOBS = "jobs"
    const val COLLECTION_SWIPES = "swipes"
    const val COLLECTION_APPLICATIONS = "applications"
    const val COLLECTION_USERS = "users"

    // Job fields
    const val FIELD_STATUS = "status"
    const val FIELD_CLIENT_ID = "clientId"
    const val FIELD_CREATED_AT = "createdAt"
    const val FIELD_TITLE = "title"

    // User fields
    const val FIELD_DISPLAY_NAME = "displayName"
    const val FIELD_FAVORITE_CATEGORIES = "favoriteCategories"

    // Swipe fields
    const val FIELD_USER_ID = "userId"
    const val FIELD_JOB_ID = "jobId"
    const val FIELD_DIRECTION = "direction"
    const val FIELD_SWIPED_AT = "swipedAt"

    // Application fields
    const val FIELD_APPLICANT_ID = "applicantId"
    const val FIELD_APPLIED_AT = "appliedAt"
    const val FIELD_APPLICATION_STATUS = "status"
    const val FIELD_PROPOSED_PRICE = "proposedPrice"

    // Status values - use shared constants from core module
    val STATUS_OPEN = JobStatus.OPEN

    // Swipe directions
    const val DIRECTION_LEFT = "left"
    const val DIRECTION_RIGHT = "right"

    // Application status - use shared constants from core module
    val APPLICATION_PENDING = ApplicationStatus.PENDING
}
