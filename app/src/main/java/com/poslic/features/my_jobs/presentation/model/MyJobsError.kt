package com.poslic.features.my_jobs.presentation.model

import androidx.annotation.StringRes
import com.poslic.R

/**
 * Error types for My Jobs screen.
 */
sealed class MyJobsError(@StringRes val messageResId: Int) {
    data object LoadApplicationsFailed : MyJobsError(R.string.error_load_applications)
    data object LoadListingsFailed : MyJobsError(R.string.error_load_listings)
    data object DeleteJobFailed : MyJobsError(R.string.error_delete_job)
    data object NotAuthenticated : MyJobsError(R.string.error_not_authenticated)
}
