package com.poslic.features.my_jobs.domain.usecase

import com.poslic.core.domain.usecase.BaseUseCaseParams
import com.poslic.features.create_job.domain.model.Job
import com.poslic.features.my_jobs.domain.repository.MyJobsRepository

/**
 * Use case to get current user's job listings.
 */
class GetMyListingsUseCase(
    private val repository: MyJobsRepository
) : BaseUseCaseParams<GetMyListingsUseCase.Params, List<Job>>() {

    override suspend fun execute(params: Params): List<Job> {
        return repository.getMyListings(params.statusFilter)
    }

    data class Params(val statusFilter: String? = null)
}
