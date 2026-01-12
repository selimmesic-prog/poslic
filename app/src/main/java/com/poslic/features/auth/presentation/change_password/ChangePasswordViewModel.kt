package com.poslic.features.auth.presentation.change_password

import androidx.lifecycle.viewModelScope
import com.poslic.R
import com.poslic.core.presentation.BaseViewModel
import com.poslic.features.auth.domain.usecase.ChangePasswordUseCase
import com.poslic.features.auth.presentation.change_password.contract.ChangePasswordEffect
import com.poslic.features.auth.presentation.change_password.contract.ChangePasswordIntent
import com.poslic.features.auth.presentation.change_password.contract.ChangePasswordState
import com.poslic.features.auth.presentation.model.ValidationError
import kotlinx.coroutines.launch

class ChangePasswordViewModel(
    private val changePasswordUseCase: ChangePasswordUseCase
) : BaseViewModel<ChangePasswordState, ChangePasswordIntent, ChangePasswordEffect>(
    ChangePasswordState()
) {

    override fun onIntent(intent: ChangePasswordIntent) {
        when (intent) {
            is ChangePasswordIntent.OnCurrentPasswordChanged -> {
                setState { copy(currentPassword = intent.password, currentPasswordError = null) }
            }
            is ChangePasswordIntent.OnNewPasswordChanged -> {
                setState { copy(newPassword = intent.password, newPasswordError = null) }
            }
            is ChangePasswordIntent.OnConfirmNewPasswordChanged -> {
                setState { copy(confirmNewPassword = intent.password, confirmNewPasswordError = null) }
            }
            ChangePasswordIntent.OnTogglePasswordVisibility -> {
                setState { copy(isPasswordVisible = !isPasswordVisible) }
            }
            ChangePasswordIntent.OnChangePasswordClicked -> changePassword()
            ChangePasswordIntent.OnBackClicked -> setEffect { ChangePasswordEffect.NavigateBack }
        }
    }

    private fun changePassword() {
        val currentState = state.value

        // Validate
        val currentPasswordError = validateCurrentPassword(currentState.currentPassword)
        val newPasswordError = validateNewPassword(currentState.newPassword)
        val confirmNewPasswordError = validateConfirmPassword(
            currentState.newPassword,
            currentState.confirmNewPassword
        )

        if (currentPasswordError != null || newPasswordError != null || confirmNewPasswordError != null) {
            setState {
                copy(
                    currentPasswordError = currentPasswordError,
                    newPasswordError = newPasswordError,
                    confirmNewPasswordError = confirmNewPasswordError
                )
            }
            return
        }

        setState { copy(isLoading = true) }

        viewModelScope.launch {
            changePasswordUseCase(
                ChangePasswordUseCase.Params(
                    currentPassword = currentState.currentPassword,
                    newPassword = currentState.newPassword
                )
            ).fold(
                onSuccess = {
                    setState { copy(isLoading = false) }
                    setEffect { ChangePasswordEffect.PasswordChangedSuccessfully }
                },
                onFailure = { error ->
                    setState { copy(isLoading = false) }
                    val messageResId = getErrorMessageResId(error)
                    setEffect { ChangePasswordEffect.ShowError(messageResId) }
                }
            )
        }
    }

    private fun validateCurrentPassword(password: String): ValidationError? {
        return when {
            password.isBlank() -> ValidationError.PasswordRequired
            else -> null
        }
    }

    private fun validateNewPassword(password: String): ValidationError? {
        return when {
            password.isBlank() -> ValidationError.PasswordRequired
            password.length < 6 -> ValidationError.PasswordTooShort
            else -> null
        }
    }

    private fun validateConfirmPassword(newPassword: String, confirmPassword: String): ValidationError? {
        return when {
            confirmPassword.isBlank() -> ValidationError.ConfirmPasswordRequired
            confirmPassword != newPassword -> ValidationError.PasswordsDoNotMatch
            else -> null
        }
    }

    private fun getErrorMessageResId(error: Throwable): Int {
        val message = error.message?.lowercase() ?: ""
        return when {
            message.contains("password is invalid") ||
            message.contains("wrong password") -> R.string.error_wrong_password
            message.contains("requires recent") ||
            message.contains("reauthenticate") -> R.string.error_reauthentication_required
            message.contains("network") -> R.string.error_network
            else -> R.string.error_password_change_failed
        }
    }
}
