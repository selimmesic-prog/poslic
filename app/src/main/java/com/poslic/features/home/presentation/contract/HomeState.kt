package com.poslic.features.home.presentation.contract

import com.poslic.features.create_job.domain.model.BiHEntity
import com.poslic.features.create_job.domain.model.FederationCanton
import com.poslic.features.create_job.domain.model.Job
import com.poslic.features.create_job.domain.model.JobCategory
import com.poslic.features.create_job.domain.model.JobSubcategory
import com.poslic.features.create_job.domain.model.RSRegion
import com.poslic.features.home.domain.model.HomeFilters

/**
 * UI state for Home screen.
 */
data class HomeState(
    val jobs: List<Job> = emptyList(),
    val isLoading: Boolean = false,
    val isRefreshing: Boolean = false,
    val isEmpty: Boolean = false,
    val currentCardIndex: Int = 0,
    val unreadNotificationCount: Int = 0,
    val userName: String? = null,
    val showFiltersSheet: Boolean = false,
    val filters: HomeFilters = HomeFilters(),
    // Multi-select category filters
    val selectedFilterCategories: Set<JobCategory> = emptySet(),
    val selectedFilterSubcategories: Set<JobSubcategory> = emptySet(),
    val expandedFilterCategory: JobCategory? = null,
    // Multi-select location filters
    val selectedEntities: Set<BiHEntity> = emptySet(),
    val selectedCantons: Set<FederationCanton> = emptySet(),
    val selectedRegions: Set<RSRegion> = emptySet(),
    val selectedMunicipalities: Set<String> = emptySet(),
    val expandedEntity: BiHEntity? = null,
    val expandedCanton: FederationCanton? = null,
    val expandedRegion: RSRegion? = null,
    // Counteroffer dialog state
    val showCounterOfferDialog: Boolean = false,
    val counterOfferJobId: String? = null,
    val counterOfferOriginalPrice: Int = 0,
    val counterOfferInputPrice: String = ""
)
