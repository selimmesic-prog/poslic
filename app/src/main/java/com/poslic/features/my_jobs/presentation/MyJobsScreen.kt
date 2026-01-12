package com.poslic.features.my_jobs.presentation

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.poslic.R
import com.poslic.core.ui.theme.Primary
import com.poslic.core.ui.theme.Spacing
import com.poslic.core.utils.ObserveAsEvents
import com.poslic.features.create_job.domain.model.Job
import com.poslic.features.my_jobs.domain.model.Application
import com.poslic.features.my_jobs.presentation.components.ApplicationCard
import com.poslic.features.my_jobs.presentation.components.JobListingCard
import com.poslic.features.my_jobs.presentation.contract.ApplicationStatusFilter
import com.poslic.features.my_jobs.presentation.contract.ListingStatusFilter
import com.poslic.features.my_jobs.presentation.contract.MyJobsEffect
import com.poslic.features.my_jobs.presentation.contract.MyJobsIntent
import com.poslic.features.my_jobs.presentation.contract.MyJobsState
import com.poslic.features.my_jobs.presentation.contract.MyJobsTab
import org.koin.androidx.compose.koinViewModel

/**
 * My Jobs screen with tabs for Applications and Listings.
 */
@Composable
fun MyJobsScreen(
    onNavigateToJobDetails: (String) -> Unit,
    onNavigateToCreateJob: () -> Unit,
    onNavigateToEditJob: (String) -> Unit = {},
    viewModel: MyJobsViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current
    var deleteJobId by remember { mutableStateOf<String?>(null) }

    // Refresh data every time screen is displayed
    LaunchedEffect(Unit) {
        viewModel.onIntent(MyJobsIntent.OnRefresh)
    }

    ObserveAsEvents(viewModel.effect) { effect ->
        when (effect) {
            is MyJobsEffect.NavigateToJobDetails -> onNavigateToJobDetails(effect.jobId)
            is MyJobsEffect.NavigateToCreateJob -> onNavigateToCreateJob()
            is MyJobsEffect.NavigateToEditJob -> onNavigateToEditJob(effect.jobId)
            is MyJobsEffect.ShowDeleteConfirmation -> deleteJobId = effect.jobId
            is MyJobsEffect.ShowError -> {
                Toast.makeText(
                    context,
                    context.getString(effect.error.messageResId),
                    Toast.LENGTH_LONG
                ).show()
            }
            is MyJobsEffect.ShowSuccess -> {
                Toast.makeText(
                    context,
                    context.getString(effect.messageResId),
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    // Delete confirmation dialog
    deleteJobId?.let { jobId ->
        AlertDialog(
            onDismissRequest = { deleteJobId = null },
            title = { Text(stringResource(R.string.delete_job_title)) },
            text = { Text(stringResource(R.string.delete_job_message)) },
            confirmButton = {
                TextButton(
                    onClick = {
                        viewModel.onIntent(MyJobsIntent.OnConfirmDeleteJob(jobId))
                        deleteJobId = null
                    }
                ) {
                    Text(
                        text = stringResource(R.string.delete_job),
                        color = MaterialTheme.colorScheme.error
                    )
                }
            },
            dismissButton = {
                TextButton(onClick = { deleteJobId = null }) {
                    Text(stringResource(R.string.cancel))
                }
            }
        )
    }

    MyJobsScreenContent(
        state = state,
        onIntent = viewModel::onIntent
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun MyJobsScreenContent(
    state: MyJobsState,
    onIntent: (MyJobsIntent) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.my_jobs),
                        fontWeight = FontWeight.SemiBold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.background)
        ) {
            // Tab Row
            TabRow(
                selectedTabIndex = state.selectedTab.ordinal,
                containerColor = MaterialTheme.colorScheme.background,
                contentColor = Primary,
                indicator = { tabPositions ->
                    TabRowDefaults.SecondaryIndicator(
                        modifier = Modifier.tabIndicatorOffset(tabPositions[state.selectedTab.ordinal]),
                        color = Primary
                    )
                }
            ) {
                Tab(
                    selected = state.selectedTab == MyJobsTab.APPLICATIONS,
                    onClick = { onIntent(MyJobsIntent.OnTabSelected(MyJobsTab.APPLICATIONS)) },
                    text = {
                        Text(
                            text = stringResource(R.string.my_applications),
                            fontWeight = if (state.selectedTab == MyJobsTab.APPLICATIONS) {
                                FontWeight.SemiBold
                            } else {
                                FontWeight.Normal
                            }
                        )
                    },
                    selectedContentColor = Primary,
                    unselectedContentColor = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Tab(
                    selected = state.selectedTab == MyJobsTab.LISTINGS,
                    onClick = { onIntent(MyJobsIntent.OnTabSelected(MyJobsTab.LISTINGS)) },
                    text = {
                        Text(
                            text = stringResource(R.string.my_listings),
                            fontWeight = if (state.selectedTab == MyJobsTab.LISTINGS) {
                                FontWeight.SemiBold
                            } else {
                                FontWeight.Normal
                            }
                        )
                    },
                    selectedContentColor = Primary,
                    unselectedContentColor = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // Search TextField
            OutlinedTextField(
                value = state.searchQuery,
                onValueChange = { onIntent(MyJobsIntent.OnSearchQueryChanged(it)) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = Spacing.Default, vertical = Spacing.SM),
                placeholder = {
                    Text(stringResource(R.string.search_jobs))
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                },
                trailingIcon = {
                    if (state.searchQuery.isNotEmpty()) {
                        IconButton(
                            onClick = { onIntent(MyJobsIntent.OnSearchQueryChanged("")) }
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = stringResource(R.string.clear),
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f),
                    focusedBorderColor = Primary
                )
            )

            // Content
            when (state.selectedTab) {
                MyJobsTab.APPLICATIONS -> ApplicationsContent(
                    applications = state.filteredApplications,
                    isLoading = state.isLoadingApplications,
                    hasMore = state.hasMoreApplications,
                    isLoadingMore = state.isLoadingMoreApplications,
                    selectedFilter = state.selectedApplicationFilter,
                    applicationCounts = state.applicationCounts,
                    onFilterSelected = { filter ->
                        onIntent(MyJobsIntent.OnApplicationFilterSelected(filter))
                    },
                    onApplicationClicked = { application ->
                        onIntent(MyJobsIntent.OnApplicationClicked(application.id, application.jobId))
                    },
                    onLoadMore = { onIntent(MyJobsIntent.OnLoadMoreApplications) }
                )
                MyJobsTab.LISTINGS -> ListingsContent(
                    listings = state.filteredListings,
                    isLoading = state.isLoadingListings,
                    hasMore = state.hasMoreListings,
                    isLoadingMore = state.isLoadingMoreListings,
                    selectedFilter = state.selectedListingFilter,
                    listingCounts = state.listingCounts,
                    onFilterSelected = { filter ->
                        onIntent(MyJobsIntent.OnListingFilterSelected(filter))
                    },
                    onListingClicked = { job ->
                        onIntent(MyJobsIntent.OnListingClicked(job.id))
                    },
                    onEditClicked = { job ->
                        onIntent(MyJobsIntent.OnEditJobClicked(job.id))
                    },
                    onDeleteClicked = { job ->
                        onIntent(MyJobsIntent.OnDeleteJobClicked(job.id))
                    },
                    onLoadMore = { onIntent(MyJobsIntent.OnLoadMoreListings) }
                )
            }
        }
    }
}

@Composable
private fun ApplicationsContent(
    applications: List<Application>,
    isLoading: Boolean,
    hasMore: Boolean,
    isLoadingMore: Boolean,
    selectedFilter: ApplicationStatusFilter,
    applicationCounts: Map<ApplicationStatusFilter, Int>,
    onFilterSelected: (ApplicationStatusFilter) -> Unit,
    onApplicationClicked: (Application) -> Unit,
    onLoadMore: () -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {
        // Filter chips - horizontal scrollable row with improved styling
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = Spacing.Default, vertical = Spacing.MD),
            horizontalArrangement = Arrangement.spacedBy(Spacing.MD)
        ) {
            ApplicationStatusFilter.entries.forEach { filter ->
                val isSelected = selectedFilter == filter
                val count = applicationCounts[filter]
                val label = if (count != null) {
                    "${stringResource(filter.titleResId)} ($count)"
                } else {
                    stringResource(filter.titleResId)
                }
                FilterChip(
                    selected = isSelected,
                    onClick = { onFilterSelected(filter) },
                    label = {
                        Text(
                            text = label,
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal
                        )
                    },
                    shape = RoundedCornerShape(20.dp),
                    border = null, // Remove border
                    colors = FilterChipDefaults.filterChipColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                        labelColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        selectedContainerColor = Primary,
                        selectedLabelColor = Color.White
                    )
                )
            }
        }

        when {
            isLoading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = Primary)
                }
            }
            applications.isEmpty() -> {
                val (title, subtitle) = when (selectedFilter) {
                    ApplicationStatusFilter.ACCEPTED -> Pair(
                        stringResource(R.string.no_accepted_applications),
                        stringResource(R.string.no_accepted_applications_hint)
                    )
                    ApplicationStatusFilter.COMPLETED -> Pair(
                        stringResource(R.string.no_completed_applications),
                        stringResource(R.string.no_completed_applications_hint)
                    )
                }
                EmptyState(title = title, subtitle = subtitle)
            }
            else -> {
                LazyColumn(
                    contentPadding = PaddingValues(Spacing.Default),
                    verticalArrangement = Arrangement.spacedBy(Spacing.SM)
                ) {
                    items(applications, key = { it.id }) { application ->
                        ApplicationCard(
                            application = application,
                            onClick = { onApplicationClicked(application) }
                        )
                    }
                    // Load More button
                    if (hasMore) {
                        item {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = Spacing.MD),
                                contentAlignment = Alignment.Center
                            ) {
                                if (isLoadingMore) {
                                    CircularProgressIndicator(
                                        color = Primary,
                                        modifier = Modifier.padding(Spacing.MD)
                                    )
                                } else {
                                    Button(
                                        onClick = onLoadMore,
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = Primary
                                        ),
                                        shape = RoundedCornerShape(12.dp)
                                    ) {
                                        Text(stringResource(R.string.load_more))
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ListingsContent(
    listings: List<Job>,
    isLoading: Boolean,
    hasMore: Boolean,
    isLoadingMore: Boolean,
    selectedFilter: ListingStatusFilter,
    listingCounts: Map<ListingStatusFilter, Int>,
    onFilterSelected: (ListingStatusFilter) -> Unit,
    onListingClicked: (Job) -> Unit,
    onEditClicked: (Job) -> Unit,
    onDeleteClicked: (Job) -> Unit,
    onLoadMore: () -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {
        // Filter chips - horizontal scrollable row with improved styling
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = Spacing.Default, vertical = Spacing.MD),
            horizontalArrangement = Arrangement.spacedBy(Spacing.MD)
        ) {
            ListingStatusFilter.entries.forEach { filter ->
                val isSelected = selectedFilter == filter
                val count = listingCounts[filter]
                val label = if (count != null) {
                    "${stringResource(filter.titleResId)} ($count)"
                } else {
                    stringResource(filter.titleResId)
                }
                FilterChip(
                    selected = isSelected,
                    onClick = { onFilterSelected(filter) },
                    label = {
                        Text(
                            text = label,
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal
                        )
                    },
                    shape = RoundedCornerShape(20.dp),
                    border = null, // Remove border
                    colors = FilterChipDefaults.filterChipColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                        labelColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        selectedContainerColor = Primary,
                        selectedLabelColor = Color.White
                    )
                )
            }
        }

        when {
            isLoading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = Primary)
                }
            }
            listings.isEmpty() -> {
                val (title, subtitle) = when (selectedFilter) {
                    ListingStatusFilter.ALL -> Pair(
                        stringResource(R.string.no_listings),
                        stringResource(R.string.no_listings_hint)
                    )
                    ListingStatusFilter.OPEN -> Pair(
                        stringResource(R.string.no_open_listings),
                        stringResource(R.string.no_open_listings_hint)
                    )
                    ListingStatusFilter.IN_PROGRESS -> Pair(
                        stringResource(R.string.no_in_progress_listings),
                        stringResource(R.string.no_in_progress_listings_hint)
                    )
                    ListingStatusFilter.COMPLETED -> Pair(
                        stringResource(R.string.no_completed_listings),
                        stringResource(R.string.no_completed_listings_hint)
                    )
                }
                EmptyState(title = title, subtitle = subtitle)
            }
            else -> {
                LazyColumn(
                    contentPadding = PaddingValues(Spacing.Default),
                    verticalArrangement = Arrangement.spacedBy(Spacing.SM)
                ) {
                    items(listings, key = { it.id }) { job ->
                        JobListingCard(
                            job = job,
                            onClick = { onListingClicked(job) },
                            onEditClick = { onEditClicked(job) },
                            onDeleteClick = { onDeleteClicked(job) }
                        )
                    }
                    // Load More button
                    if (hasMore) {
                        item {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = Spacing.MD),
                                contentAlignment = Alignment.Center
                            ) {
                                if (isLoadingMore) {
                                    CircularProgressIndicator(
                                        color = Primary,
                                        modifier = Modifier.padding(Spacing.MD)
                                    )
                                } else {
                                    Button(
                                        onClick = onLoadMore,
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = Primary
                                        ),
                                        shape = RoundedCornerShape(12.dp)
                                    ) {
                                        Text(stringResource(R.string.load_more))
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun EmptyState(
    title: String,
    subtitle: String
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(Spacing.XL),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(Spacing.SM))
        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
    }
}
