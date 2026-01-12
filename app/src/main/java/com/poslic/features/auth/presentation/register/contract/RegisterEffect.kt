package com.poslic.features.auth.presentation.register.contract

import androidx.annotation.StringRes
import com.poslic.R
import com.poslic.features.auth.presentation.model.AuthError

/**
 * One-time side effects for Register Screen
 */
sealed interface RegisterEffect {
    data class NavigateToEmailVerification(val email: String) : RegisterEffect
    data object NavigateToLogin : RegisterEffect
    data class ShowError(val error: AuthError) : RegisterEffect
    data class ShowSuccess(@StringRes val messageResId: Int = R.string.success_registration) : RegisterEffect
}
