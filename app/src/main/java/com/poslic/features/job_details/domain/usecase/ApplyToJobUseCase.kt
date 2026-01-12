package com.poslic.features.job_details.domain.usecase

import com.poslic.core.domain.usecase.BaseUseCaseParams
import com.poslic.features.job_details.domain.repository.JobDetailsRepository

/**
 * Use case to apply to a job.
 */
class ApplyToJobUseCase(
    private val repository: JobDetailsRepository
) : BaseUseCaseParams<ApplyToJobUseCase.Params, Unit>() {

    override suspend fun execute(params: Params) {
        repository.applyToJob(params.jobId)
    }

    data class Params(val jobId: String)
}
