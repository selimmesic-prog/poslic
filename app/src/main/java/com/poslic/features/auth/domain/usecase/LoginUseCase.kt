package com.poslic.features.auth.domain.usecase

import com.poslic.core.domain.model.User
import com.poslic.core.domain.usecase.BaseUseCaseParams
import com.poslic.features.auth.domain.repository.AuthRepository

/**
 * Use case to log in a user with email and password.
 */
class LoginUseCase(
    private val repository: AuthRepository
) : BaseUseCaseParams<LoginUseCase.Params, User>() {

    override suspend fun execute(params: Params): User {
        return repository.login(
            email = params.email.trim(),
            password = params.password
        )
    }

    data class Params(
        val email: String,
        val password: String
    )
}
