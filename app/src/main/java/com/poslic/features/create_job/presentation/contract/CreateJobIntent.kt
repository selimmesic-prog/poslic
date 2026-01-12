package com.poslic.features.create_job.presentation.contract

import com.poslic.features.create_job.domain.model.BiHEntity
import com.poslic.features.create_job.domain.model.FederationCanton
import com.poslic.features.create_job.domain.model.JobCategory
import com.poslic.features.create_job.domain.model.JobSubcategory
import com.poslic.features.create_job.domain.model.JobTiming
import com.poslic.features.create_job.domain.model.RSRegion
import java.util.Date

/**
 * User intents/actions for Create Job Screen
 */
sealed interface CreateJobIntent {
    data class OnTitleChanged(val title: String) : CreateJobIntent
    data class OnDescriptionChanged(val description: String) : CreateJobIntent
    data class OnCategorySelected(val category: JobCategory) : CreateJobIntent
    data class OnSubcategorySelected(val subcategory: JobSubcategory?) : CreateJobIntent
    data class OnPriceChanged(val price: String) : CreateJobIntent
    data class OnEntitySelected(val entity: BiHEntity) : CreateJobIntent
    data class OnCantonSelected(val canton: FederationCanton) : CreateJobIntent
    data class OnRegionSelected(val region: RSRegion) : CreateJobIntent
    data class OnMunicipalitySelected(val municipality: String) : CreateJobIntent
    data class OnTimingSelected(val timing: JobTiming) : CreateJobIntent
    data class OnRequirementsChanged(val requirements: String) : CreateJobIntent

    // Date selection intents
    data class OnDateSelected(val date: Date) : CreateJobIntent
    data class OnStartDateSelected(val date: Date) : CreateJobIntent
    data class OnEndDateSelected(val date: Date) : CreateJobIntent
    data object OnShowDatePicker : CreateJobIntent
    data object OnHideDatePicker : CreateJobIntent
    data object OnShowStartDatePicker : CreateJobIntent
    data object OnHideStartDatePicker : CreateJobIntent
    data object OnShowEndDatePicker : CreateJobIntent
    data object OnHideEndDatePicker : CreateJobIntent

    data object OnShowCategoryPicker : CreateJobIntent
    data object OnHideCategoryPicker : CreateJobIntent
    data object OnShowLocationPicker : CreateJobIntent
    data object OnHideLocationPicker : CreateJobIntent
    data object OnCreateClicked : CreateJobIntent
    data object OnBackClicked : CreateJobIntent

    // Debug only
    data object OnFillDummyData : CreateJobIntent
}
