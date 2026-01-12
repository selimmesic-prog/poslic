package com.poslic.features.profile.domain.model

/**
 * Enum representing the role context of a review.
 * - CLIENT: Review received when user was an employer (posted the job)
 * - TASKER: Review received when user was a worker (completed the job)
 */
enum class ReviewRole {
    CLIENT,
    TASKER
}
