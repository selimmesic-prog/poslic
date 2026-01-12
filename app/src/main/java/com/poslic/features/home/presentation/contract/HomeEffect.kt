package com.poslic.features.home.presentation.contract

import androidx.annotation.StringRes
import com.poslic.features.home.presentation.model.HomeError

/**
 * One-time side effects for Home screen.
 */
sealed interface HomeEffect {
    data class NavigateToJobDetails(val jobId: String) : HomeEffect
    data class NavigateToUserProfile(val userId: String) : HomeEffect
    data class ShowError(val error: HomeError) : HomeEffect
    data class ShowAppliedMessage(@StringRes val messageResId: Int) : HomeEffect
}
