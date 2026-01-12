package com.poslic.features.job_details.data

import com.poslic.core.utils.ApplicationStatus

/**
 * Data layer constants for Job Details feature.
 */
object JobDetailsDataConstants {
    // Collection names
    const val COLLECTION_JOBS = "jobs"
    const val COLLECTION_APPLICATIONS = "applications"
    const val COLLECTION_USERS = "users"

    // Application fields
    const val FIELD_APPLICANT_ID = "applicantId"
    const val FIELD_JOB_ID = "jobId"
    const val FIELD_STATUS = "status"
    const val FIELD_APPLIED_AT = "appliedAt"
    const val FIELD_PROPOSED_PRICE = "proposedPrice"

    // Application status values - use shared constants from core module
    val APPLICATION_PENDING = ApplicationStatus.PENDING
    val APPLICATION_ACCEPTED = ApplicationStatus.ACCEPTED
    val APPLICATION_REJECTED = ApplicationStatus.REJECTED
}
