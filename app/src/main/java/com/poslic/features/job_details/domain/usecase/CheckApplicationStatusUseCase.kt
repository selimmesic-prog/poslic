package com.poslic.features.job_details.domain.usecase

import com.poslic.core.domain.usecase.BaseUseCaseParams
import com.poslic.features.job_details.domain.repository.JobDetailsRepository

/**
 * Use case to check if current user has already applied to a job.
 */
class CheckApplicationStatusUseCase(
    private val repository: JobDetailsRepository
) : BaseUseCaseParams<CheckApplicationStatusUseCase.Params, Boolean>() {

    override suspend fun execute(params: Params): Boolean {
        return repository.hasUserApplied(params.jobId)
    }

    data class Params(val jobId: String)
}
