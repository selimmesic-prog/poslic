package com.poslic.features.profile.presentation.profile.contract

import com.poslic.features.profile.domain.model.Review
import com.poslic.features.profile.domain.model.ReviewRole
import com.poslic.features.profile.domain.model.UserProfile

/**
 * UI State for Profile Screen (private/own profile)
 */
data class ProfileState(
    val profile: UserProfile? = null,
    val reviews: List<Review> = emptyList(),
    val selectedReviewTab: ReviewRole = ReviewRole.TASKER,
    val isLoading: Boolean = false,
    val isReviewsLoading: Boolean = false,
    val showLogoutDialog: Boolean = false
)
