package com.poslic.features.auth.domain.usecase

import com.poslic.core.domain.usecase.BaseUseCaseParams
import com.poslic.features.auth.domain.repository.AuthRepository

/**
 * Use case to send a password reset email.
 */
class SendPasswordResetEmailUseCase(
    private val repository: AuthRepository
) : BaseUseCaseParams<SendPasswordResetEmailUseCase.Params, Unit>() {

    override suspend fun execute(params: Params) {
        repository.sendPasswordResetEmail(params.email)
    }

    data class Params(val email: String)
}
