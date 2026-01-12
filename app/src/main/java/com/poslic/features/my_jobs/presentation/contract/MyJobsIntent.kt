package com.poslic.features.my_jobs.presentation.contract

/**
 * User intents for My Jobs screen.
 */
sealed interface MyJobsIntent {
    data class OnTabSelected(val tab: MyJobsTab) : MyJobsIntent
    data class OnApplicationClicked(val applicationId: String, val jobId: String) : MyJobsIntent
    data class OnListingClicked(val jobId: String) : MyJobsIntent
    data object OnCreateJobClicked : MyJobsIntent
    data object OnRefresh : MyJobsIntent

    // Search intent
    data class OnSearchQueryChanged(val query: String) : MyJobsIntent

    // Filter intents
    data class OnApplicationFilterSelected(val filter: ApplicationStatusFilter) : MyJobsIntent
    data class OnListingFilterSelected(val filter: ListingStatusFilter) : MyJobsIntent

    // Pagination intents
    data object OnLoadMoreApplications : MyJobsIntent
    data object OnLoadMoreListings : MyJobsIntent

    // Job actions
    data class OnEditJobClicked(val jobId: String) : MyJobsIntent
    data class OnDeleteJobClicked(val jobId: String) : MyJobsIntent
    data class OnConfirmDeleteJob(val jobId: String) : MyJobsIntent
}
