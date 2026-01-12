package com.poslic.features.my_jobs.domain.usecase

import com.poslic.core.domain.usecase.BaseUseCaseParams
import com.poslic.features.my_jobs.domain.model.ApplicationStatus
import com.poslic.features.my_jobs.domain.model.PaginatedApplications
import com.poslic.features.my_jobs.domain.repository.MyJobsRepository

/**
 * Use case to get paginated applications for the current user.
 */
class GetMyApplicationsPaginatedUseCase(
    private val repository: MyJobsRepository
) : BaseUseCaseParams<GetMyApplicationsPaginatedUseCase.Params, PaginatedApplications>() {

    override suspend fun execute(params: Params): PaginatedApplications {
        return repository.getMyApplicationsPaginated(
            statusFilter = params.statusFilter,
            jobStatusFilter = params.jobStatusFilter,
            searchQuery = params.searchQuery,
            limit = params.limit,
            lastDocumentId = params.lastDocumentId
        )
    }

    data class Params(
        val statusFilter: ApplicationStatus? = null,
        val jobStatusFilter: String? = null,
        val searchQuery: String? = null,
        val limit: Int = MyJobsRepository.PAGE_SIZE,
        val lastDocumentId: String? = null
    )
}
