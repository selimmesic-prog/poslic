package com.poslic.features.my_jobs.data

import com.poslic.core.utils.ApplicationStatus

/**
 * Data layer constants for My Jobs feature.
 */
object MyJobsDataConstants {
    // Collection names
    const val COLLECTION_JOBS = "jobs"
    const val COLLECTION_APPLICATIONS = "applications"

    // Job fields
    const val FIELD_CLIENT_ID = "clientId"
    const val FIELD_STATUS = "status"
    const val FIELD_CREATED_AT = "createdAt"
    const val FIELD_TITLE = "title"
    const val FIELD_PRICE = "price"
    const val FIELD_CATEGORY = "category"
    const val FIELD_LOCATION_MUNICIPALITY = "locationMunicipality"

    // Application fields
    const val FIELD_APPLICANT_ID = "applicantId"
    const val FIELD_JOB_ID = "jobId"
    const val FIELD_APPLIED_AT = "appliedAt"

    // Application status values - use shared constants from core module
    val APPLICATION_PENDING = ApplicationStatus.PENDING
    val APPLICATION_ACCEPTED = ApplicationStatus.ACCEPTED
    val APPLICATION_REJECTED = ApplicationStatus.REJECTED
    val APPLICATION_WITHDRAWN = ApplicationStatus.WITHDRAWN
}
