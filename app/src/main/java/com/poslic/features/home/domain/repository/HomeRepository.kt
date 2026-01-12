package com.poslic.features.home.domain.repository

import com.poslic.features.create_job.domain.model.Job
import com.poslic.features.home.domain.model.HomeFilters
import com.poslic.features.home.domain.model.SwipeDirection

/**
 * Repository interface for Home feature.
 */
interface HomeRepository {

    /**
     * Get available jobs for the current user.
     * Excludes jobs created by the user and jobs already swiped on.
     * @param filters Optional filters to apply.
     */
    suspend fun getAvailableJobs(filters: HomeFilters? = null): List<Job>

    /**
     * Record a swipe on a job.
     * If direction is RIGHT, also creates an application.
     */
    suspend fun recordSwipe(jobId: String, direction: SwipeDirection)

    /**
     * Apply to a job (swipe right).
     * @param jobId The job to apply to.
     * @param proposedPrice Optional counteroffer price (null = accept original price).
     */
    suspend fun applyToJob(jobId: String, proposedPrice: Int? = null)

    /**
     * Reset all skipped jobs for the current user.
     * This allows the user to see previously skipped jobs again.
     */
    suspend fun resetSkippedJobs()
}
