package com.poslic.features.profile.presentation.model

import androidx.annotation.StringRes
import com.poslic.R

/**
 * Typed errors for profile operations.
 * UI converts these to localized strings.
 */
sealed class ProfileError(@StringRes val messageResId: Int) {
    data object LoadFailed : ProfileError(R.string.error_profile_load_failed)
    data object UpdateFailed : ProfileError(R.string.error_profile_update_failed)
    data object PhotoUploadFailed : ProfileError(R.string.error_photo_upload_failed)
    data object NotAuthenticated : ProfileError(R.string.error_not_authenticated)
    data object NetworkError : ProfileError(R.string.error_network)
    data object Unknown : ProfileError(R.string.error_generic)
    data object LoadInterestsFailed : ProfileError(R.string.error_load_interests)
    data object SaveInterestsFailed : ProfileError(R.string.error_save_interests)

    companion object {
        fun fromException(error: Throwable): ProfileError {
            val message = error.message?.lowercase() ?: ""
            return when {
                message.contains("not authenticated") -> NotAuthenticated
                message.contains("network") -> NetworkError
                message.contains("not found") -> LoadFailed
                else -> Unknown
            }
        }
    }
}
