package com.poslic.features.auth.presentation.register.contract

/**
 * User intents/actions for Register Screen
 */
sealed interface RegisterIntent {
    data class OnFirstNameChanged(val firstName: String) : RegisterIntent
    data class OnLastNameChanged(val lastName: String) : RegisterIntent
    data class OnEmailChanged(val email: String) : RegisterIntent
    data class OnPhoneChanged(val phone: String) : RegisterIntent
    data class OnPasswordChanged(val password: String) : RegisterIntent
    data class OnConfirmPasswordChanged(val confirmPassword: String) : RegisterIntent
    data object OnRegisterClicked : RegisterIntent
    data object OnLoginClicked : RegisterIntent
}
