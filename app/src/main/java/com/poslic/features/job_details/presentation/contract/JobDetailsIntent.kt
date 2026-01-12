package com.poslic.features.job_details.presentation.contract

import com.poslic.features.job_details.domain.model.Applicant

/**
 * User intents for Job Details screen.
 */
sealed interface JobDetailsIntent {
    data object OnApplyClicked : JobDetailsIntent
    data object OnEmployerClicked : JobDetailsIntent
    data object OnBackClicked : JobDetailsIntent
    data object OnRetry : JobDetailsIntent
    data class OnApplicantClicked(val applicant: Applicant) : JobDetailsIntent
    data class OnAcceptApplicantClicked(val applicant: Applicant) : JobDetailsIntent
    data object OnAssignedWorkerClicked : JobDetailsIntent
    // Finish job intents
    data object OnShowFinishJobDialog : JobDetailsIntent
    data object OnHideFinishJobDialog : JobDetailsIntent
    data object OnConfirmFinishJob : JobDetailsIntent
}
