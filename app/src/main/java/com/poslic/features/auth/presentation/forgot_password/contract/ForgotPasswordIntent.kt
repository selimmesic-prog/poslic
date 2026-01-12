package com.poslic.features.auth.presentation.forgot_password.contract

/**
 * User intents for the Forgot Password screen.
 */
sealed interface ForgotPasswordIntent {
    data class OnEmailChanged(val email: String) : ForgotPasswordIntent
    data object OnSendResetEmailClicked : ForgotPasswordIntent
    data object OnBackClicked : ForgotPasswordIntent
    data object OnBackToLoginClicked : ForgotPasswordIntent
}
