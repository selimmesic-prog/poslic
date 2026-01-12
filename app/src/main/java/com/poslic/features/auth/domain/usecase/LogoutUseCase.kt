package com.poslic.features.auth.domain.usecase

import com.poslic.core.cache.UserProfileCache
import com.poslic.core.domain.usecase.BaseUseCase
import com.poslic.features.auth.domain.repository.AuthRepository

/**
 * Use case to log out the current user.
 */
class LogoutUseCase(
    private val repository: AuthRepository,
    private val userProfileCache: UserProfileCache
) : BaseUseCase<Unit>() {

    override suspend fun execute() {
        repository.logout()
        userProfileCache.clear()
    }
}
