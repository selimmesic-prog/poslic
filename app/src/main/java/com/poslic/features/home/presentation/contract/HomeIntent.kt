package com.poslic.features.home.presentation.contract

import com.poslic.features.create_job.domain.model.BiHEntity
import com.poslic.features.create_job.domain.model.FederationCanton
import com.poslic.features.create_job.domain.model.JobCategory
import com.poslic.features.create_job.domain.model.JobSubcategory
import com.poslic.features.create_job.domain.model.RSRegion
import com.poslic.features.home.domain.model.SwipeDirection

/**
 * User intents for Home screen.
 */
sealed interface HomeIntent {
    data object OnLoadJobs : HomeIntent
    data object OnRefresh : HomeIntent
    data class OnJobSwiped(
        val jobId: String,
        val direction: SwipeDirection,
        val proposedPrice: Int? = null
    ) : HomeIntent
    data class OnJobClicked(val jobId: String) : HomeIntent
    data class OnEmployerProfileClicked(val clientId: String) : HomeIntent

    // Filter intents
    data object OnShowFilters : HomeIntent
    data object OnHideFilters : HomeIntent
    data class OnCategoryToggle(val category: JobCategory) : HomeIntent
    data class OnSubcategoryToggle(val category: JobCategory, val subcategory: JobSubcategory) : HomeIntent
    data class OnSelectAllSubcategories(val category: JobCategory) : HomeIntent
    // Multi-select location filter intents
    data class OnEntityToggle(val entity: BiHEntity) : HomeIntent
    data class OnCantonToggle(val canton: FederationCanton) : HomeIntent
    data class OnRegionToggle(val region: RSRegion) : HomeIntent
    data class OnMunicipalityToggle(val municipality: String) : HomeIntent
    data class OnSelectAllCantons(val entity: BiHEntity) : HomeIntent
    data class OnSelectAllRegions(val entity: BiHEntity) : HomeIntent
    data class OnSelectAllMunicipalities(val entity: BiHEntity) : HomeIntent
    data object OnClearFilters : HomeIntent
    data object OnApplyFilters : HomeIntent

    // Reset skipped jobs
    data object OnResetSkippedJobs : HomeIntent

    // Counteroffer intents
    data class OnJobLongPressed(val jobId: String, val originalPrice: Int) : HomeIntent
    data object OnDismissCounterOfferDialog : HomeIntent
    data class OnCounterOfferPriceChanged(val price: String) : HomeIntent
    data class OnSubmitCounterOffer(val jobId: String, val proposedPrice: Int) : HomeIntent

    // External apply intent (when job is applied from another screen like JobDetails)
    data class OnJobAppliedExternally(val jobId: String) : HomeIntent
}
