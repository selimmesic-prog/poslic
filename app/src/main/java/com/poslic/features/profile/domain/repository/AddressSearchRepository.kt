package com.poslic.features.profile.domain.repository

import com.poslic.features.profile.domain.model.AddressSuggestion

/**
 * Repository interface for address search operations using Photon API.
 */
interface AddressSearchRepository {
    /**
     * Search for addresses matching the query.
     * Results are limited to Bosnia and Herzegovina region.
     * @param query The search query (street name, city, etc.)
     * @return List of address suggestions, or empty list if none found
     */
    suspend fun searchAddresses(query: String): List<AddressSuggestion>
}
