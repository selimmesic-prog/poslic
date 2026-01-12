package com.poslic.features.home.presentation

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.github.theapache64.twyper.SwipedOutDirection
import com.github.theapache64.twyper.Twyper
import com.github.theapache64.twyper.rememberTwyperController
import com.poslic.R
import com.poslic.core.ui.theme.CornerRadius
import com.poslic.core.ui.theme.Primary
import com.poslic.core.ui.theme.Spacing
import com.poslic.core.utils.ObserveAsEvents
import com.poslic.features.create_job.domain.model.Job
import com.poslic.features.home.domain.model.SwipeDirection
import com.poslic.features.home.presentation.components.JobCard
import com.poslic.features.home.presentation.contract.HomeEffect
import com.poslic.features.home.presentation.contract.HomeIntent
import com.poslic.features.home.presentation.contract.HomeState
import org.koin.androidx.compose.koinViewModel

/**
 * Home screen with swipeable job cards.
 */
@Composable
fun HomeScreen(
    viewModel: HomeViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current

    ObserveAsEvents(viewModel.effect) { effect ->
        when (effect) {
            is HomeEffect.ShowError -> {
                Toast.makeText(
                    context,
                    context.getString(effect.error.messageResId),
                    Toast.LENGTH_LONG
                ).show()
            }
            is HomeEffect.ShowAppliedMessage -> {
                Toast.makeText(
                    context,
                    context.getString(effect.messageResId),
                    Toast.LENGTH_SHORT
                ).show()
            }
            else -> { /* Ignore other effects */ }
        }
    }

    HomeScreenContent(
        state = state,
        onIntent = viewModel::onIntent
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun HomeScreenContent(
    state: HomeState,
    onIntent: (HomeIntent) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = if (state.userName != null) {
                                stringResource(R.string.home_greeting, state.userName)
                            } else {
                                stringResource(R.string.nav_home)
                            },
                            fontWeight = FontWeight.SemiBold,
                            style = MaterialTheme.typography.titleLarge
                        )
                        Text(
                            text = stringResource(R.string.home_subtitle),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { innerPadding ->
        PullToRefreshBox(
            isRefreshing = state.isRefreshing,
            onRefresh = { onIntent(HomeIntent.OnRefresh) },
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.background)
        ) {
            when {
                state.isLoading && !state.isRefreshing -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        LoadingContent()
                    }
                }
                state.isEmpty || state.jobs.isEmpty() -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        EmptyContent(onResetSkipped = { onIntent(HomeIntent.OnResetSkippedJobs) })
                    }
                }
                else -> {
                    SwipeableCardsContent(
                        jobs = state.jobs,
                        onSwipe = { jobId, direction ->
                            onIntent(HomeIntent.OnJobSwiped(jobId, direction))
                        },
                        onEmpty = { onIntent(HomeIntent.OnRefresh) }
                    )
                }
            }
        }
    }
}

@Composable
private fun LoadingContent() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator(color = Primary)
    }
}

@Composable
private fun EmptyContent(onResetSkipped: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(Spacing.XL),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = stringResource(R.string.no_jobs_available),
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(Spacing.Default))

        Text(
            text = stringResource(R.string.swipe_hint),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(Spacing.XL))

        FloatingActionButton(
            onClick = onResetSkipped,
            containerColor = Primary
        ) {
            Icon(
                imageVector = Icons.Default.Refresh,
                contentDescription = stringResource(R.string.reset_skipped),
                tint = Color.White
            )
        }
    }
}

@Composable
private fun SwipeableCardsContent(
    jobs: List<Job>,
    onSwipe: (String, SwipeDirection) -> Unit,
    onEmpty: () -> Unit
) {
    val jobsList = remember(jobs) { mutableStateListOf(*jobs.toTypedArray()) }
    val twyperController = rememberTwyperController()

    // Sync jobsList when jobs change
    LaunchedEffect(jobs) {
        val currentIds = jobs.map { it.id }.toSet()
        jobsList.removeAll { it.id !in currentIds }
    }

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        // Job count badge centered
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = Spacing.Default, vertical = Spacing.SM),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .background(
                        color = Primary.copy(alpha = 0.1f),
                        shape = RoundedCornerShape(Spacing.SM)
                    )
                    .padding(horizontal = Spacing.SM, vertical = Spacing.XS)
            ) {
                Text(
                    text = if (jobsList.size == 1) {
                        stringResource(R.string.one_job_available)
                    } else {
                        stringResource(R.string.jobs_available_count, jobsList.size)
                    },
                    style = MaterialTheme.typography.labelMedium,
                    color = Primary,
                    fontWeight = FontWeight.Medium
                )
            }
        }

        // Swipe direction indicators
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = Spacing.Default, vertical = Spacing.XS),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Left swipe indicator (Skip)
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.size(Spacing.XS))
                Text(
                    text = stringResource(R.string.swipe_left_label),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // Right swipe indicator (Accept)
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(R.string.swipe_right_label),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.size(Spacing.XS))
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Card stack
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(horizontal = Spacing.Default),
            contentAlignment = Alignment.Center
        ) {
            Twyper(
                items = jobsList,
                twyperController = twyperController,
                onItemRemoved = { job, direction ->
                    val swipeDirection = when (direction) {
                        SwipedOutDirection.LEFT -> SwipeDirection.LEFT
                        SwipedOutDirection.RIGHT -> SwipeDirection.RIGHT
                    }
                    onSwipe(job.id, swipeDirection)
                    jobsList.remove(job)
                },
                onEmpty = onEmpty
            ) { job ->
                val cardShape = RoundedCornerShape(CornerRadius.XXL)
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(500.dp)
                        .padding(vertical = Spacing.SM)
                        .clip(cardShape)
                ) {
                    JobCard(
                        job = job,
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        }
    }
}
