package com.poslic.features.auth.presentation.forgot_password.contract

import com.poslic.features.auth.presentation.model.AuthError

/**
 * One-time side effects for the Forgot Password screen.
 */
sealed interface ForgotPasswordEffect {
    data object NavigateBack : ForgotPasswordEffect
    data class ShowError(val error: AuthError) : ForgotPasswordEffect
}
