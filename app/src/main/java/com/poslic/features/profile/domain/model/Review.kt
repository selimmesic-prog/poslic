package com.poslic.features.profile.domain.model

import java.util.Date

/**
 * Domain model representing a review.
 */
data class Review(
    val id: String,
    val revieweeId: String,
    val reviewerId: String,
    val reviewerName: String,
    val jobId: String,
    val jobTitle: String,
    val rating: Int,
    val comment: String,
    val role: ReviewRole,
    val createdAt: Date
)
