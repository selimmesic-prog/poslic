package com.poslic.features.create_job.domain.model

import java.util.Date

/**
 * Domain model representing a job.
 */
data class Job(
    val id: String,
    val clientId: String,
    val clientName: String,
    val clientPhotoUrl: String? = null,
    val clientRating: Float?,
    val title: String,
    val description: String,
    val category: JobCategory,
    val subcategory: JobSubcategory?,
    val price: Int,
    val agreedPrice: Int? = null,
    val location: BiHLocationSelection,
    val timing: JobTiming,
    val selectedDate: Date?,
    val startDate: Date?,
    val endDate: Date?,
    val requirements: String?,
    val status: JobStatus,
    val assignedTo: String?,
    val createdAt: Date,
    val applicantCount: Int = 0
)
