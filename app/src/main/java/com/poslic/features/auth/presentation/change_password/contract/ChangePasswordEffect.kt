package com.poslic.features.auth.presentation.change_password.contract

import androidx.annotation.StringRes

/**
 * One-time side effects for the Change Password screen.
 */
sealed interface ChangePasswordEffect {
    data object NavigateBack : ChangePasswordEffect
    data object PasswordChangedSuccessfully : ChangePasswordEffect
    data class ShowError(@StringRes val messageResId: Int) : ChangePasswordEffect
}
