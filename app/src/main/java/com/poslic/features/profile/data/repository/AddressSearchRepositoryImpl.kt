package com.poslic.features.profile.data.repository

import com.poslic.features.profile.data.remote.PhotonService
import com.poslic.features.profile.domain.model.AddressSuggestion
import com.poslic.features.profile.domain.repository.AddressSearchRepository

class AddressSearchRepositoryImpl(
    private val photonService: PhotonService
) : AddressSearchRepository {

    override suspend fun searchAddresses(query: String): List<AddressSuggestion> {
        return photonService.searchAddresses(query)
    }
}
