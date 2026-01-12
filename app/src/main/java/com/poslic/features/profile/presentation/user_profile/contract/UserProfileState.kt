package com.poslic.features.profile.presentation.user_profile.contract

import com.poslic.features.profile.domain.model.Review
import com.poslic.features.profile.domain.model.ReviewRole
import com.poslic.features.profile.domain.model.UserProfile

/**
 * UI State for User Profile Screen (public view of another user)
 */
data class UserProfileState(
    val userId: String = "",
    val profile: UserProfile? = null,
    val reviews: List<Review> = emptyList(),
    val selectedReviewTab: ReviewRole = ReviewRole.TASKER,
    val isLoading: Boolean = false,
    val isReviewsLoading: Boolean = false,
    val isContactVisible: Boolean = false
)
