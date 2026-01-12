package com.poslic.features.profile.presentation.profile.contract

import com.poslic.features.profile.domain.model.ReviewRole
import com.poslic.features.profile.presentation.model.ProfileError

/**
 * One-time side effects for Profile Screen
 */
sealed interface ProfileEffect {
    data object NavigateToEditProfile : ProfileEffect
    data object NavigateToChangePassword : ProfileEffect
    data object NavigateToMyInterests : ProfileEffect
    data class NavigateToReviewsList(val userId: String, val role: ReviewRole) : ProfileEffect
    data object NavigateToLogin : ProfileEffect
    data class ShowError(val error: ProfileError) : ProfileEffect
}
