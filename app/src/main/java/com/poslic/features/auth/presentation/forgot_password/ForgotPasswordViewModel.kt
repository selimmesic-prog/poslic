package com.poslic.features.auth.presentation.forgot_password

import android.util.Patterns
import androidx.lifecycle.viewModelScope
import com.poslic.core.presentation.BaseViewModel
import com.poslic.features.auth.domain.usecase.SendPasswordResetEmailUseCase
import com.poslic.features.auth.presentation.forgot_password.contract.ForgotPasswordEffect
import com.poslic.features.auth.presentation.forgot_password.contract.ForgotPasswordIntent
import com.poslic.features.auth.presentation.forgot_password.contract.ForgotPasswordState
import com.poslic.features.auth.presentation.model.AuthError
import com.poslic.features.auth.presentation.model.ValidationError
import kotlinx.coroutines.launch

class ForgotPasswordViewModel(
    private val sendPasswordResetEmailUseCase: SendPasswordResetEmailUseCase
) : BaseViewModel<ForgotPasswordState, ForgotPasswordIntent, ForgotPasswordEffect>(
    ForgotPasswordState()
) {

    override fun onIntent(intent: ForgotPasswordIntent) {
        when (intent) {
            is ForgotPasswordIntent.OnEmailChanged -> {
                setState { copy(email = intent.email, emailError = null) }
            }
            ForgotPasswordIntent.OnSendResetEmailClicked -> sendResetEmail()
            ForgotPasswordIntent.OnBackClicked -> setEffect { ForgotPasswordEffect.NavigateBack }
            ForgotPasswordIntent.OnBackToLoginClicked -> setEffect { ForgotPasswordEffect.NavigateBack }
        }
    }

    private fun sendResetEmail() {
        val email = state.value.email.trim()

        // Validate email
        val emailError = validateEmail(email)
        if (emailError != null) {
            setState { copy(emailError = emailError) }
            return
        }

        setState { copy(isLoading = true) }

        viewModelScope.launch {
            sendPasswordResetEmailUseCase(
                SendPasswordResetEmailUseCase.Params(email)
            ).fold(
                onSuccess = {
                    setState { copy(isLoading = false, isEmailSent = true) }
                },
                onFailure = { error ->
                    setState { copy(isLoading = false) }
                    setEffect { ForgotPasswordEffect.ShowError(AuthError.fromException(error)) }
                }
            )
        }
    }

    private fun validateEmail(email: String): ValidationError? {
        return when {
            email.isBlank() -> ValidationError.EmailRequired
            !Patterns.EMAIL_ADDRESS.matcher(email).matches() -> ValidationError.EmailInvalid
            else -> null
        }
    }
}
