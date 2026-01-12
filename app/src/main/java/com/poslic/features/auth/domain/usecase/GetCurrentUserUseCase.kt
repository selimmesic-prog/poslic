package com.poslic.features.auth.domain.usecase

import com.poslic.core.domain.model.User
import com.poslic.core.domain.usecase.BaseUseCase
import com.poslic.features.auth.domain.repository.AuthRepository

/**
 * Use case to get the currently authenticated user.
 * Returns null if no user is logged in.
 */
class GetCurrentUserUseCase(
    private val repository: AuthRepository
) : BaseUseCase<User?>() {

    override suspend fun execute(): User? {
        return repository.getCurrentUser()
    }
}
