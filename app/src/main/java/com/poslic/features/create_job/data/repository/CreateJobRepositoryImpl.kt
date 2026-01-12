package com.poslic.features.create_job.data.repository

import android.util.Log
import com.poslic.core.cache.UserProfileCache
import com.poslic.features.create_job.data.remote.dto.JobDto
import com.poslic.features.create_job.data.remote.dto.JobInsertDto
import com.poslic.features.create_job.domain.model.BiHLocationSelection
import com.poslic.features.create_job.domain.model.Job
import com.poslic.features.create_job.domain.model.JobCategory
import com.poslic.features.create_job.domain.model.JobSubcategory
import com.poslic.features.create_job.domain.model.JobTiming
import com.poslic.features.create_job.domain.repository.CreateJobRepository
import com.poslic.features.profile.data.remote.dto.UserProfileDto
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.postgrest.Postgrest
import kotlinx.datetime.Instant
import java.util.Date

private const val TAG = "CreateJobRepository"

/**
 * Implementation of CreateJobRepository using Supabase.
 */
class CreateJobRepositoryImpl(
    private val postgrest: Postgrest,
    private val auth: Auth,
    private val userProfileCache: UserProfileCache
) : CreateJobRepository {

    override suspend fun createJob(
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
    ): String {
        val currentUser = auth.currentUserOrNull()
            ?: throw Exception("User not authenticated")

        // Get user profile for client info (cache-first)
        val userProfile = getUserProfile(currentUser.id)

        val jobInsert = JobInsertDto(
            clientId = currentUser.id,
            clientName = userProfile.displayName ?: "",
            clientRating = if (userProfile.clientRating > 0) userProfile.clientRating else null,
            title = title,
            description = description,
            category = category.name,
            subcategory = subcategory?.name,
            price = price,
            locationEntity = location.entity?.name,
            locationCanton = location.canton?.name ?: location.region?.name,
            locationMunicipality = location.municipality,
            timing = when (timing) {
                JobTiming.ONE_DAY -> "one_day"
                JobTiming.PERIOD -> "period"
                JobTiming.FLEXIBLE -> "flexible"
            },
            selectedDate = selectedDate?.let { Instant.fromEpochMilliseconds(it.time) },
            startDate = startDate?.let { Instant.fromEpochMilliseconds(it.time) },
            endDate = endDate?.let { Instant.fromEpochMilliseconds(it.time) },
            requirements = requirements?.takeIf { it.isNotBlank() }
        )

        // Insert job and get the created record
        val createdJob = postgrest.from("jobs")
            .insert(jobInsert) {
                select()
            }
            .decodeSingle<JobDto>()

        // Increment user's jobsCreated count
        postgrest.from("users")
            .update(mapOf("jobs_created" to (userProfile.jobsCreated + 1))) {
                filter { eq("id", currentUser.id) }
            }

        // Invalidate cache after updating jobs count
        userProfileCache.invalidate(currentUser.id)

        return createdJob.id
    }

    override suspend fun getJob(jobId: String): Job? {
        val dto = postgrest.from("jobs")
            .select {
                filter { eq("id", jobId) }
            }
            .decodeList<JobDto>()
            .firstOrNull()

        return dto?.toDomain()
    }

    override suspend fun updateJob(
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
    ) {
        val updates = mapOf(
            "title" to title,
            "description" to description,
            "category" to category.name,
            "subcategory" to subcategory?.name,
            "price" to price,
            "location_entity" to location.entity?.name,
            "location_canton" to (location.canton?.name ?: location.region?.name),
            "location_municipality" to location.municipality,
            "timing" to when (timing) {
                JobTiming.ONE_DAY -> "one_day"
                JobTiming.PERIOD -> "period"
                JobTiming.FLEXIBLE -> "flexible"
            },
            "selected_date" to selectedDate?.let { Instant.fromEpochMilliseconds(it.time).toString() },
            "start_date" to startDate?.let { Instant.fromEpochMilliseconds(it.time).toString() },
            "end_date" to endDate?.let { Instant.fromEpochMilliseconds(it.time).toString() },
            "requirements" to requirements?.takeIf { it.isNotBlank() }
        )

        postgrest.from("jobs")
            .update(updates) {
                filter { eq("id", jobId) }
            }
    }

    private suspend fun getUserProfile(userId: String): UserProfileDto {
        // Check cache first
        userProfileCache.get(userId)?.let { cached ->
            Log.d(TAG, "getUserProfile: returning cached profile for $userId")
            return cached
        }

        // Fetch from database
        Log.d(TAG, "getUserProfile: fetching from database for $userId")
        val userProfile = postgrest.from("users")
            .select {
                filter { eq("id", userId) }
            }
            .decodeList<UserProfileDto>()
            .firstOrNull()

        if (userProfile == null) {
            Log.e(TAG, "getUserProfile: User profile not found for $userId")
            throw Exception("User profile not found")
        }

        // Cache the profile
        userProfileCache.set(userId, userProfile)

        return userProfile
    }
}
