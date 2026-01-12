package com.poslic.features.my_jobs.presentation.contract

import com.poslic.R
import com.poslic.features.create_job.domain.model.Job
import com.poslic.features.my_jobs.domain.model.Application

/**
 * UI state for My Jobs screen.
 */
data class MyJobsState(
    val selectedTab: MyJobsTab = MyJobsTab.APPLICATIONS,
    // Applications - paginated from Firestore
    val applications: List<Application> = emptyList(),
    val hasMoreApplications: Boolean = false,
    val lastApplicationDocumentId: String? = null,
    val isLoadingApplications: Boolean = true,
    val isLoadingMoreApplications: Boolean = false,
    // Application counts per filter
    val applicationCounts: Map<ApplicationStatusFilter, Int> = emptyMap(),
    // Listings - paginated from Firestore
    val listings: List<Job> = emptyList(),
    val hasMoreListings: Boolean = false,
    val lastListingDocumentId: String? = null,
    val isLoadingListings: Boolean = true,
    val isLoadingMoreListings: Boolean = false,
    // Listing counts per filter
    val listingCounts: Map<ListingStatusFilter, Int> = emptyMap(),
    // Filters
    val selectedApplicationFilter: ApplicationStatusFilter = ApplicationStatusFilter.ACCEPTED,
    val selectedListingFilter: ListingStatusFilter = ListingStatusFilter.ALL,
    val searchQuery: String = ""
) {
    // Server-side filtering is now used, these just return the loaded data
    val filteredApplications: List<Application>
        get() = applications

    val filteredListings: List<Job>
        get() = listings
}

/**
 * Tabs in My Jobs screen.
 */
enum class MyJobsTab {
    APPLICATIONS,
    LISTINGS
}

/**
 * Status filter for applications.
 * Only shows ACCEPTED and COMPLETED - pending/rejected applications are hidden
 * since with swipe-based applications, showing rejections would be demoralizing.
 */
enum class ApplicationStatusFilter(val titleResId: Int) {
    ACCEPTED(R.string.accepted),
    COMPLETED(R.string.finished)
}

/**
 * Status filter for listings.
 * Note: ASSIGNED status is not used - jobs go directly from OPEN to IN_PROGRESS when offer is accepted.
 */
enum class ListingStatusFilter(val titleResId: Int) {
    ALL(R.string.all),
    OPEN(R.string.open),
    IN_PROGRESS(R.string.in_progress),
    COMPLETED(R.string.finished)
}
