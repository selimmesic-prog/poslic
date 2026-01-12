package com.poslic.features.profile.presentation.user_profile.contract

import com.poslic.features.profile.domain.model.ReviewRole

/**
 * User intents/actions for User Profile Screen
 */
sealed interface UserProfileIntent {
    data class LoadProfile(val userId: String) : UserProfileIntent
    data class OnReviewTabSelected(val role: ReviewRole) : UserProfileIntent
    data object OnBackClicked : UserProfileIntent
}
