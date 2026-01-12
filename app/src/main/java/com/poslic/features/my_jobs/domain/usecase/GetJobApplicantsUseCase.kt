package com.poslic.features.my_jobs.domain.usecase

import com.poslic.core.domain.usecase.BaseUseCaseParams
import com.poslic.features.my_jobs.domain.model.Application
import com.poslic.features.my_jobs.domain.repository.MyJobsRepository

/**
 * Use case to get applicants for a specific job.
 */
class GetJobApplicantsUseCase(
    private val repository: MyJobsRepository
) : BaseUseCaseParams<GetJobApplicantsUseCase.Params, List<Application>>() {

    override suspend fun execute(params: Params): List<Application> {
        return repository.getJobApplicants(params.jobId)
    }

    data class Params(val jobId: String)
}
