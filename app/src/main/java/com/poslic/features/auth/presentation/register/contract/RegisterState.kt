package com.poslic.features.auth.presentation.register.contract

import com.poslic.features.auth.presentation.model.ValidationError

/**
 * UI State for Register Screen
 */
data class RegisterState(
    val firstName: String = "",
    val lastName: String = "",
    val email: String = "",
    val phone: String = "+387",
    val password: String = "",
    val confirmPassword: String = "",
    val firstNameError: ValidationError? = null,
    val lastNameError: ValidationError? = null,
    val emailError: ValidationError? = null,
    val phoneError: ValidationError? = null,
    val passwordError: ValidationError? = null,
    val confirmPasswordError: ValidationError? = null,
    val isLoading: Boolean = false
)
