package com.poslic.features.auth.presentation.login.contract

import com.poslic.features.auth.presentation.model.ValidationError

/**
 * UI State for Login Screen
 */
data class LoginState(
    val email: String = "",
    val password: String = "",
    val emailError: ValidationError? = null,
    val passwordError: ValidationError? = null,
    val isLoading: Boolean = false
)
