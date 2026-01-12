package com.poslic.features.profile.data.remote.dto

import com.poslic.features.profile.domain.model.Review
import com.poslic.features.profile.domain.model.ReviewRole
import kotlinx.datetime.Instant
import kotlinx.datetime.toJavaInstant
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import java.util.Date

/**
 * DTO for review data from Supabase.
 */
@Serializable
data class ReviewDto(
    val id: String,
    @SerialName("reviewee_id")
    val revieweeId: String,
    @SerialName("reviewer_id")
    val reviewerId: String,
    @SerialName("reviewer_name")
    val reviewerName: String? = null,
    @SerialName("job_id")
    val jobId: String,
    @SerialName("job_title")
    val jobTitle: String? = null,
    val rating: Int,
    val comment: String? = null,
    val role: String,
    @SerialName("created_at")
    val createdAt: Instant? = null
) {
    fun toDomain(): Review {
        return Review(
            id = id,
            revieweeId = revieweeId,
            reviewerId = reviewerId,
            reviewerName = reviewerName ?: "",
            jobId = jobId,
            jobTitle = jobTitle ?: "",
            rating = rating,
            comment = comment ?: "",
            role = when (role) {
                "client" -> ReviewRole.CLIENT
                "tasker" -> ReviewRole.TASKER
                else -> ReviewRole.TASKER
            },
            createdAt = createdAt?.let { Date.from(it.toJavaInstant()) } ?: Date()
        )
    }
}
