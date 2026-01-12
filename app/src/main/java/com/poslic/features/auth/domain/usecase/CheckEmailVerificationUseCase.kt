package com.poslic.features.auth.domain.usecase

import com.poslic.core.domain.usecase.BaseUseCase
import com.poslic.features.auth.domain.repository.AuthRepository

/**
 * Use case to check if the current user's email is verified.
 * Reloads user data from Supabase to get the latest status.
 */
class CheckEmailVerificationUseCase(
    private val repository: AuthRepository
) : BaseUseCase<Boolean>() {

    override suspend fun execute(): Boolean {
        return repository.isEmailVerified()
    }
}
