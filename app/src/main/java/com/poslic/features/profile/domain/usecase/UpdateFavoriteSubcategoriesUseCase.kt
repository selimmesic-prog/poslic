package com.poslic.features.profile.domain.usecase

import com.poslic.core.domain.usecase.BaseUseCaseParams
import com.poslic.features.profile.domain.repository.ProfileRepository

/**
 * Use case to update the current user's favorite job subcategories.
 */
class UpdateFavoriteSubcategoriesUseCase(
    private val repository: ProfileRepository
) : BaseUseCaseParams<List<String>, Unit>() {

    override suspend fun execute(params: List<String>) {
        repository.updateFavoriteSubcategories(params)
    }
}
