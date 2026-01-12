package com.poslic.features.my_jobs.domain.usecase

import com.poslic.core.domain.usecase.BaseUseCaseParams
import com.poslic.features.my_jobs.domain.model.PaginatedListings
import com.poslic.features.my_jobs.domain.repository.MyJobsRepository

/**
 * Use case to get paginated job listings for the current user.
 */
class GetMyListingsPaginatedUseCase(
    private val repository: MyJobsRepository
) : BaseUseCaseParams<GetMyListingsPaginatedUseCase.Params, PaginatedListings>() {

    override suspend fun execute(params: Params): PaginatedListings {
        return repository.getMyListingsPaginated(
            statusFilter = params.statusFilter,
            searchQuery = params.searchQuery,
            limit = params.limit,
            lastDocumentId = params.lastDocumentId
        )
    }

    data class Params(
        val statusFilter: String? = null,
        val searchQuery: String? = null,
        val limit: Int = MyJobsRepository.PAGE_SIZE,
        val lastDocumentId: String? = null
    )
}
