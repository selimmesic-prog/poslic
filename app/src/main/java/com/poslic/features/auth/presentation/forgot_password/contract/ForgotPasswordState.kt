package com.poslic.features.auth.presentation.forgot_password.contract

import com.poslic.features.auth.presentation.model.ValidationError

/**
 * UI state for the Forgot Password screen.
 */
data class ForgotPasswordState(
    val email: String = "",
    val emailError: ValidationError? = null,
    val isLoading: Boolean = false,
    val isEmailSent: Boolean = false
)
