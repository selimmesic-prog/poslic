package com.poslic.features.auth.domain.usecase

import com.poslic.core.domain.usecase.BaseUseCaseParams
import com.poslic.features.auth.domain.repository.AuthRepository

/**
 * Use case to send email verification to a user by email address.
 */
class SendVerificationEmailUseCase(
    private val repository: AuthRepository
) : BaseUseCaseParams<SendVerificationEmailUseCase.Params, Unit>() {

    override suspend fun execute(params: Params) {
        repository.sendVerificationEmail(params.email)
    }

    data class Params(val email: String)
}
