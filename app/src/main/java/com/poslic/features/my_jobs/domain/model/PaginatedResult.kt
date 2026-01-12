package com.poslic.features.my_jobs.domain.model

import com.poslic.features.create_job.domain.model.Job

/**
 * Paginated result for applications.
 */
data class PaginatedApplications(
    val applications: List<Application>,
    val hasMore: Boolean,
    val lastDocumentId: String?
)

/**
 * Paginated result for job listings.
 */
data class PaginatedListings(
    val listings: List<Job>,
    val hasMore: Boolean,
    val lastDocumentId: String?
)
