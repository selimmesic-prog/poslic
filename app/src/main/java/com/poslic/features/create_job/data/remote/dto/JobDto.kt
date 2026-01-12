package com.poslic.features.create_job.data.remote.dto

import com.poslic.features.create_job.domain.model.BiHEntity
import com.poslic.features.create_job.domain.model.BiHLocationSelection
import com.poslic.features.create_job.domain.model.FederationCanton
import com.poslic.features.create_job.domain.model.Job
import com.poslic.features.create_job.domain.model.JobCategory
import com.poslic.features.create_job.domain.model.JobStatus
import com.poslic.features.create_job.domain.model.JobSubcategory
import com.poslic.features.create_job.domain.model.JobTiming
import com.poslic.features.create_job.domain.model.RSRegion
import kotlinx.datetime.Instant
import kotlinx.datetime.toJavaInstant
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import java.util.Date

/**
 * DTO for job data to/from Supabase.
 */
@Serializable
data class JobDto(
    val id: String,
    @SerialName("client_id")
    val clientId: String,
    @SerialName("client_name")
    val clientName: String? = null,
    @SerialName("client_rating")
    val clientRating: Float? = null,
    val title: String,
    val description: String? = null,
    val category: String,
    val subcategory: String? = null,
    val price: Int,
    @SerialName("agreed_price")
    val agreedPrice: Int? = null,
    @SerialName("location_entity")
    val locationEntity: String? = null,
    @SerialName("location_canton")
    val locationCanton: String? = null,
    @SerialName("location_municipality")
    val locationMunicipality: String? = null,
    val timing: String = "flexible",
    @SerialName("selected_date")
    val selectedDate: Instant? = null,
    @SerialName("start_date")
    val startDate: Instant? = null,
    @SerialName("end_date")
    val endDate: Instant? = null,
    val requirements: String? = null,
    val status: String = "open",
    @SerialName("assigned_to")
    val assignedTo: String? = null,
    @SerialName("created_at")
    val createdAt: Instant? = null
) {
    fun toDomain(): Job {
        return Job(
            id = id,
            clientId = clientId,
            clientName = clientName ?: "",
            clientRating = clientRating,
            title = title,
            description = description ?: "",
            category = parseCategory(category),
            subcategory = subcategory?.let { parseSubcategory(it) },
            price = price,
            agreedPrice = agreedPrice,
            location = parseLocation(),
            timing = parseTiming(timing),
            selectedDate = selectedDate?.let { Date.from(it.toJavaInstant()) },
            startDate = startDate?.let { Date.from(it.toJavaInstant()) },
            endDate = endDate?.let { Date.from(it.toJavaInstant()) },
            requirements = requirements,
            status = parseStatus(status),
            assignedTo = assignedTo,
            createdAt = createdAt?.let { Date.from(it.toJavaInstant()) } ?: Date()
        )
    }

    private fun parseCategory(value: String): JobCategory {
        return JobCategory.entries.find { it.name == value } ?: JobCategory.OTHER
    }

    private fun parseSubcategory(value: String): JobSubcategory? {
        return JobSubcategory.entries.find { it.name == value }
    }

    private fun parseLocation(): BiHLocationSelection {
        val entity = locationEntity?.let { name ->
            BiHEntity.entries.find { it.name == name }
        }
        val canton = locationCanton?.let { name ->
            FederationCanton.entries.find { it.name == name }
        }
        val region = locationCanton?.let { name ->
            RSRegion.entries.find { it.name == name }
        }

        return BiHLocationSelection(
            entity = entity,
            canton = canton,
            region = region,
            municipality = locationMunicipality ?: ""
        )
    }

    private fun parseTiming(value: String): JobTiming {
        return when (value) {
            "one_day" -> JobTiming.ONE_DAY
            "period" -> JobTiming.PERIOD
            else -> JobTiming.FLEXIBLE
        }
    }

    private fun parseStatus(value: String): JobStatus {
        return JobStatus.entries.find { it.name.equals(value, ignoreCase = true) } ?: JobStatus.OPEN
    }
}

/**
 * DTO for inserting a new job
 */
@Serializable
data class JobInsertDto(
    @SerialName("client_id")
    val clientId: String,
    @SerialName("client_name")
    val clientName: String,
    @SerialName("client_rating")
    val clientRating: Float? = null,
    val title: String,
    val description: String,
    val category: String,
    val subcategory: String? = null,
    val price: Int,
    @SerialName("location_entity")
    val locationEntity: String?,
    @SerialName("location_canton")
    val locationCanton: String?,
    @SerialName("location_municipality")
    val locationMunicipality: String,
    val timing: String,
    @SerialName("selected_date")
    val selectedDate: Instant? = null,
    @SerialName("start_date")
    val startDate: Instant? = null,
    @SerialName("end_date")
    val endDate: Instant? = null,
    val requirements: String? = null,
    val status: String = "open"
)
