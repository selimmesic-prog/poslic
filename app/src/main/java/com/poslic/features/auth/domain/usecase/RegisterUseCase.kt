package com.poslic.features.auth.domain.usecase

import com.poslic.core.domain.model.User
import com.poslic.core.domain.usecase.BaseUseCaseParams
import com.poslic.features.auth.domain.repository.AuthRepository

/**
 * Use case to register a new user.
 * Creates Supabase Auth account and user record.
 */
class RegisterUseCase(
    private val repository: AuthRepository
) : BaseUseCaseParams<RegisterUseCase.Params, User>() {

    override suspend fun execute(params: Params): User {
        return repository.register(
            email = params.email.trim(),
            password = params.password,
            firstName = params.firstName.trim(),
            lastName = params.lastName.trim(),
            phone = params.phone.trim()
        )
    }

    data class Params(
        val email: String,
        val password: String,
        val firstName: String,
        val lastName: String,
        val phone: String
    )
}
