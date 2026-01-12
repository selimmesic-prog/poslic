package com.poslic.features.auth.presentation.email_verification.contract

/**
 * User intents/actions for Email Verification Screen
 */
sealed interface EmailVerificationIntent {
    data class SetEmail(val email: String) : EmailVerificationIntent
    data object StartPolling : EmailVerificationIntent
    data object StopPolling : EmailVerificationIntent
    data object ResendEmail : EmailVerificationIntent
    data object CheckNow : EmailVerificationIntent
    data object OnLogoutClicked : EmailVerificationIntent
}
