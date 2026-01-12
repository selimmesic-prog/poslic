package com.poslic.features.job_details.presentation.contract

import com.poslic.features.create_job.domain.model.Job
import com.poslic.features.job_details.domain.model.Applicant
import com.poslic.features.job_details.domain.model.AssignedWorker

/**
 * UI state for Job Details screen.
 */
data class JobDetailsState(
    val job: Job? = null,
    val isLoading: Boolean = true,
    val hasApplied: Boolean = false,
    val isApplying: Boolean = false,
    val isOwnJob: Boolean = false,
    val isAssignedWorker: Boolean = false,
    val applicants: List<Applicant> = emptyList(),
    val isLoadingApplicants: Boolean = false,
    val assignedWorker: AssignedWorker? = null,
    val isLoadingAssignedWorker: Boolean = false,
    // Accept applicant state
    val acceptingApplicantId: String? = null,
    // Finish job state
    val showFinishJobDialog: Boolean = false,
    val isFinishingJob: Boolean = false
)
