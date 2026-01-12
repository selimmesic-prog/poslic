package com.poslic.features.profile.domain.usecase

import com.poslic.core.domain.usecase.BaseUseCaseParams
import com.poslic.features.profile.domain.model.UserProfile
import com.poslic.features.profile.domain.repository.ProfileRepository

/**
 * Use case to get a user's public profile by ID.
 * Applies contact privacy rules automatically.
 */
class GetUserProfileUseCase(
    private val repository: ProfileRepository
) : BaseUseCaseParams<GetUserProfileUseCase.Params, UserProfile>() {

    override suspend fun execute(params: Params): UserProfile {
        return repository.getUserProfile(
            userId = params.userId,
            checkContactPrivacy = params.checkContactPrivacy
        )
    }

    data class Params(
        val userId: String,
        val checkContactPrivacy: Boolean = true
    )
}
