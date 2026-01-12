package com.poslic.features.home.data.repository

import android.util.Log
import com.poslic.features.create_job.data.remote.dto.JobDto
import com.poslic.features.create_job.domain.model.Job
import com.poslic.features.create_job.domain.model.JobSubcategory
import com.poslic.features.home.domain.model.HomeFilters
import com.poslic.features.home.domain.model.SwipeDirection
import com.poslic.features.home.domain.repository.HomeRepository
import com.poslic.features.job_details.data.repository.ApplicationInsertDto
import com.poslic.features.job_details.data.repository.ApplicationDto
import com.poslic.features.profile.data.remote.dto.UserProfileDto
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.postgrest.query.Order
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Supabase implementation of HomeRepository.
 */
class HomeRepositoryImpl(
    private val postgrest: Postgrest,
    private val auth: Auth
) : HomeRepository {

    companion object {
        private const val TAG = "HomeRepository"
    }

    override suspend fun getAvailableJobs(filters: HomeFilters?): List<Job> {
        val currentUserId = auth.currentUserOrNull()?.id
            ?: throw IllegalStateException("User not authenticated")

        // Get jobs that user has already swiped on
        val swipedJobIds = getSwipedJobIds(currentUserId)

        // Get jobs that user has already applied to
        val appliedJobIds = getAppliedJobIds(currentUserId)

        // Get user's favorite categories for prioritization
        val favoriteCategories = getUserFavoriteCategories(currentUserId)

        // Determine effective subcategories to filter
        val effectiveSubcategories = mutableSetOf<JobSubcategory>()
        val selectedCategories = filters?.categories ?: emptySet()
        val selectedSubcategories = filters?.subcategories ?: emptySet()

        selectedCategories.forEach { category ->
            val categorySubcats = category.subcategories.toSet()
            val selectedFromCategory = selectedSubcategories.intersect(categorySubcats)
            if (selectedFromCategory.isEmpty()) {
                effectiveSubcategories.addAll(categorySubcats)
            } else {
                effectiveSubcategories.addAll(selectedFromCategory)
            }
        }

        // Build query
        val jobs = postgrest.from("jobs")
            .select {
                filter {
                    eq("status", "open")
                }
                order("created_at", Order.DESCENDING)
                limit(100)
            }
            .decodeList<JobDto>()

        // Filter in memory (Supabase has similar limitations to Firestore for complex queries)
        return jobs
            .map { it.toDomain() }
            .filter { job ->
                // Exclude user's own jobs, already swiped jobs, and already applied jobs
                val isNotOwnJob = job.clientId != currentUserId
                val isNotSwiped = job.id !in swipedJobIds
                val isNotApplied = job.id !in appliedJobIds

                // Apply category/subcategory filter
                val matchesCategoryFilter = if (selectedCategories.isEmpty()) {
                    true
                } else {
                    job.category in selectedCategories &&
                        (effectiveSubcategories.isEmpty() || job.subcategory in effectiveSubcategories)
                }

                // Apply location filters
                val locationEntities = filters?.locationEntities ?: emptySet()
                val locationCantons = filters?.locationCantons ?: emptySet()
                val locationRegions = filters?.locationRegions ?: emptySet()
                val locationMunicipalities = filters?.locationMunicipalities ?: emptySet()

                val matchesEntityFilter = if (locationEntities.isEmpty()) {
                    true
                } else {
                    job.location.entity?.name in locationEntities
                }

                val matchesCantonRegionFilter = when {
                    locationCantons.isEmpty() && locationRegions.isEmpty() -> true
                    locationCantons.isNotEmpty() -> job.location.canton?.name in locationCantons
                    locationRegions.isNotEmpty() -> job.location.region?.name in locationRegions
                    else -> true
                }

                val matchesMunicipalityFilter = if (locationMunicipalities.isEmpty()) {
                    true
                } else {
                    job.location.municipality in locationMunicipalities
                }

                isNotOwnJob && isNotSwiped && isNotApplied && matchesCategoryFilter &&
                    matchesEntityFilter && matchesCantonRegionFilter && matchesMunicipalityFilter
            }
            .take(50)
            .sortedWith(
                compareByDescending<Job> { it.category.name in favoriteCategories }
                    .thenByDescending { it.createdAt }
            )
    }

    private suspend fun getUserFavoriteCategories(userId: String): Set<String> {
        return try {
            val user = postgrest.from("users")
                .select {
                    filter { eq("id", userId) }
                }
                .decodeList<UserProfileDto>()
                .firstOrNull()

            user?.favoriteCategories?.toSet() ?: emptySet()
        } catch (e: Exception) {
            Log.e(TAG, "Failed to load favorite categories", e)
            emptySet()
        }
    }

    private suspend fun getSwipedJobIds(userId: String): Set<String> {
        val swipes = postgrest.from("swipes")
            .select {
                filter { eq("user_id", userId) }
            }
            .decodeList<SwipeDto>()

        return swipes.map { it.jobId }.toSet()
    }

    private suspend fun getAppliedJobIds(userId: String): Set<String> {
        val applications = postgrest.from("applications")
            .select {
                filter { eq("applicant_id", userId) }
            }
            .decodeList<ApplicationDto>()

        return applications.map { it.jobId }.toSet()
    }

    override suspend fun recordSwipe(jobId: String, direction: SwipeDirection) {
        val currentUserId = auth.currentUserOrNull()?.id
            ?: throw IllegalStateException("User not authenticated")

        val swipeInsert = SwipeInsertDto(
            userId = currentUserId,
            jobId = jobId,
            direction = when (direction) {
                SwipeDirection.LEFT -> "left"
                SwipeDirection.RIGHT -> "right"
            }
        )

        postgrest.from("swipes").insert(swipeInsert)
    }

    override suspend fun applyToJob(jobId: String, proposedPrice: Int?) {
        val currentUserId = auth.currentUserOrNull()?.id
            ?: throw IllegalStateException("User not authenticated")

        Log.d(TAG, "Applying to job: $jobId by user: $currentUserId")

        // Check if user has already applied to this job
        val existingApplications = postgrest.from("applications")
            .select {
                filter {
                    eq("applicant_id", currentUserId)
                    eq("job_id", jobId)
                }
            }
            .decodeList<ApplicationDto>()

        // Only create application if none exists
        if (existingApplications.isEmpty()) {
            val applicationInsert = ApplicationInsertDto(
                applicantId = currentUserId,
                jobId = jobId,
                status = "pending",
                proposedPrice = proposedPrice
            )

            postgrest.from("applications")
                .insert(applicationInsert)

            Log.d(TAG, "Application created successfully")
        }
    }

    override suspend fun resetSkippedJobs() {
        val currentUserId = auth.currentUserOrNull()?.id
            ?: throw IllegalStateException("User not authenticated")

        // Delete all LEFT swipes for current user
        postgrest.from("swipes")
            .delete {
                filter {
                    eq("user_id", currentUserId)
                    eq("direction", "left")
                }
            }
    }
}

/**
 * DTO for swipe data from Supabase
 */
@Serializable
data class SwipeDto(
    val id: String,
    @SerialName("user_id")
    val userId: String,
    @SerialName("job_id")
    val jobId: String,
    val direction: String
)

/**
 * DTO for inserting a swipe
 */
@Serializable
data class SwipeInsertDto(
    @SerialName("user_id")
    val userId: String,
    @SerialName("job_id")
    val jobId: String,
    val direction: String
)
