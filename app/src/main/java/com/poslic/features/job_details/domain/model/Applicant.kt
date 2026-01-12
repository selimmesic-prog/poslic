package com.poslic.features.job_details.domain.model

import com.poslic.features.my_jobs.domain.model.ApplicationStatus
import java.util.Date

/**
 * Domain model representing a job applicant with user details.
 */
data class Applicant(
    val applicationId: String,
    val userId: String,
    val name: String,
    val photoUrl: String?,
    val rating: Float?,
    val status: ApplicationStatus,
    val appliedAt: Date,
    val proposedPrice: Int? = null
)
