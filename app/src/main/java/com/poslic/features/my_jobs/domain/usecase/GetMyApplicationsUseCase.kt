package com.poslic.features.my_jobs.domain.usecase

import com.poslic.core.domain.usecase.BaseUseCaseParams
import com.poslic.features.my_jobs.domain.model.Application
import com.poslic.features.my_jobs.domain.model.ApplicationStatus
import com.poslic.features.my_jobs.domain.repository.MyJobsRepository

/**
 * Use case to get current user's job applications.
 */
class GetMyApplicationsUseCase(
    private val repository: MyJobsRepository
) : BaseUseCaseParams<GetMyApplicationsUseCase.Params, List<Application>>() {

    override suspend fun execute(params: Params): List<Application> {
        return repository.getMyApplications(params.statusFilter)
    }

    data class Params(val statusFilter: ApplicationStatus? = null)
}
