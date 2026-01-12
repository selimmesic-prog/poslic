package com.poslic.features.edit_job.presentation.contract

import com.poslic.features.create_job.domain.model.BiHEntity
import com.poslic.features.create_job.domain.model.FederationCanton
import com.poslic.features.create_job.domain.model.JobCategory
import com.poslic.features.create_job.domain.model.JobSubcategory
import com.poslic.features.create_job.domain.model.JobTiming
import com.poslic.features.create_job.domain.model.RSRegion
import java.util.Date

/**
 * User intents for Edit Job screen.
 */
sealed interface EditJobIntent {
    data class LoadJob(val jobId: String) : EditJobIntent

    // Field changes
    data class OnTitleChanged(val title: String) : EditJobIntent
    data class OnDescriptionChanged(val description: String) : EditJobIntent
    data class OnCategorySelected(val category: JobCategory) : EditJobIntent
    data class OnSubcategorySelected(val subcategory: JobSubcategory?) : EditJobIntent
    data class OnPriceChanged(val price: String) : EditJobIntent
    data class OnEntitySelected(val entity: BiHEntity) : EditJobIntent
    data class OnCantonSelected(val canton: FederationCanton) : EditJobIntent
    data class OnRegionSelected(val region: RSRegion) : EditJobIntent
    data class OnMunicipalitySelected(val municipality: String) : EditJobIntent
    data class OnTimingSelected(val timing: JobTiming) : EditJobIntent
    data class OnDateSelected(val date: Date) : EditJobIntent
    data class OnStartDateSelected(val date: Date) : EditJobIntent
    data class OnEndDateSelected(val date: Date) : EditJobIntent
    data class OnRequirementsChanged(val requirements: String) : EditJobIntent

    // Pickers
    data object OnShowCategoryPicker : EditJobIntent
    data object OnHideCategoryPicker : EditJobIntent
    data object OnShowLocationPicker : EditJobIntent
    data object OnHideLocationPicker : EditJobIntent
    data object OnShowDatePicker : EditJobIntent
    data object OnHideDatePicker : EditJobIntent
    data object OnShowStartDatePicker : EditJobIntent
    data object OnHideStartDatePicker : EditJobIntent
    data object OnShowEndDatePicker : EditJobIntent
    data object OnHideEndDatePicker : EditJobIntent

    // Actions
    data object OnCancelClicked : EditJobIntent
    data object OnSaveClicked : EditJobIntent
}
