package com.poslic.features.create_job.data

import com.poslic.core.utils.JobStatus

/**
 * Data layer constants for Job Creation feature.
 * Contains Firestore collection and field names.
 */
object CreateJobDataConstants {
    // Collection names
    const val COLLECTION_JOBS = "jobs"

    // Job fields
    const val FIELD_ID = "id"
    const val FIELD_CLIENT_ID = "clientId"
    const val FIELD_CLIENT_NAME = "clientName"
    const val FIELD_CLIENT_RATING = "clientRating"
    const val FIELD_TITLE = "title"
    const val FIELD_DESCRIPTION = "description"
    const val FIELD_CATEGORY = "category"
    const val FIELD_SUBCATEGORY = "subcategory"
    const val FIELD_PRICE = "price"
    const val FIELD_AGREED_PRICE = "agreedPrice"
    const val FIELD_LOCATION = "location"
    const val FIELD_LOCATION_ENTITY = "locationEntity"
    const val FIELD_LOCATION_CANTON = "locationCanton"
    const val FIELD_LOCATION_MUNICIPALITY = "locationMunicipality"
    const val FIELD_TIMING = "timing"
    const val FIELD_SELECTED_DATE = "selectedDate"
    const val FIELD_START_DATE = "startDate"
    const val FIELD_END_DATE = "endDate"
    const val FIELD_REQUIREMENTS = "requirements"
    const val FIELD_STATUS = "status"
    const val FIELD_ASSIGNED_TO = "assignedTo"
    const val FIELD_CREATED_AT = "createdAt"

    // Status values - use shared constants from core module
    val STATUS_OPEN = JobStatus.OPEN
    val STATUS_ASSIGNED = JobStatus.ASSIGNED
    val STATUS_IN_PROGRESS = JobStatus.IN_PROGRESS
    val STATUS_COMPLETED = JobStatus.COMPLETED
    val STATUS_PAID = JobStatus.PAID

    // Timing values
    const val TIMING_ONE_DAY = "one_day"
    const val TIMING_PERIOD = "period"
    const val TIMING_FLEXIBLE = "flexible"
}
