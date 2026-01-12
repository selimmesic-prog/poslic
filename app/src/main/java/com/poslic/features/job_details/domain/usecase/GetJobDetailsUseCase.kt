package com.poslic.features.job_details.domain.usecase

import com.poslic.core.domain.usecase.BaseUseCaseParams
import com.poslic.features.create_job.domain.model.Job
import com.poslic.features.job_details.domain.repository.JobDetailsRepository

/**
 * Use case to get job details by ID.
 */
class GetJobDetailsUseCase(
    private val repository: JobDetailsRepository
) : BaseUseCaseParams<GetJobDetailsUseCase.Params, Job>() {

    override suspend fun execute(params: Params): Job {
        return repository.getJobById(params.jobId)
    }

    data class Params(val jobId: String)
}
