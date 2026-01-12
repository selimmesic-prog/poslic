package com.poslic.features.my_jobs.presentation.contract

import androidx.annotation.StringRes
import com.poslic.features.my_jobs.presentation.model.MyJobsError

/**
 * One-time side effects for My Jobs screen.
 */
sealed interface MyJobsEffect {
    data class NavigateToJobDetails(val jobId: String) : MyJobsEffect
    data object NavigateToCreateJob : MyJobsEffect
    data class NavigateToEditJob(val jobId: String) : MyJobsEffect
    data class ShowDeleteConfirmation(val jobId: String) : MyJobsEffect
    data class ShowError(val error: MyJobsError) : MyJobsEffect
    data class ShowSuccess(@StringRes val messageResId: Int) : MyJobsEffect
}
