package com.poslic.features.create_job.domain.repository

import com.poslic.features.create_job.domain.model.BiHLocationSelection
import com.poslic.features.create_job.domain.model.Job
import com.poslic.features.create_job.domain.model.JobCategory
import com.poslic.features.create_job.domain.model.JobSubcategory
import com.poslic.features.create_job.domain.model.JobTiming
import java.util.Date

/**
 * Repository interface for job creation and update operations.
 */
interface CreateJobRepository {
    /**
     * Create a new job.
     * @return The ID of the created job
     * @throws Exception if creation fails
     */
    suspend fun createJob(
        title: String,
        description: String,
        category: JobCategory,
        subcategory: JobSubcategory?,
        price: Int,
        location: BiHLocationSelection,
        timing: JobTiming,
        selectedDate: Date?,
        startDate: Date?,
        endDate: Date?,
        requirements: String?
    ): String

    /**
     * Get a job by ID.
     * @return The job, or null if not found
     */
    suspend fun getJob(jobId: String): Job?

    /**
     * Update an existing job.
     * @throws Exception if update fails
     */
    suspend fun updateJob(
        jobId: String,
        title: String,
        description: String,
        category: JobCategory,
        subcategory: JobSubcategory?,
        price: Int,
        location: BiHLocationSelection,
        timing: JobTiming,
        selectedDate: Date?,
        startDate: Date?,
        endDate: Date?,
        requirements: String?
    )
}
