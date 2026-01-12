package com.poslic.features.job_details.presentation.contract

import androidx.annotation.StringRes
import com.poslic.features.job_details.presentation.model.JobDetailsError

/**
 * One-time side effects for Job Details screen.
 */
sealed interface JobDetailsEffect {
    data object NavigateBack : JobDetailsEffect
    data class NavigateToEmployerProfile(val userId: String) : JobDetailsEffect
    data class NavigateToApplicantProfile(val userId: String) : JobDetailsEffect
    data class ShowError(val error: JobDetailsError) : JobDetailsEffect
    data class ShowAppliedMessage(@StringRes val messageResId: Int) : JobDetailsEffect
    data class ShowAcceptedMessage(@StringRes val messageResId: Int) : JobDetailsEffect
    data class ShowJobCompletedMessage(@StringRes val messageResId: Int) : JobDetailsEffect
    data class JobApplied(val jobId: String) : JobDetailsEffect
}
