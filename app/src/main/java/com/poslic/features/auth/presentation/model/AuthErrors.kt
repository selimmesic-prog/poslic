package com.poslic.features.auth.presentation.model

import androidx.annotation.StringRes
import com.poslic.R

/**
 * Validation errors for form fields.
 * UI converts these to localized strings.
 */
sealed class ValidationError(@StringRes val messageResId: Int) {
    // Email
    data object EmailRequired : ValidationError(R.string.error_email_required)
    data object EmailInvalid : ValidationError(R.string.error_email_invalid)

    // Password
    data object PasswordRequired : ValidationError(R.string.error_password_required)
    data object PasswordTooShort : ValidationError(R.string.error_password_short)
    data object PasswordsDoNotMatch : ValidationError(R.string.error_passwords_mismatch)
    data object ConfirmPasswordRequired : ValidationError(R.string.error_confirm_password_required)

    // Name
    data object FirstNameRequired : ValidationError(R.string.error_first_name_required)
    data object FirstNameTooShort : ValidationError(R.string.error_first_name_short)
    data object LastNameRequired : ValidationError(R.string.error_last_name_required)
    data object LastNameTooShort : ValidationError(R.string.error_last_name_short)

    // Phone
    data object PhoneRequired : ValidationError(R.string.error_phone_required)
    data object PhoneInvalid : ValidationError(R.string.error_phone_invalid)
}

/**
 * Authentication errors from Supabase.
 * UI converts these to localized strings.
 */
sealed class AuthError(@StringRes val messageResId: Int) {
    data object WrongPassword : AuthError(R.string.error_wrong_password)
    data object UserNotFound : AuthError(R.string.error_user_not_found)
    data object NetworkError : AuthError(R.string.error_network)
    data object LoginFailed : AuthError(R.string.error_login_failed)
    data object EmailAlreadyInUse : AuthError(R.string.error_email_already_in_use)
    data object EmailBadlyFormatted : AuthError(R.string.error_email_badly_formatted)
    data object WeakPassword : AuthError(R.string.error_weak_password)
    data object RegistrationFailed : AuthError(R.string.error_registration_failed)

    companion object {
        fun fromException(error: Throwable): AuthError {
            val message = error.message?.lowercase() ?: ""
            return when {
                message.contains("password is invalid") -> WrongPassword
                message.contains("no user record") -> UserNotFound
                message.contains("network") -> NetworkError
                message.contains("email address is already in use") -> EmailAlreadyInUse
                message.contains("email address is badly formatted") -> EmailBadlyFormatted
                message.contains("weak password") -> WeakPassword
                else -> LoginFailed
            }
        }

        fun fromRegistrationException(error: Throwable): AuthError {
            val message = error.message?.lowercase() ?: ""
            return when {
                message.contains("email address is already in use") -> EmailAlreadyInUse
                message.contains("email address is badly formatted") -> EmailBadlyFormatted
                message.contains("weak password") -> WeakPassword
                message.contains("network") -> NetworkError
                else -> RegistrationFailed
            }
        }
    }
}
