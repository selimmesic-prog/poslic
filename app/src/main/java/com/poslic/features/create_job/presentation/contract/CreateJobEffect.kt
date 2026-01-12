package com.poslic.features.create_job.presentation.contract

import androidx.annotation.StringRes
import com.poslic.R
import com.poslic.features.create_job.presentation.model.CreateJobError

/**
 * One-time side effects for Create Job Screen
 */
sealed interface CreateJobEffect {
    data object NavigateBack : CreateJobEffect
    data class NavigateToJobDetails(val jobId: String) : CreateJobEffect
    data class ShowError(val error: CreateJobError) : CreateJobEffect
    data class ShowSuccess(@StringRes val messageResId: Int = R.string.job_created_success) : CreateJobEffect
}
