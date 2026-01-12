package com.poslic.features.job_details.domain.repository

import com.poslic.features.create_job.domain.model.Job
import com.poslic.features.job_details.domain.model.Applicant
import com.poslic.features.job_details.domain.model.AssignedWorker

/**
 * Repository interface for job details operations.
 */
interface JobDetailsRepository {
    suspend fun getJobById(jobId: String): Job
    suspend fun applyToJob(jobId: String)
    suspend fun hasUserApplied(jobId: String): Boolean
    suspend fun getJobApplicants(jobId: String): List<Applicant>
    suspend fun getAssignedWorker(userId: String): AssignedWorker
}
