package com.poslic.features.auth.presentation.email_verification.contract

/**
 * UI State for Email Verification Screen
 */
data class EmailVerificationState(
    val email: String = "",
    val isChecking: Boolean = false,
    val isResending: Boolean = false,
    val resendCooldownSeconds: Int = 0
)
