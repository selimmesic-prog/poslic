package com.poslic.features.my_jobs.presentation

import android.util.Log
import androidx.lifecycle.viewModelScope
import com.poslic.core.presentation.BaseViewModel
import com.poslic.features.my_jobs.domain.model.ApplicationStatus
import com.poslic.features.my_jobs.domain.repository.MyJobsRepository
import com.poslic.features.my_jobs.domain.usecase.GetMyApplicationsPaginatedUseCase
import com.poslic.features.my_jobs.domain.usecase.GetMyListingsPaginatedUseCase
import com.poslic.features.my_jobs.presentation.contract.ApplicationStatusFilter
import com.poslic.features.my_jobs.presentation.contract.ListingStatusFilter
import com.poslic.features.my_jobs.presentation.contract.MyJobsEffect
import com.poslic.features.my_jobs.presentation.contract.MyJobsIntent
import com.poslic.features.my_jobs.presentation.contract.MyJobsState
import com.poslic.features.my_jobs.presentation.contract.MyJobsTab
import com.poslic.features.my_jobs.presentation.model.MyJobsError
import kotlinx.coroutines.Job
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * ViewModel for My Jobs screen with Firestore pagination.
 */
class MyJobsViewModel(
    private val getMyApplicationsPaginatedUseCase: GetMyApplicationsPaginatedUseCase,
    private val getMyListingsPaginatedUseCase: GetMyListingsPaginatedUseCase,
    private val repository: MyJobsRepository
) : BaseViewModel<MyJobsState, MyJobsIntent, MyJobsEffect>(MyJobsState()) {

    private var searchJob: Job? = null

    override fun onIntent(intent: MyJobsIntent) {
        when (intent) {
            is MyJobsIntent.OnTabSelected -> handleTabSelected(intent.tab)
            is MyJobsIntent.OnApplicationClicked -> handleApplicationClicked(intent.jobId)
            is MyJobsIntent.OnListingClicked -> handleListingClicked(intent.jobId)
            is MyJobsIntent.OnCreateJobClicked -> setEffect { MyJobsEffect.NavigateToCreateJob }
            is MyJobsIntent.OnRefresh -> loadData()
            is MyJobsIntent.OnSearchQueryChanged -> handleSearchQueryChanged(intent.query)
            is MyJobsIntent.OnApplicationFilterSelected -> handleApplicationFilterSelected(intent.filter)
            is MyJobsIntent.OnListingFilterSelected -> handleListingFilterSelected(intent.filter)
            is MyJobsIntent.OnLoadMoreApplications -> handleLoadMoreApplications()
            is MyJobsIntent.OnLoadMoreListings -> handleLoadMoreListings()
            is MyJobsIntent.OnEditJobClicked -> handleEditJobClicked(intent.jobId)
            is MyJobsIntent.OnDeleteJobClicked -> handleDeleteJobClicked(intent.jobId)
            is MyJobsIntent.OnConfirmDeleteJob -> handleConfirmDeleteJob(intent.jobId)
        }
    }

    private fun handleTabSelected(tab: MyJobsTab) {
        setState { copy(selectedTab = tab) }
    }

    private fun handleSearchQueryChanged(query: String) {
        setState { copy(searchQuery = query) }

        // Cancel previous search job and debounce
        searchJob?.cancel()
        searchJob = viewModelScope.launch {
            delay(SEARCH_DEBOUNCE_MS)
            loadApplications(refresh = true)
            loadListings(refresh = true)
        }
    }

    private fun handleApplicationClicked(jobId: String) {
        setEffect { MyJobsEffect.NavigateToJobDetails(jobId) }
    }

    private fun handleListingClicked(jobId: String) {
        setEffect { MyJobsEffect.NavigateToJobDetails(jobId) }
    }

    private fun loadData() {
        loadApplications(refresh = true)
        loadListings(refresh = true)
        loadCounts()
    }

    private fun loadCounts() {
        launch(
            onError = { error ->
                Log.e(TAG, "Failed to load counts", error)
            }
        ) {
            // Load both application and listing counts in parallel
            coroutineScope {
                val appCountsDeferred = async { repository.getApplicationCounts() }
                val listCountsDeferred = async { repository.getListingCounts() }

                // Wait for both and update state
                val appCounts = appCountsDeferred.await()
                val applicationCountsMap = mapOf(
                    ApplicationStatusFilter.ACCEPTED to appCounts.accepted,
                    ApplicationStatusFilter.COMPLETED to appCounts.completed
                )
                setState { copy(applicationCounts = applicationCountsMap) }

                val listCounts = listCountsDeferred.await()
                val listingCountsMap = mapOf(
                    ListingStatusFilter.ALL to listCounts.total,
                    ListingStatusFilter.OPEN to listCounts.open,
                    ListingStatusFilter.IN_PROGRESS to listCounts.inProgress,
                    ListingStatusFilter.COMPLETED to listCounts.completed
                )
                setState { copy(listingCounts = listingCountsMap) }
            }
        }
    }

    private fun loadApplications(refresh: Boolean) {
        val currentState = state.value

        if (refresh) {
            Log.d(TAG, "Refreshing applications")
            setState {
                copy(
                    isLoadingApplications = true,
                    applications = emptyList(),
                    lastApplicationDocumentId = null
                )
            }
        } else {
            Log.d(TAG, "Loading more applications")
            setState { copy(isLoadingMoreApplications = true) }
        }

        val statusFilter = when (currentState.selectedApplicationFilter) {
            ApplicationStatusFilter.ACCEPTED -> ApplicationStatus.ACCEPTED
            ApplicationStatusFilter.COMPLETED -> ApplicationStatus.ACCEPTED // Completed jobs must have accepted application
        }

        val jobStatusFilter = when (currentState.selectedApplicationFilter) {
            ApplicationStatusFilter.ACCEPTED -> "in_progress" // Exclude completed/paid jobs
            ApplicationStatusFilter.COMPLETED -> "completed"  // Only completed/paid jobs
        }

        launch(
            onError = { error ->
                Log.e(TAG, "Failed to load applications", error)
                setState {
                    copy(
                        isLoadingApplications = false,
                        isLoadingMoreApplications = false
                    )
                }
                setEffect { MyJobsEffect.ShowError(MyJobsError.LoadApplicationsFailed) }
            }
        ) {
            val params = GetMyApplicationsPaginatedUseCase.Params(
                statusFilter = statusFilter,
                jobStatusFilter = jobStatusFilter,
                searchQuery = currentState.searchQuery.takeIf { it.isNotBlank() },
                lastDocumentId = if (refresh) null else currentState.lastApplicationDocumentId
            )
            val result = getMyApplicationsPaginatedUseCase(params)
            result.onSuccess { paginated ->
                Log.d(TAG, "Loaded ${paginated.applications.size} applications, hasMore=${paginated.hasMore}")
                setState {
                    copy(
                        applications = if (refresh) paginated.applications
                                      else applications + paginated.applications,
                        hasMoreApplications = paginated.hasMore,
                        lastApplicationDocumentId = paginated.lastDocumentId,
                        isLoadingApplications = false,
                        isLoadingMoreApplications = false
                    )
                }
            }.onFailure { error ->
                Log.e(TAG, "Failed to load applications", error)
                setState {
                    copy(
                        isLoadingApplications = false,
                        isLoadingMoreApplications = false
                    )
                }
                setEffect { MyJobsEffect.ShowError(MyJobsError.LoadApplicationsFailed) }
            }
        }
    }

    private fun loadListings(refresh: Boolean) {
        val currentState = state.value

        if (refresh) {
            Log.d(TAG, "Refreshing listings")
            setState {
                copy(
                    isLoadingListings = true,
                    listings = emptyList(),
                    lastListingDocumentId = null
                )
            }
        } else {
            Log.d(TAG, "Loading more listings")
            setState { copy(isLoadingMoreListings = true) }
        }

        val statusFilter = when (currentState.selectedListingFilter) {
            ListingStatusFilter.ALL -> null
            ListingStatusFilter.OPEN -> "open"
            ListingStatusFilter.IN_PROGRESS -> "in_progress"
            ListingStatusFilter.COMPLETED -> "completed"
        }

        launch(
            onError = { error ->
                Log.e(TAG, "Failed to load listings", error)
                setState {
                    copy(
                        isLoadingListings = false,
                        isLoadingMoreListings = false
                    )
                }
                setEffect { MyJobsEffect.ShowError(MyJobsError.LoadListingsFailed) }
            }
        ) {
            val params = GetMyListingsPaginatedUseCase.Params(
                statusFilter = statusFilter,
                searchQuery = currentState.searchQuery.takeIf { it.isNotBlank() },
                lastDocumentId = if (refresh) null else currentState.lastListingDocumentId
            )
            val result = getMyListingsPaginatedUseCase(params)
            result.onSuccess { paginated ->
                Log.d(TAG, "Loaded ${paginated.listings.size} listings, hasMore=${paginated.hasMore}")
                setState {
                    copy(
                        listings = if (refresh) paginated.listings
                                  else listings + paginated.listings,
                        hasMoreListings = paginated.hasMore,
                        lastListingDocumentId = paginated.lastDocumentId,
                        isLoadingListings = false,
                        isLoadingMoreListings = false
                    )
                }
            }.onFailure { error ->
                Log.e(TAG, "Failed to load listings", error)
                setState {
                    copy(
                        isLoadingListings = false,
                        isLoadingMoreListings = false
                    )
                }
                setEffect { MyJobsEffect.ShowError(MyJobsError.LoadListingsFailed) }
            }
        }
    }

    private fun handleApplicationFilterSelected(filter: ApplicationStatusFilter) {
        if (state.value.selectedApplicationFilter == filter) return
        setState { copy(selectedApplicationFilter = filter) }
        loadApplications(refresh = true)
    }

    private fun handleListingFilterSelected(filter: ListingStatusFilter) {
        if (state.value.selectedListingFilter == filter) return
        setState { copy(selectedListingFilter = filter) }
        loadListings(refresh = true)
    }

    private fun handleLoadMoreApplications() {
        val currentState = state.value
        if (currentState.isLoadingMoreApplications || !currentState.hasMoreApplications) return
        loadApplications(refresh = false)
    }

    private fun handleLoadMoreListings() {
        val currentState = state.value
        if (currentState.isLoadingMoreListings || !currentState.hasMoreListings) return
        loadListings(refresh = false)
    }

    private fun handleEditJobClicked(jobId: String) {
        setEffect { MyJobsEffect.NavigateToEditJob(jobId) }
    }

    private fun handleDeleteJobClicked(jobId: String) {
        setEffect { MyJobsEffect.ShowDeleteConfirmation(jobId) }
    }

    private fun handleConfirmDeleteJob(jobId: String) {
        launch(
            onError = { error ->
                Log.e(TAG, "Failed to delete job", error)
                setEffect { MyJobsEffect.ShowError(MyJobsError.DeleteJobFailed) }
            }
        ) {
            // Delete from database
            repository.deleteJob(jobId)

            // Remove from local state
            val currentListings = state.value.listings.toMutableList()
            val jobToRemove = currentListings.find { it.id == jobId }
            if (jobToRemove != null) {
                currentListings.remove(jobToRemove)
                setState { copy(listings = currentListings) }
            }

            // Reload counts since we deleted a job
            loadCounts()

            setEffect { MyJobsEffect.ShowSuccess(com.poslic.R.string.job_deleted) }
        }
    }

    companion object {
        private const val TAG = "MyJobsViewModel"
        private const val SEARCH_DEBOUNCE_MS = 400L
    }
}
