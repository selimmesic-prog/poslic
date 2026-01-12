package com.poslic.features.profile.presentation.user_profile.contract

import com.poslic.features.profile.presentation.model.ProfileError

/**
 * One-time side effects for User Profile Screen
 */
sealed interface UserProfileEffect {
    data object NavigateBack : UserProfileEffect
    data class ShowError(val error: ProfileError) : UserProfileEffect
}
