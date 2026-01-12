package com.poslic.features.home.domain.usecase

import com.poslic.features.home.domain.model.SwipeDirection
import com.poslic.features.home.domain.repository.HomeRepository

/**
 * Use case for recording a swipe on a job.
 * If swiped right, also applies to the job.
 */
class RecordSwipeUseCase(
    private val repository: HomeRepository
) {
    suspend operator fun invoke(params: Params): Result<Unit> {
        return try {
            repository.recordSwipe(params.jobId, params.direction)
            if (params.direction == SwipeDirection.RIGHT) {
                repository.applyToJob(params.jobId, params.proposedPrice)
            }
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    data class Params(
        val jobId: String,
        val direction: SwipeDirection,
        val proposedPrice: Int? = null
    )
}
