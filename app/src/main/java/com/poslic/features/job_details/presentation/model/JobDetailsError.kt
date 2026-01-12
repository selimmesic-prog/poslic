package com.poslic.features.job_details.presentation.model

import androidx.annotation.StringRes
import com.poslic.R

/**
 * Error types for Job Details screen.
 */
sealed class JobDetailsError(@StringRes val messageResId: Int) {
    data object LoadFailed : JobDetailsError(R.string.error_loading_job)
    data object ApplyFailed : JobDetailsError(R.string.error_applying_to_job)
    data object NotAuthenticated : JobDetailsError(R.string.error_not_authenticated)
    data object NetworkError : JobDetailsError(R.string.error_network)
    data object FinishJobFailed : JobDetailsError(R.string.error_finish_job)
    data object AcceptFailed : JobDetailsError(R.string.error_accept_applicant)
}
