package com.poslic.features.job_details.data.repository

import android.util.Log
import com.poslic.features.create_job.data.remote.dto.JobDto
import com.poslic.features.create_job.domain.model.Job
import com.poslic.features.job_details.domain.model.Applicant
import com.poslic.features.job_details.domain.model.AssignedWorker
import com.poslic.features.job_details.domain.repository.JobDetailsRepository
import com.poslic.features.my_jobs.domain.model.ApplicationStatus
import com.poslic.features.profile.data.remote.dto.UserProfileDto
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.postgrest.Postgrest
import kotlinx.datetime.Instant
import kotlinx.datetime.toJavaInstant
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import java.util.Date

/**
 * Supabase implementation of JobDetailsRepository.
 */
class JobDetailsRepositoryImpl(
    private val postgrest: Postgrest,
    private val auth: Auth
) : JobDetailsRepository {

    companion object {
        private const val TAG = "JobDetailsRepo"
    }

    override suspend fun getJobById(jobId: String): Job {
        val dto = postgrest.from("jobs")
            .select {
                filter { eq("id", jobId) }
            }
            .decodeList<JobDto>()
            .firstOrNull()
            ?: throw Exception("Job not found")

        return dto.toDomain()
    }

    override suspend fun applyToJob(jobId: String) {
        val currentUserId = auth.currentUserOrNull()?.id
            ?: throw IllegalStateException("User not authenticated")

        Log.d(TAG, "Applying to job: $jobId by user: $currentUserId")

        val applicationInsert = ApplicationInsertDto(
            applicantId = currentUserId,
            jobId = jobId,
            status = "pending"
        )

        postgrest.from("applications")
            .insert(applicationInsert)

        Log.d(TAG, "Application created successfully")
    }

    override suspend fun hasUserApplied(jobId: String): Boolean {
        val currentUserId = auth.currentUserOrNull()?.id
            ?: throw IllegalStateException("User not authenticated")

        val applications = postgrest.from("applications")
            .select {
                filter {
                    eq("applicant_id", currentUserId)
                    eq("job_id", jobId)
                }
            }
            .decodeList<ApplicationDto>()

        return applications.isNotEmpty()
    }

    override suspend fun getJobApplicants(jobId: String): List<Applicant> {
        Log.d(TAG, "Querying applicants for jobId: $jobId")

        val applications = postgrest.from("applications")
            .select {
                filter { eq("job_id", jobId) }
            }
            .decodeList<ApplicationDto>()

        Log.d(TAG, "Found ${applications.size} application documents")

        return applications.mapNotNull { app ->
            // Fetch user details
            val user = postgrest.from("users")
                .select {
                    filter { eq("id", app.applicantId) }
                }
                .decodeList<UserProfileDto>()
                .firstOrNull() ?: return@mapNotNull null

            Applicant(
                applicationId = app.id,
                userId = app.applicantId,
                name = user.displayName?.ifEmpty { "Korisnik" } ?: "Korisnik",
                photoUrl = user.photoUrl,
                rating = user.taskerRating,
                status = parseApplicationStatus(app.status),
                appliedAt = app.appliedAt?.let { Date.from(it.toJavaInstant()) } ?: Date(),
                proposedPrice = app.proposedPrice
            )
        }
    }

    private fun parseApplicationStatus(value: String): ApplicationStatus {
        return when (value) {
            "pending" -> ApplicationStatus.PENDING
            "accepted" -> ApplicationStatus.ACCEPTED
            "rejected" -> ApplicationStatus.REJECTED
            else -> ApplicationStatus.PENDING
        }
    }

    override suspend fun getAssignedWorker(userId: String): AssignedWorker {
        val user = postgrest.from("users")
            .select {
                filter { eq("id", userId) }
            }
            .decodeList<UserProfileDto>()
            .firstOrNull()
            ?: throw Exception("User not found")

        return AssignedWorker(
            userId = userId,
            name = user.displayName?.ifEmpty { "Korisnik" } ?: "Korisnik",
            photoUrl = user.photoUrl,
            rating = user.taskerRating,
            phone = user.phone
        )
    }
}

/**
 * DTO for application data from Supabase
 */
@Serializable
data class ApplicationDto(
    val id: String,
    @SerialName("applicant_id")
    val applicantId: String,
    @SerialName("job_id")
    val jobId: String,
    val status: String = "pending",
    @SerialName("proposed_price")
    val proposedPrice: Int? = null,
    @SerialName("applied_at")
    val appliedAt: Instant? = null
)

/**
 * DTO for inserting an application
 */
@Serializable
data class ApplicationInsertDto(
    @SerialName("applicant_id")
    val applicantId: String,
    @SerialName("job_id")
    val jobId: String,
    val status: String = "pending",
    @SerialName("proposed_price")
    val proposedPrice: Int? = null
)
