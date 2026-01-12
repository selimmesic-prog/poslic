package com.poslic.features.home.domain.usecase

import com.poslic.features.home.domain.repository.HomeRepository

/**
 * Use case for resetting skipped jobs (LEFT swipes).
 * This allows the user to see previously skipped jobs again.
 */
class ResetSkippedJobsUseCase(
    private val repository: HomeRepository
) {
    suspend operator fun invoke(): Result<Unit> {
        return try {
            repository.resetSkippedJobs()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
