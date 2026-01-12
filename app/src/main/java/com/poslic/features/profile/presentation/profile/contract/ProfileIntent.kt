package com.poslic.features.profile.presentation.profile.contract

import com.poslic.features.profile.domain.model.ReviewRole

/**
 * User intents/actions for Profile Screen
 */
sealed interface ProfileIntent {
    data object LoadProfile : ProfileIntent
    data object OnRefresh : ProfileIntent
    data class OnReviewTabSelected(val role: ReviewRole) : ProfileIntent
    data class OnSeeAllReviewsClicked(val role: ReviewRole) : ProfileIntent
    data object OnEditProfileClicked : ProfileIntent
    data object OnChangePasswordClicked : ProfileIntent
    data object OnMyInterestsClicked : ProfileIntent
    data object OnLogoutClicked : ProfileIntent
    data object OnLogoutConfirmed : ProfileIntent
    data object OnLogoutDismissed : ProfileIntent
}
