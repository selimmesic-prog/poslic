package com.poslic.features.home.presentation

import com.poslic.R
import com.poslic.core.presentation.BaseViewModel
import com.poslic.features.auth.domain.usecase.GetCurrentUserUseCase
import com.poslic.features.create_job.domain.model.BiHEntity
import com.poslic.features.home.domain.model.HomeFilters
import com.poslic.features.home.domain.model.SwipeDirection
import com.poslic.features.home.domain.usecase.GetAvailableJobsUseCase
import com.poslic.features.home.domain.usecase.RecordSwipeUseCase
import com.poslic.features.home.domain.usecase.ResetSkippedJobsUseCase
import com.poslic.features.home.presentation.contract.HomeEffect
import com.poslic.features.home.presentation.contract.HomeIntent
import com.poslic.features.home.presentation.contract.HomeState
import com.poslic.features.home.presentation.model.HomeError

/**
 * ViewModel for Home screen.
 */
class HomeViewModel(
    private val getAvailableJobsUseCase: GetAvailableJobsUseCase,
    private val recordSwipeUseCase: RecordSwipeUseCase,
    private val resetSkippedJobsUseCase: ResetSkippedJobsUseCase,
    private val getCurrentUserUseCase: GetCurrentUserUseCase
) : BaseViewModel<HomeState, HomeIntent, HomeEffect>(HomeState()) {

    init {
        loadCurrentUser()
        loadJobs()
    }

    private fun loadCurrentUser() {
        launch {
            val result = getCurrentUserUseCase()
            result.fold(
                onSuccess = { user ->
                    setState {
                        copy(userName = user?.firstName?.takeIf { it.isNotBlank() }
                            ?: user?.displayName?.split(" ")?.firstOrNull())
                    }
                },
                onFailure = { /* Silently handle - greeting is not critical */ }
            )
        }
    }

    override fun onIntent(intent: HomeIntent) {
        when (intent) {
            is HomeIntent.OnLoadJobs -> loadJobs()
            is HomeIntent.OnRefresh -> refreshJobs()
            is HomeIntent.OnJobSwiped -> handleSwipe(intent.jobId, intent.direction, intent.proposedPrice)
            is HomeIntent.OnJobClicked -> setEffect { HomeEffect.NavigateToJobDetails(intent.jobId) }
            is HomeIntent.OnEmployerProfileClicked -> setEffect { HomeEffect.NavigateToUserProfile(intent.clientId) }
            is HomeIntent.OnShowFilters -> setState { copy(showFiltersSheet = true) }
            is HomeIntent.OnHideFilters -> setState { copy(showFiltersSheet = false) }
            is HomeIntent.OnCategoryToggle -> setState {
                val category = intent.category
                when {
                    category !in selectedFilterCategories -> {
                        // Not selected -> SELECT and EXPAND
                        copy(
                            selectedFilterCategories = selectedFilterCategories + category,
                            expandedFilterCategory = category
                        )
                    }
                    expandedFilterCategory != category -> {
                        // Selected but not expanded -> just EXPAND it
                        copy(expandedFilterCategory = category)
                    }
                    else -> {
                        // Selected and expanded -> DESELECT and COLLAPSE
                        val categorySubcats = category.subcategories.toSet()
                        copy(
                            selectedFilterCategories = selectedFilterCategories - category,
                            selectedFilterSubcategories = selectedFilterSubcategories - categorySubcats,
                            expandedFilterCategory = null
                        )
                    }
                }
            }
            is HomeIntent.OnSubcategoryToggle -> setState {
                val subcategory = intent.subcategory
                if (subcategory in selectedFilterSubcategories) {
                    // Remove subcategory
                    copy(selectedFilterSubcategories = selectedFilterSubcategories - subcategory)
                } else {
                    // Add subcategory
                    copy(selectedFilterSubcategories = selectedFilterSubcategories + subcategory)
                }
            }
            is HomeIntent.OnSelectAllSubcategories -> setState {
                // Clear all subcategories for this category (meaning "all" is selected)
                val categorySubcats = intent.category.subcategories.toSet()
                copy(selectedFilterSubcategories = selectedFilterSubcategories - categorySubcats)
            }
            // Multi-select location filter handlers
            is HomeIntent.OnEntityToggle -> setState {
                val entity = intent.entity
                when {
                    entity !in selectedEntities -> {
                        // Not selected -> SELECT and EXPAND
                        copy(
                            selectedEntities = selectedEntities + entity,
                            expandedEntity = entity
                        )
                    }
                    expandedEntity != entity -> {
                        // Selected but not expanded -> just EXPAND it
                        copy(expandedEntity = entity)
                    }
                    else -> {
                        // Selected and expanded -> DESELECT and COLLAPSE
                        // Also remove all cantons/regions/municipalities for this entity
                        val cantonsToRemove = when (entity) {
                            BiHEntity.FEDERATION -> selectedCantons
                            else -> emptySet()
                        }
                        val regionsToRemove = when (entity) {
                            BiHEntity.REPUBLIKA_SRPSKA -> selectedRegions
                            else -> emptySet()
                        }
                        copy(
                            selectedEntities = selectedEntities - entity,
                            selectedCantons = selectedCantons - cantonsToRemove,
                            selectedRegions = selectedRegions - regionsToRemove,
                            expandedEntity = null
                        )
                    }
                }
            }
            is HomeIntent.OnCantonToggle -> setState {
                val canton = intent.canton
                when {
                    canton !in selectedCantons -> {
                        // Not selected -> SELECT and EXPAND
                        copy(
                            selectedCantons = selectedCantons + canton,
                            expandedCanton = canton
                        )
                    }
                    expandedCanton != canton -> {
                        // Selected but not expanded -> just EXPAND it
                        copy(expandedCanton = canton)
                    }
                    else -> {
                        // Selected and expanded -> DESELECT and COLLAPSE
                        copy(
                            selectedCantons = selectedCantons - canton,
                            expandedCanton = null
                        )
                    }
                }
            }
            is HomeIntent.OnRegionToggle -> setState {
                val region = intent.region
                when {
                    region !in selectedRegions -> {
                        // Not selected -> SELECT and EXPAND
                        copy(
                            selectedRegions = selectedRegions + region,
                            expandedRegion = region
                        )
                    }
                    expandedRegion != region -> {
                        // Selected but not expanded -> just EXPAND it
                        copy(expandedRegion = region)
                    }
                    else -> {
                        // Selected and expanded -> DESELECT and COLLAPSE
                        copy(
                            selectedRegions = selectedRegions - region,
                            expandedRegion = null
                        )
                    }
                }
            }
            is HomeIntent.OnMunicipalityToggle -> setState {
                val municipality = intent.municipality
                if (municipality in selectedMunicipalities) {
                    copy(selectedMunicipalities = selectedMunicipalities - municipality)
                } else {
                    copy(selectedMunicipalities = selectedMunicipalities + municipality)
                }
            }
            is HomeIntent.OnSelectAllCantons -> setState {
                // Clear all cantons for this entity (meaning "all" is selected)
                copy(selectedCantons = emptySet(), expandedCanton = null)
            }
            is HomeIntent.OnSelectAllRegions -> setState {
                // Clear all regions for this entity (meaning "all" is selected)
                copy(selectedRegions = emptySet(), expandedRegion = null)
            }
            is HomeIntent.OnSelectAllMunicipalities -> setState {
                // Clear all municipalities (meaning "all" is selected)
                copy(selectedMunicipalities = emptySet())
            }
            is HomeIntent.OnClearFilters -> {
                setState {
                    copy(
                        selectedFilterCategories = emptySet(),
                        selectedFilterSubcategories = emptySet(),
                        expandedFilterCategory = null,
                        selectedEntities = emptySet(),
                        selectedCantons = emptySet(),
                        selectedRegions = emptySet(),
                        selectedMunicipalities = emptySet(),
                        expandedEntity = null,
                        expandedCanton = null,
                        expandedRegion = null,
                        filters = HomeFilters()
                    )
                }
            }
            is HomeIntent.OnApplyFilters -> applyFilters()
            is HomeIntent.OnResetSkippedJobs -> resetSkippedJobs()
            // Counteroffer intents
            is HomeIntent.OnJobLongPressed -> {
                setState {
                    copy(
                        showCounterOfferDialog = true,
                        counterOfferJobId = intent.jobId,
                        counterOfferOriginalPrice = intent.originalPrice,
                        counterOfferInputPrice = ""
                    )
                }
            }
            is HomeIntent.OnDismissCounterOfferDialog -> {
                setState {
                    copy(
                        showCounterOfferDialog = false,
                        counterOfferJobId = null,
                        counterOfferInputPrice = ""
                    )
                }
            }
            is HomeIntent.OnCounterOfferPriceChanged -> {
                setState { copy(counterOfferInputPrice = intent.price) }
            }
            is HomeIntent.OnSubmitCounterOffer -> {
                setState { copy(showCounterOfferDialog = false) }
                handleSwipe(intent.jobId, SwipeDirection.RIGHT, intent.proposedPrice)
            }
            is HomeIntent.OnJobAppliedExternally -> {
                // Remove the job from the list when applied from another screen (e.g., JobDetails)
                setState {
                    val updatedJobs = jobs.filter { it.id != intent.jobId }
                    copy(
                        jobs = updatedJobs,
                        isEmpty = updatedJobs.isEmpty()
                    )
                }
            }
        }
    }

    private fun refreshJobs() {
        setState { copy(isRefreshing = true) }
        loadJobs()
    }

    private fun applyFilters() {
        val currentState = state.value
        val newFilters = HomeFilters(
            categories = currentState.selectedFilterCategories,
            subcategories = currentState.selectedFilterSubcategories,
            locationEntities = currentState.selectedEntities.map { it.name }.toSet(),
            locationCantons = currentState.selectedCantons.map { it.name }.toSet(),
            locationRegions = currentState.selectedRegions.map { it.name }.toSet(),
            locationMunicipalities = currentState.selectedMunicipalities
        )
        setState { copy(filters = newFilters, showFiltersSheet = false) }
        loadJobs()
    }

    private fun loadJobs() {
        launch(
            onError = { error ->
                setState { copy(isLoading = false, isRefreshing = false) }
                setEffect { HomeEffect.ShowError(HomeError.fromException(error)) }
            }
        ) {
            setState { copy(isLoading = true) }

            val filters = state.value.filters.takeIf { it.hasActiveFilters() }
            val result = getAvailableJobsUseCase(filters)

            result.fold(
                onSuccess = { jobs ->
                    setState {
                        copy(
                            jobs = jobs,
                            isLoading = false,
                            isRefreshing = false,
                            isEmpty = jobs.isEmpty(),
                            currentCardIndex = 0
                        )
                    }
                },
                onFailure = { error ->
                    setState { copy(isLoading = false, isRefreshing = false) }
                    setEffect { HomeEffect.ShowError(HomeError.LoadJobsError) }
                }
            )
        }
    }

    private fun handleSwipe(jobId: String, direction: SwipeDirection, proposedPrice: Int? = null) {
        launch(
            onError = { error ->
                setEffect { HomeEffect.ShowError(HomeError.ApplyError) }
            }
        ) {
            val result = recordSwipeUseCase(
                RecordSwipeUseCase.Params(
                    jobId = jobId,
                    direction = direction,
                    proposedPrice = proposedPrice
                )
            )

            result.fold(
                onSuccess = {
                    // Remove swiped job from the list to prevent it from reappearing
                    setState {
                        val updatedJobs = jobs.filter { it.id != jobId }
                        copy(
                            jobs = updatedJobs,
                            isEmpty = updatedJobs.isEmpty()
                        )
                    }

                    // Show success message if applied
                    if (direction == SwipeDirection.RIGHT) {
                        val messageResId = if (proposedPrice != null) {
                            R.string.applied_with_counteroffer
                        } else {
                            R.string.applied_to_job
                        }
                        setEffect { HomeEffect.ShowAppliedMessage(messageResId) }
                    }
                },
                onFailure = { error ->
                    setEffect { HomeEffect.ShowError(HomeError.ApplyError) }
                }
            )
        }
    }

    private fun resetSkippedJobs() {
        launch(
            onError = { error ->
                setState { copy(isLoading = false) }
                setEffect { HomeEffect.ShowError(HomeError.LoadJobsError) }
            }
        ) {
            setState { copy(isLoading = true) }

            val result = resetSkippedJobsUseCase()

            result.fold(
                onSuccess = {
                    // Reload jobs after resetting
                    loadJobs()
                },
                onFailure = { error ->
                    setState { copy(isLoading = false) }
                    setEffect { HomeEffect.ShowError(HomeError.LoadJobsError) }
                }
            )
        }
    }
}
