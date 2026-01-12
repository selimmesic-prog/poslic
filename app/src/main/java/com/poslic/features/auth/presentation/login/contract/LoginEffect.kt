package com.poslic.features.auth.presentation.login.contract

import com.poslic.features.auth.presentation.model.AuthError

/**
 * One-time side effects for Login Screen
 */
sealed interface LoginEffect {
    data object NavigateToMain : LoginEffect
    data class NavigateToEmailVerification(val email: String) : LoginEffect
    data object NavigateToRegister : LoginEffect
    data object NavigateToForgotPassword : LoginEffect
    data class ShowError(val error: AuthError) : LoginEffect
}
