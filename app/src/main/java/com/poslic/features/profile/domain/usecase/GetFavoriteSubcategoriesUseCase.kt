package com.poslic.features.profile.domain.usecase

import com.poslic.core.domain.usecase.BaseUseCase
import com.poslic.features.profile.domain.repository.ProfileRepository

/**
 * Use case to get the current user's favorite job subcategories.
 */
class GetFavoriteSubcategoriesUseCase(
    private val repository: ProfileRepository
) : BaseUseCase<List<String>>() {

    override suspend fun execute(): List<String> {
        return repository.getFavoriteSubcategories()
    }
}
