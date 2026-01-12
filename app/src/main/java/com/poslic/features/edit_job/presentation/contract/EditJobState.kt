package com.poslic.features.edit_job.presentation.contract

import com.poslic.features.create_job.domain.model.BiHLocationSelection
import com.poslic.features.create_job.domain.model.JobCategory
import com.poslic.features.create_job.domain.model.JobSubcategory
import com.poslic.features.create_job.domain.model.JobTiming
import com.poslic.features.create_job.presentation.model.CreateJobValidationError
import java.util.Date

/**
 * UI State for Edit Job Screen
 */
data class EditJobState(
    val jobId: String = "",
    val title: String = "",
    val description: String = "",
    val category: JobCategory? = null,
    val subcategory: JobSubcategory? = null,
    val priceText: String = "",
    val location: BiHLocationSelection = BiHLocationSelection(),
    val timing: JobTiming = JobTiming.FLEXIBLE,
    val selectedDate: Date? = null,
    val startDate: Date? = null,
    val endDate: Date? = null,
    val requirements: String = "",
    val titleError: CreateJobValidationError? = null,
    val descriptionError: CreateJobValidationError? = null,
    val categoryError: CreateJobValidationError? = null,
    val priceError: CreateJobValidationError? = null,
    val locationError: CreateJobValidationError? = null,
    val dateError: CreateJobValidationError? = null,
    val isLoading: Boolean = true,
    val isSaving: Boolean = false,
    val showCategoryPicker: Boolean = false,
    val showLocationPicker: Boolean = false,
    val showDatePicker: Boolean = false,
    val showStartDatePicker: Boolean = false,
    val showEndDatePicker: Boolean = false
)
