package com.poslic.features.auth.presentation.login.contract

/**
 * User intents/actions for Login Screen
 */
sealed interface LoginIntent {
    data class OnEmailChanged(val email: String) : LoginIntent
    data class OnPasswordChanged(val password: String) : LoginIntent
    data object OnLoginClicked : LoginIntent
    data object OnRegisterClicked : LoginIntent
    data object OnForgotPasswordClicked : LoginIntent
}
