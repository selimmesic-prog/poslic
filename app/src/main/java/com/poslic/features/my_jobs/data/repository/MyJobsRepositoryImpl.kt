package com.poslic.features.my_jobs.data.repository

import android.util.Log
import com.poslic.core.utils.containsBosnian
import com.poslic.features.create_job.data.remote.dto.JobDto
import com.poslic.features.create_job.domain.model.Job
import com.poslic.features.create_job.domain.model.JobStatus
import com.poslic.features.job_details.data.repository.ApplicationDto
import com.poslic.features.my_jobs.domain.model.Application
import com.poslic.features.my_jobs.domain.model.ApplicationStatus
import com.poslic.features.my_jobs.domain.model.PaginatedApplications
import com.poslic.features.my_jobs.domain.model.PaginatedListings
import com.poslic.features.my_jobs.domain.repository.ApplicationCounts
import com.poslic.features.my_jobs.domain.repository.ListingCounts
import com.poslic.features.my_jobs.domain.repository.MyJobsRepository
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.postgrest.query.Order
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.datetime.toJavaInstant
import java.util.Date

/**
 * Supabase implementation of MyJobsRepository.
 */
class MyJobsRepositoryImpl(
    private val postgrest: Postgrest,
    private val auth: Auth
) : MyJobsRepository {

    companion object {
        private const val TAG = "MyJobsRepository"
    }

    override suspend fun getMyApplications(statusFilter: ApplicationStatus?): List<Application> {
        val currentUserId = auth.currentUserOrNull()?.id
            ?: throw IllegalStateException("User not authenticated")

        Log.d(TAG, "getMyApplications: currentUserId=$currentUserId, statusFilter=$statusFilter")

        val applications = if (statusFilter != null) {
            val statusValue = applicationStatusToString(statusFilter)
            Log.d(TAG, "getMyApplications: fetching with status=$statusValue")
            postgrest.from("applications")
                .select {
                    filter {
                        eq("applicant_id", currentUserId)
                        eq("status", statusValue)
                    }
                    order("applied_at", Order.DESCENDING)
                }
                .decodeList<ApplicationDto>()
        } else {
            Log.d(TAG, "getMyApplications: fetching all applications")
            postgrest.from("applications")
                .select {
                    filter { eq("applicant_id", currentUserId) }
                    order("applied_at", Order.DESCENDING)
                }
                .decodeList<ApplicationDto>()
        }

        Log.d(TAG, "getMyApplications: found ${applications.size} applications")
        applications.forEach { app ->
            Log.d(TAG, "getMyApplications: app id=${app.id}, jobId=${app.jobId}, status=${app.status}, applicantId=${app.applicantId}")
        }

        return coroutineScope {
            applications.map { app ->
                async {
                    val job = postgrest.from("jobs")
                        .select {
                            filter { eq("id", app.jobId) }
                        }
                        .decodeList<JobDto>()
                        .firstOrNull() ?: return@async null

                    Application(
                        id = app.id,
                        jobId = app.jobId,
                        jobTitle = job.title,
                        jobPrice = job.price,
                        jobCategory = job.category,
                        jobLocation = job.locationMunicipality ?: "",
                        clientId = job.clientId,
                        clientName = job.clientName ?: "",
                        applicantId = currentUserId,
                        status = parseApplicationStatus(app.status),
                        appliedAt = app.appliedAt?.let { Date.from(it.toJavaInstant()) } ?: Date()
                    )
                }
            }.awaitAll().filterNotNull()
        }
    }

    override suspend fun getMyApplicationsPaginated(
        statusFilter: ApplicationStatus?,
        jobStatusFilter: String?,
        searchQuery: String?,
        limit: Int,
        lastDocumentId: String?
    ): PaginatedApplications {
        val currentUserId = auth.currentUserOrNull()?.id
            ?: throw IllegalStateException("User not authenticated")

        Log.d(TAG, "getMyApplicationsPaginated: currentUserId=$currentUserId, statusFilter=$statusFilter, jobStatusFilter=$jobStatusFilter")

        val isSearching = !searchQuery.isNullOrBlank()
        val fetchLimit = if (isSearching) 500 else limit + 1

        val applications = if (statusFilter != null) {
            val statusValue = applicationStatusToString(statusFilter)
            Log.d(TAG, "getMyApplicationsPaginated: fetching with status=$statusValue")
            postgrest.from("applications")
                .select {
                    filter {
                        eq("applicant_id", currentUserId)
                        eq("status", statusValue)
                    }
                    order("applied_at", Order.DESCENDING)
                    limit(fetchLimit.toLong())
                }
                .decodeList<ApplicationDto>()
        } else {
            Log.d(TAG, "getMyApplicationsPaginated: fetching all applications")
            postgrest.from("applications")
                .select {
                    filter { eq("applicant_id", currentUserId) }
                    order("applied_at", Order.DESCENDING)
                    limit(fetchLimit.toLong())
                }
                .decodeList<ApplicationDto>()
        }

        Log.d(TAG, "getMyApplicationsPaginated: found ${applications.size} raw applications")
        applications.forEach { app ->
            Log.d(TAG, "getMyApplicationsPaginated: app id=${app.id}, jobId=${app.jobId}, status=${app.status}, applicantId=${app.applicantId}")
        }

        // Build applications with job details in parallel
        val fullApplications = coroutineScope {
            applications.map { app ->
                async {
                    val job = postgrest.from("jobs")
                        .select {
                            filter { eq("id", app.jobId) }
                        }
                        .decodeList<JobDto>()
                        .firstOrNull() ?: return@async null

                    Application(
                        id = app.id,
                        jobId = app.jobId,
                        jobTitle = job.title,
                        jobPrice = job.price,
                        jobCategory = job.category,
                        jobLocation = job.locationMunicipality ?: "",
                        clientId = job.clientId,
                        clientName = job.clientName ?: "",
                        applicantId = currentUserId,
                        status = parseApplicationStatus(app.status),
                        appliedAt = app.appliedAt?.let { Date.from(it.toJavaInstant()) } ?: Date(),
                        jobStatus = job.status
                    )
                }
            }.awaitAll().filterNotNull()
        }

        // Apply client-side filtering
        val filteredApplications = fullApplications.filter { app ->
            val matchesJobStatus = when (jobStatusFilter) {
                null -> true
                "completed" -> app.jobStatus?.equals("completed", ignoreCase = true) == true ||
                    app.jobStatus?.equals("paid", ignoreCase = true) == true
                "in_progress" -> {
                    val isCompleted = app.jobStatus?.equals("completed", ignoreCase = true) == true ||
                        app.jobStatus?.equals("paid", ignoreCase = true) == true
                    !isCompleted
                }
                else -> app.jobStatus?.equals(jobStatusFilter, ignoreCase = true) == true
            }
            val matchesSearch = searchQuery.isNullOrBlank() ||
                app.jobTitle.containsBosnian(searchQuery)
            matchesJobStatus && matchesSearch
        }

        val hasMore = if (isSearching) false else filteredApplications.size > limit
        val resultApplications = filteredApplications.take(limit)

        return PaginatedApplications(
            applications = resultApplications,
            hasMore = hasMore,
            lastDocumentId = resultApplications.lastOrNull()?.id
        )
    }

    override suspend fun getMyListings(statusFilter: String?): List<Job> {
        val currentUserId = auth.currentUserOrNull()?.id
            ?: throw IllegalStateException("User not authenticated")

        val jobs = if (statusFilter != null) {
            postgrest.from("jobs")
                .select {
                    filter {
                        eq("client_id", currentUserId)
                        eq("status", statusFilter)
                    }
                    order("created_at", Order.DESCENDING)
                }
                .decodeList<JobDto>()
        } else {
            postgrest.from("jobs")
                .select {
                    filter { eq("client_id", currentUserId) }
                    order("created_at", Order.DESCENDING)
                }
                .decodeList<JobDto>()
        }

        return jobs.map { it.toDomain() }
    }

    override suspend fun getMyListingsPaginated(
        statusFilter: String?,
        searchQuery: String?,
        limit: Int,
        lastDocumentId: String?
    ): PaginatedListings {
        val currentUserId = auth.currentUserOrNull()?.id
            ?: throw IllegalStateException("User not authenticated")

        val isSearching = !searchQuery.isNullOrBlank()
        val fetchLimit = if (isSearching) 500 else limit + 1

        val jobs = postgrest.from("jobs")
            .select {
                filter { eq("client_id", currentUserId) }
                order("created_at", Order.DESCENDING)
                limit(fetchLimit.toLong())
            }
            .decodeList<JobDto>()

        val listings = jobs.map { it.toDomain() }

        // Fetch applicant counts for OPEN jobs in parallel
        val openJobIds = listings.filter { it.status == JobStatus.OPEN }.map { it.id }
        val applicantCounts = if (openJobIds.isNotEmpty()) {
            coroutineScope {
                openJobIds.map { jobId ->
                    async {
                        val count = postgrest.from("applications")
                            .select {
                                filter { eq("job_id", jobId) }
                            }
                            .decodeList<ApplicationDto>()
                            .size
                        jobId to count
                    }
                }.awaitAll().toMap()
            }
        } else {
            emptyMap()
        }

        // Update jobs with applicant counts
        val listingsWithCounts = listings.map { job ->
            if (job.status == JobStatus.OPEN) {
                job.copy(applicantCount = applicantCounts[job.id] ?: 0)
            } else {
                job
            }
        }

        // Apply client-side filtering
        val filteredListings = listingsWithCounts.filter { job ->
            val matchesStatus = statusFilter == null ||
                job.status.name.equals(statusFilter, ignoreCase = true) ||
                (statusFilter == "completed" && job.status == JobStatus.PAID)
            val matchesSearch = searchQuery.isNullOrBlank() ||
                job.title.containsBosnian(searchQuery)
            matchesStatus && matchesSearch
        }

        val hasMore = if (isSearching) false else filteredListings.size > limit
        val resultListings = filteredListings.take(limit)

        return PaginatedListings(
            listings = resultListings,
            hasMore = hasMore,
            lastDocumentId = resultListings.lastOrNull()?.id
        )
    }

    override suspend fun getJobApplicants(jobId: String): List<Application> {
        val applications = postgrest.from("applications")
            .select {
                filter { eq("job_id", jobId) }
                order("applied_at", Order.DESCENDING)
            }
            .decodeList<ApplicationDto>()

        // Get job details
        val job = postgrest.from("jobs")
            .select {
                filter { eq("id", jobId) }
            }
            .decodeList<JobDto>()
            .firstOrNull() ?: return emptyList()

        return applications.map { app ->
            Application(
                id = app.id,
                jobId = jobId,
                jobTitle = job.title,
                jobPrice = job.price,
                jobCategory = job.category,
                jobLocation = job.locationMunicipality ?: "",
                clientId = job.clientId,
                clientName = job.clientName ?: "",
                applicantId = app.applicantId,
                status = parseApplicationStatus(app.status),
                appliedAt = app.appliedAt?.let { Date.from(it.toJavaInstant()) } ?: Date()
            )
        }
    }

    override suspend fun withdrawApplication(applicationId: String) {
        postgrest.from("applications")
            .update(mapOf("status" to "withdrawn")) {
                filter { eq("id", applicationId) }
            }
    }

    override suspend fun deleteJob(jobId: String) {
        val currentUserId = auth.currentUserOrNull()?.id
            ?: throw IllegalStateException("User not authenticated")

        Log.d(TAG, "deleteJob: Deleting job $jobId for user $currentUserId")

        // First, delete all applications for this job
        postgrest.from("applications")
            .delete {
                filter { eq("job_id", jobId) }
            }

        // Then delete the job itself
        postgrest.from("jobs")
            .delete {
                filter {
                    eq("id", jobId)
                    eq("client_id", currentUserId)
                }
            }

        Log.d(TAG, "deleteJob: Job $jobId deleted successfully")
    }

    override suspend fun getApplicationCounts(): ApplicationCounts {
        val currentUserId = auth.currentUserOrNull()?.id
            ?: throw IllegalStateException("User not authenticated")

        // Fetch all applications for current user
        val applications = postgrest.from("applications")
            .select {
                filter { eq("applicant_id", currentUserId) }
            }
            .decodeList<ApplicationDto>()

        val pending = applications.count { it.status == "pending" }
        val acceptedApps = applications.filter { it.status == "accepted" }

        // Get job statuses for accepted applications
        val jobIds = acceptedApps.map { it.jobId }.distinct()
        var accepted = 0
        var completed = 0

        if (jobIds.isNotEmpty()) {
            val jobs = coroutineScope {
                jobIds.map { jobId ->
                    async {
                        postgrest.from("jobs")
                            .select {
                                filter { eq("id", jobId) }
                            }
                            .decodeList<JobDto>()
                            .firstOrNull()
                    }
                }.awaitAll().filterNotNull()
            }

            jobs.forEach { job ->
                val status = job.status.lowercase()
                if (status == "completed" || status == "paid") {
                    completed++
                } else {
                    accepted++
                }
            }
        }

        return ApplicationCounts(
            total = pending + accepted + completed,
            pending = pending,
            accepted = accepted,
            completed = completed
        )
    }

    override suspend fun getListingCounts(): ListingCounts {
        val currentUserId = auth.currentUserOrNull()?.id
            ?: throw IllegalStateException("User not authenticated")

        val jobs = postgrest.from("jobs")
            .select {
                filter { eq("client_id", currentUserId) }
            }
            .decodeList<JobDto>()

        val open = jobs.count { it.status.equals("open", ignoreCase = true) }
        val inProgress = jobs.count { it.status.equals("in_progress", ignoreCase = true) }
        val completed = jobs.count {
            it.status.equals("completed", ignoreCase = true) ||
                it.status.equals("paid", ignoreCase = true)
        }

        return ListingCounts(
            total = open + inProgress + completed,
            open = open,
            inProgress = inProgress,
            completed = completed
        )
    }

    private fun parseApplicationStatus(value: String): ApplicationStatus {
        return when (value.lowercase()) {
            "pending" -> ApplicationStatus.PENDING
            "accepted" -> ApplicationStatus.ACCEPTED
            "rejected" -> ApplicationStatus.REJECTED
            "withdrawn" -> ApplicationStatus.WITHDRAWN
            else -> ApplicationStatus.PENDING
        }
    }

    private fun applicationStatusToString(status: ApplicationStatus): String {
        return when (status) {
            ApplicationStatus.PENDING -> "pending"
            ApplicationStatus.ACCEPTED -> "accepted"
            ApplicationStatus.REJECTED -> "rejected"
            ApplicationStatus.WITHDRAWN -> "withdrawn"
        }
    }
}
