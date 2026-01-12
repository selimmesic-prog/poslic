package com.poslic.features.edit_job.presentation.contract

import androidx.annotation.StringRes

/**
 * One-time side effects for Edit Job screen.
 */
sealed interface EditJobEffect {
    data object NavigateBack : EditJobEffect
    data class ShowError(@StringRes val messageResId: Int) : EditJobEffect
    data class ShowSuccess(@StringRes val messageResId: Int) : EditJobEffect
}
