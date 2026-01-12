package com.poslic.features.create_job.presentation.model

import androidx.annotation.StringRes
import com.poslic.R

/**
 * Validation errors for job creation form.
 */
sealed class CreateJobValidationError(@StringRes val messageResId: Int) {
    data object TitleRequired : CreateJobValidationError(R.string.error_title_required)
    data object TitleTooShort : CreateJobValidationError(R.string.error_title_too_short)
    data object DescriptionRequired : CreateJobValidationError(R.string.error_description_required)
    data object DescriptionTooShort : CreateJobValidationError(R.string.error_description_too_short)
    data object CategoryRequired : CreateJobValidationError(R.string.error_category_required)
    data object PriceRequired : CreateJobValidationError(R.string.error_price_required)
    data object PriceInvalid : CreateJobValidationError(R.string.error_price_invalid)
    data object LocationRequired : CreateJobValidationError(R.string.error_location_required)
    data object DateRequired : CreateJobValidationError(R.string.error_date_required)
    data object StartDateRequired : CreateJobValidationError(R.string.error_start_date_required)
    data object EndDateRequired : CreateJobValidationError(R.string.error_end_date_required)
    data object EndDateBeforeStart : CreateJobValidationError(R.string.error_end_date_before_start)
}

/**
 * Errors for job creation operations.
 */
sealed class CreateJobError(@StringRes val messageResId: Int) {
    data object CreationFailed : CreateJobError(R.string.error_job_creation_failed)
    data object NotAuthenticated : CreateJobError(R.string.error_not_authenticated)
    data object NetworkError : CreateJobError(R.string.error_network)

    companion object {
        fun fromException(error: Throwable): CreateJobError {
            val message = error.message?.lowercase() ?: ""
            return when {
                message.contains("not authenticated") -> NotAuthenticated
                message.contains("network") -> NetworkError
                else -> CreationFailed
            }
        }
    }
}
