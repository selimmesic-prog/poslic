package com.poslic.features.job_details.domain.model

/**
 * Domain model representing the assigned worker for a job.
 */
data class AssignedWorker(
    val userId: String,
    val name: String,
    val photoUrl: String?,
    val rating: Float?,
    val phone: String?
)
