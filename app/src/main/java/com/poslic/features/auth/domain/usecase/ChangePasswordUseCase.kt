package com.poslic.features.auth.domain.usecase

import com.poslic.core.domain.usecase.BaseUseCaseParams
import com.poslic.features.auth.domain.repository.AuthRepository

/**
 * Use case to change the user's password.
 */
class ChangePasswordUseCase(
    private val repository: AuthRepository
) : BaseUseCaseParams<ChangePasswordUseCase.Params, Unit>() {

    override suspend fun execute(params: Params) {
        repository.changePassword(params.currentPassword, params.newPassword)
    }

    data class Params(
        val currentPassword: String,
        val newPassword: String
    )
}
