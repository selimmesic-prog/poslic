package com.poslic.features.profile.domain.usecase

import com.poslic.core.domain.usecase.BaseUseCaseParams
import com.poslic.features.profile.domain.repository.ProfileRepository

/**
 * Use case to update the current user's profile.
 */
class UpdateProfileUseCase(
    private val repository: ProfileRepository
) : BaseUseCaseParams<UpdateProfileUseCase.Params, Unit>() {

    override suspend fun execute(params: Params) {
        repository.updateProfile(
            firstName = params.firstName.trim(),
            lastName = params.lastName.trim(),
            phone = params.phone.trim(),
            bio = params.bio.trim(),
            address = params.address.trim()
        )
    }

    data class Params(
        val firstName: String,
        val lastName: String,
        val phone: String,
        val bio: String,
        val address: String
    )
}
