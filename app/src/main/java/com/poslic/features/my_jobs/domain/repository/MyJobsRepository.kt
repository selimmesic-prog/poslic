package com.poslic.features.my_jobs.domain.repository

import com.poslic.features.create_job.domain.model.Job
import com.poslic.features.my_jobs.domain.model.Application
import com.poslic.features.my_jobs.domain.model.ApplicationStatus
import com.poslic.features.my_jobs.domain.model.PaginatedApplications
import com.poslic.features.my_jobs.domain.model.PaginatedListings

/**
 * Repository interface for my jobs operations.
 */
interface MyJobsRepository {
    /**
     * Get all applications made by the current user.
     */
    suspend fun getMyApplications(statusFilter: ApplicationStatus? = null): List<Application>

    /**
     * Get paginated applications made by the current user.
     * @param jobStatusFilter Optional filter by job status (e.g., "completed" for finished jobs)
     * @param searchQuery Optional search query to filter by job title
     */
    suspend fun getMyApplicationsPaginated(
        statusFilter: ApplicationStatus? = null,
        jobStatusFilter: String? = null,
        searchQuery: String? = null,
        limit: Int = PAGE_SIZE,
        lastDocumentId: String? = null
    ): PaginatedApplications

    /**
     * Get all jobs created by the current user.
     */
    suspend fun getMyListings(statusFilter: String? = null): List<Job>

    /**
     * Get paginated jobs created by the current user.
     * @param searchQuery Optional search query to filter by job title
     */
    suspend fun getMyListingsPaginated(
        statusFilter: String? = null,
        searchQuery: String? = null,
        limit: Int = PAGE_SIZE,
        lastDocumentId: String? = null
    ): PaginatedListings

    /**
     * Get applicants for a specific job.
     */
    suspend fun getJobApplicants(jobId: String): List<Application>

    /**
     * Withdraw an application.
     */
    suspend fun withdrawApplication(applicationId: String)

    /**
     * Delete a job listing.
     * Only jobs with status OPEN can be deleted.
     * @throws IllegalStateException if job is not OPEN or doesn't belong to current user
     */
    suspend fun deleteJob(jobId: String)

    /**
     * Get counts of applications grouped by status.
     * Returns a map with counts for each ApplicationStatus plus a count for completed jobs.
     */
    suspend fun getApplicationCounts(): ApplicationCounts

    /**
     * Get counts of listings grouped by status.
     */
    suspend fun getListingCounts(): ListingCounts

    companion object {
        const val PAGE_SIZE = 10
    }
}

/**
 * Counts of applications by status.
 */
data class ApplicationCounts(
    val total: Int = 0,
    val pending: Int = 0,
    val accepted: Int = 0,
    val completed: Int = 0
)

/**
 * Counts of listings by status.
 * Note: ASSIGNED status is not used - jobs go directly from OPEN to IN_PROGRESS when offer is accepted.
 */
data class ListingCounts(
    val total: Int = 0,
    val open: Int = 0,
    val inProgress: Int = 0,
    val completed: Int = 0
)
