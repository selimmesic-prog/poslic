package com.poslic.features.auth.presentation.email_verification.contract

import com.poslic.features.auth.presentation.model.AuthError

/**
 * One-time side effects for Email Verification Screen
 */
sealed interface EmailVerificationEffect {
    data object NavigateToMain : EmailVerificationEffect
    data object NavigateToLogin : EmailVerificationEffect
    data object ShowResendSuccess : EmailVerificationEffect
    data class ShowError(val error: AuthError) : EmailVerificationEffect
}
