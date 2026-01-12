package com.poslic.features.my_jobs.domain.model

import java.util.Date

/**
 * Domain model representing a job application.
 */
data class Application(
    val id: String,
    val jobId: String,
    val jobTitle: String,
    val jobPrice: Int,
    val jobCategory: String,
    val jobLocation: String,
    val clientId: String,
    val clientName: String,
    val applicantId: String,
    val status: ApplicationStatus,
    val appliedAt: Date,
    val jobStatus: String? = null
)

/**
 * Status of a job application.
 */
enum class ApplicationStatus {
    PENDING,
    ACCEPTED,
    REJECTED,
    WITHDRAWN
}
