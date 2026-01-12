package com.poslic.features.profile.domain.usecase

import com.poslic.core.domain.usecase.BaseUseCase
import com.poslic.features.profile.domain.model.UserProfile
import com.poslic.features.profile.domain.repository.ProfileRepository

/**
 * Use case to get the current user's profile.
 */
class GetCurrentUserProfileUseCase(
    private val repository: ProfileRepository
) : BaseUseCase<UserProfile>() {

    override suspend fun execute(): UserProfile {
        return repository.getCurrentUserProfile()
    }
}
