package com.poslic.features.auth.presentation.change_password.contract

import com.poslic.features.auth.presentation.model.ValidationError

/**
 * UI state for the Change Password screen.
 */
data class ChangePasswordState(
    val currentPassword: String = "",
    val newPassword: String = "",
    val confirmNewPassword: String = "",
    val currentPasswordError: ValidationError? = null,
    val newPasswordError: ValidationError? = null,
    val confirmNewPasswordError: ValidationError? = null,
    val isLoading: Boolean = false,
    val isPasswordVisible: Boolean = false
)
