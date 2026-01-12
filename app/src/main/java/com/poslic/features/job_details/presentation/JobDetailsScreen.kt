package com.poslic.features.job_details.presentation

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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.poslic.R
import com.poslic.core.ui.theme.Primary
import com.poslic.core.ui.theme.Spacing
import com.poslic.core.utils.ObserveAsEvents
import com.poslic.features.create_job.domain.model.Job
import com.poslic.features.create_job.domain.model.JobStatus
import com.poslic.features.create_job.domain.model.JobTiming
import com.poslic.features.job_details.domain.model.Applicant
import com.poslic.features.job_details.domain.model.AssignedWorker
import java.text.SimpleDateFormat
import java.util.Locale
import com.poslic.features.job_details.presentation.components.ApplicantCard
import com.poslic.features.job_details.presentation.components.AssignedWorkerSection
import com.poslic.features.job_details.presentation.components.EmployerSection
import com.poslic.features.job_details.presentation.components.JobProgressTimeline
import com.poslic.features.job_details.presentation.components.JobStatusBadge
import com.poslic.features.job_details.presentation.contract.JobDetailsEffect
import com.poslic.features.job_details.presentation.contract.JobDetailsIntent
import com.poslic.features.job_details.presentation.contract.JobDetailsState
import org.koin.androidx.compose.koinViewModel

/**
 * Job Details screen showing full information about a job.
 */
