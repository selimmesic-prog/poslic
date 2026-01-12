package com.poslic.features.profile.domain.usecase

import com.poslic.core.domain.usecase.BaseUseCaseParams
import com.poslic.features.profile.domain.model.AddressSuggestion
import com.poslic.features.profile.domain.repository.AddressSearchRepository

class SearchAddressesUseCase(
    private val repository: AddressSearchRepository
) : BaseUseCaseParams<SearchAddressesUseCase.Params, List<AddressSuggestion>>() {

    override suspend fun execute(params: Params): List<AddressSuggestion> {
        val query = params.query.trim()
        if (query.length < MIN_QUERY_LENGTH) {
            return emptyList()
        }
        return repository.searchAddresses(query)
    }

    data class Params(val query: String)

    companion object {
        private const val MIN_QUERY_LENGTH = 3
    }
}
