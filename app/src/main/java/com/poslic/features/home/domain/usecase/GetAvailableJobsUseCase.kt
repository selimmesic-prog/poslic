package com.poslic.features.home.domain.usecase

import com.poslic.features.create_job.domain.model.Job
import com.poslic.features.home.domain.model.HomeFilters
import com.poslic.features.home.domain.repository.HomeRepository

/**
 * Use case for getting available jobs for the current user.
 */
class GetAvailableJobsUseCase(
    private val repository: HomeRepository
) {
    suspend operator fun invoke(filters: HomeFilters? = null): Result<List<Job>> {
        return try {
            val jobs = repository.getAvailableJobs(filters)
            Result.success(jobs)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