@Composable
fun JobDetailsScreen(
    onNavigateBack: () -> Unit,
    onNavigateToEmployerProfile: (String) -> Unit,
    viewModel: JobDetailsViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current

    ObserveAsEvents(viewModel.effect) { effect ->
        when (effect) {
            is JobDetailsEffect.NavigateBack -> onNavigateBack()
            is JobDetailsEffect.NavigateToEmployerProfile -> onNavigateToEmployerProfile(effect.userId)
            is JobDetailsEffect.NavigateToApplicantProfile -> onNavigateToEmployerProfile(effect.userId)
            is JobDetailsEffect.ShowError -> {
                Toast.makeText(
                    context,
                    context.getString(effect.error.messageResId),
                    Toast.LENGTH_LONG
                ).show()
            }
            is JobDetailsEffect.ShowAppliedMessage -> {
                Toast.makeText(
                    context,
                    context.getString(effect.messageResId),
                    Toast.LENGTH_SHORT
                ).show()
            }
            is JobDetailsEffect.ShowJobCompletedMessage -> {
                Toast.makeText(
                    context,
                    context.getString(effect.messageResId),
                    Toast.LENGTH_SHORT
                ).show()
            }
            is JobDetailsEffect.ShowAcceptedMessage -> {
                Toast.makeText(
                    context,
                    context.getString(effect.messageResId),
                    Toast.LENGTH_SHORT
                ).show()
            }
            else -> { /* Ignore other effects */ }
        }
    }

    JobDetailsScreenContent(
        state = state,
        onIntent = viewModel::onIntent
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun JobDetailsScreenContent(
    state: JobDetailsState,
    onIntent: (JobDetailsIntent) -> Unit
) {
    // Finish Job Dialog
    if (state.showFinishJobDialog) {
        AlertDialog(
            onDismissRequest = { onIntent(JobDetailsIntent.OnHideFinishJobDialog) },
            title = {
                Text(
                    text = stringResource(R.string.finish_job_title),
                    fontWeight = FontWeight.SemiBold
                )
            },
            text = {
                Text(text = stringResource(R.string.finish_job_message))
            },
            confirmButton = {
                Button(
                    onClick = { onIntent(JobDetailsIntent.OnConfirmFinishJob) },
                    colors = ButtonDefaults.buttonColors(containerColor = Primary)
                ) {
                    Text(text = stringResource(R.string.confirm))
                }
            },
            dismissButton = {
                TextButton(onClick = { onIntent(JobDetailsIntent.OnHideFinishJobDialog) }) {
                    Text(text = stringResource(R.string.cancel))
                }
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.job_details),
                        fontWeight = FontWeight.SemiBold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { onIntent(JobDetailsIntent.OnBackClicked) }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.back)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        },
        bottomBar = {
            val job = state.job
            if (job != null) {
                // Bottom bar for action buttons
                when {
                    // Apply button for non-own jobs that are still OPEN
                    !state.isOwnJob && job.status == JobStatus.OPEN -> {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(MaterialTheme.colorScheme.surface)
                                .navigationBarsPadding()
                                .padding(Spacing.Default)
                        ) {
                            Button(
                                onClick = { onIntent(JobDetailsIntent.OnApplyClicked) },
                                modifier = Modifier.fillMaxWidth(),
                                enabled = !state.hasApplied && !state.isApplying,
                                shape = RoundedCornerShape(Spacing.SM),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Primary,
                                    disabledContainerColor = Primary.copy(alpha = 0.5f)
                                )
                            ) {
                                if (state.isApplying) {
                                    CircularProgressIndicator(
                                        modifier = Modifier.size(24.dp),
                                        color = MaterialTheme.colorScheme.onPrimary,
                                        strokeWidth = 2.dp
                                    )
                                } else {
                                    Text(
                                        text = if (state.hasApplied) {
                                            stringResource(R.string.already_applied)
                                        } else {
                                            stringResource(R.string.apply_for_job)
                                        },
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.SemiBold,
                                        modifier = Modifier.padding(vertical = Spacing.SM)
                                    )
                                }
                            }
                        }
                    }
                    // Finish Job button for own jobs with IN_PROGRESS status
                    state.isOwnJob && job.status == JobStatus.IN_PROGRESS && state.assignedWorker != null -> {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(MaterialTheme.colorScheme.surface)
                                .navigationBarsPadding()
                                .padding(Spacing.Default)
                        ) {
                            Button(
                                onClick = { onIntent(JobDetailsIntent.OnShowFinishJobDialog) },
                                modifier = Modifier.fillMaxWidth(),
                                enabled = !state.isFinishingJob,
                                shape = RoundedCornerShape(Spacing.SM),
                                colors = ButtonDefaults.buttonColors(containerColor = Primary)
                            ) {
                                if (state.isFinishingJob) {
                                    CircularProgressIndicator(
                                        modifier = Modifier.size(24.dp),
                                        color = MaterialTheme.colorScheme.onPrimary,
                                        strokeWidth = 2.dp
                                    )
                                } else {
                                    Text(
                                        text = stringResource(R.string.finish_job_title),
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.SemiBold,
                                        modifier = Modifier.padding(vertical = Spacing.SM)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    ) { innerPadding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.background)
        ) {
            when {
                state.isLoading -> {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center),
                        color = Primary
                    )
                }
                state.job != null -> {
                    JobDetailsContent(
                        job = state.job,
                        isOwnJob = state.isOwnJob,
                        applicants = state.applicants,
                        isLoadingApplicants = state.isLoadingApplicants,
                        assignedWorker = state.assignedWorker,
                        isLoadingAssignedWorker = state.isLoadingAssignedWorker,
                        acceptingApplicantId = state.acceptingApplicantId,
                        onEmployerClicked = { onIntent(JobDetailsIntent.OnEmployerClicked) },
                        onApplicantClicked = { applicant -> onIntent(JobDetailsIntent.OnApplicantClicked(applicant)) },
                        onAcceptApplicantClicked = { applicant -> onIntent(JobDetailsIntent.OnAcceptApplicantClicked(applicant)) },
                        onAssignedWorkerClicked = { onIntent(JobDetailsIntent.OnAssignedWorkerClicked) }
                    )
                }
                else -> {
                    // Error state - show retry
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(Spacing.Default),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = stringResource(R.string.error_loading_job),
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.error
                        )
                        Spacer(modifier = Modifier.height(Spacing.Default))
                        Button(
                            onClick = { onIntent(JobDetailsIntent.OnRetry) },
                            colors = ButtonDefaults.buttonColors(containerColor = Primary)
                        ) {
                            Text(text = stringResource(R.string.retry))
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun JobDetailsContent(
    job: Job,
    isOwnJob: Boolean,
    applicants: List<Applicant>,
    isLoadingApplicants: Boolean,
    assignedWorker: AssignedWorker?,
    isLoadingAssignedWorker: Boolean,
    acceptingApplicantId: String?,
    onEmployerClicked: () -> Unit,
    onApplicantClicked: (Applicant) -> Unit,
    onAcceptApplicantClicked: (Applicant) -> Unit,
    onAssignedWorkerClicked: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(Spacing.Default)
    ) {
            // Status and Price Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                JobStatusBadge(status = job.status)

                // Show agreed price if available, with original price struck through
                val hasAgreedPrice = job.agreedPrice != null && job.agreedPrice != job.price
                Column(
                    horizontalAlignment = Alignment.End
                ) {
                    if (hasAgreedPrice) {
                        Text(
                            text = stringResource(R.string.km_currency, job.price),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textDecoration = androidx.compose.ui.text.style.TextDecoration.LineThrough
                        )
                    }
                    Text(
                        text = stringResource(R.string.km_currency, job.agreedPrice ?: job.price),
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = Primary
                    )
                }
            }

            Spacer(modifier = Modifier.height(Spacing.Default))

            // Job Progress Timeline (only for job owner)
            if (isOwnJob) {
                JobProgressTimeline(status = job.status)
                Spacer(modifier = Modifier.height(Spacing.Default))
            }

            // Title
            Text(
                text = job.title,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(modifier = Modifier.height(Spacing.SM))

            // Category
            Text(
                text = stringResource(job.category.titleResId) +
                    (job.subcategory?.let { " - ${stringResource(it.titleResId)}" } ?: ""),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(Spacing.Default))

            // Location
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.LocationOn,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = job.location.toDisplayString(),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(start = Spacing.XS)
                )
            }

            // Timing/Date info
            val timingDisplayText = getTimingDisplayForDetails(job)
            if (timingDisplayText != null) {
                Spacer(modifier = Modifier.height(Spacing.SM))
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.CalendarToday,
                        contentDescription = null,
                        modifier = Modifier.size(20.dp),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = timingDisplayText,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(start = Spacing.XS)
                    )
                }
            }

            Spacer(modifier = Modifier.height(Spacing.XL))

            HorizontalDivider()

            Spacer(modifier = Modifier.height(Spacing.XL))

            // Description
            Text(
                text = stringResource(R.string.job_description),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(modifier = Modifier.height(Spacing.SM))

            Text(
                text = job.description,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface
            )

            // Requirements (if provided)
            job.requirements?.let { requirements ->
                Spacer(modifier = Modifier.height(Spacing.XL))

                Text(
                    text = stringResource(R.string.requirements_label),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(modifier = Modifier.height(Spacing.SM))

                Text(
                    text = requirements,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            Spacer(modifier = Modifier.height(Spacing.XL))

            HorizontalDivider()

            Spacer(modifier = Modifier.height(Spacing.XL))

            // Employer Section (only show if not own job)
            if (!isOwnJob) {
                EmployerSection(
                    clientName = job.clientName,
                    clientRating = job.clientRating,
                    onClick = onEmployerClicked
                )

                Spacer(modifier = Modifier.height(Spacing.XL))
            }

            // Applicants or Assigned Worker Section (only show for own job)
            if (isOwnJob) {
                if (job.status == JobStatus.OPEN) {
                    // Show applicants for OPEN jobs
                    Text(
                        text = stringResource(R.string.applicants_count, applicants.size),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onBackground
                    )

                    Spacer(modifier = Modifier.height(Spacing.MD))

                    if (isLoadingApplicants) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(Spacing.XL),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(24.dp),
                                color = Primary
                            )
                        }
                    } else if (applicants.isEmpty()) {
                        Text(
                            text = stringResource(R.string.no_applications),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    } else {
                        Column(
                            verticalArrangement = Arrangement.spacedBy(Spacing.SM)
                        ) {
                            applicants.forEach { applicant ->
                                ApplicantCard(
                                    applicant = applicant,
                                    onClick = { onApplicantClicked(applicant) },
                                    onAcceptClick = { onAcceptApplicantClicked(applicant) },
                                    isAccepting = acceptingApplicantId == applicant.userId
                                )
                            }
                        }
                    }
                } else {
                    // Show assigned worker for IN_PROGRESS or COMPLETED jobs
                    AssignedWorkerSection(
                        worker = assignedWorker,
                        isLoading = isLoadingAssignedWorker,
                        onClick = onAssignedWorkerClicked
                    )
                }

                Spacer(modifier = Modifier.height(Spacing.XL))
            }
    }
}

/**
 * Returns a user-friendly display text for the job timing in details screen.
 * Returns null if no specific date info is available.
 */
@Composable
private fun getTimingDisplayForDetails(job: Job): String? {
    val dateFormatter = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault())

    return when (job.timing) {
        JobTiming.ONE_DAY -> {
            job.selectedDate?.let { date ->
                stringResource(R.string.job_date_label) + ": " + dateFormatter.format(date)
            }
        }
        JobTiming.PERIOD -> {
            val start = job.startDate?.let { dateFormatter.format(it) }
            val end = job.endDate?.let { dateFormatter.format(it) }
            if (start != null && end != null) {
                stringResource(R.string.job_period_label) + ": $start - $end"
            } else {
                null
            }
        }
        JobTiming.FLEXIBLE -> null // No specific date for flexible
    }
}
