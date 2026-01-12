package com.poslic.features.auth.presentation.change_password.contract

/**
 * User intents for the Change Password screen.
 */
sealed interface ChangePasswordIntent {
    data class OnCurrentPasswordChanged(val password: String) : ChangePasswordIntent
    data class OnNewPasswordChanged(val password: String) : ChangePasswordIntent
    data class OnConfirmNewPasswordChanged(val password: String) : ChangePasswordIntent
    data object OnTogglePasswordVisibility : ChangePasswordIntent
    data object OnChangePasswordClicked : ChangePasswordIntent
    data object OnBackClicked : ChangePasswordIntent
}
