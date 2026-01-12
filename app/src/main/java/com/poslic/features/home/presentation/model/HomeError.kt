package com.poslic.features.home.presentation.model

import androidx.annotation.StringRes
import com.poslic.R

/**
 * Error types for Home screen.
 */
sealed class HomeError(@StringRes val messageResId: Int) {
    data object NetworkError : HomeError(R.string.error_network)
    data object LoadJobsError : HomeError(R.string.error_load_jobs)
    data object ApplyError : HomeError(R.string.error_apply_job)
    data object Unknown : HomeError(R.string.error_unknown)

    companion object {
        fun fromException(e: Throwable): HomeError {
            return when {
                e.message?.contains("network", ignoreCase = true) == true -> NetworkError
                else -> Unknown
            }
        }
    }
}
