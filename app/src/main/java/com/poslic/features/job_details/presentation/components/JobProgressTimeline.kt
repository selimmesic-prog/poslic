package com.poslic.features.job_details.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.poslic.R
import com.poslic.core.ui.theme.Primary
import com.poslic.core.ui.theme.Spacing
import com.poslic.features.create_job.domain.model.JobStatus

/**
 * Visual timeline component showing job progression through 5 stages.
 */
@Composable
fun JobProgressTimeline(
    status: JobStatus,
    modifier: Modifier = Modifier
) {
    val steps = listOf(
        ProgressStep(1, R.string.progress_job_created),
        ProgressStep(2, R.string.progress_worker_found),
        ProgressStep(3, R.string.progress_job_completed)
    )

    // Determine current step based on JobStatus
    // When job is COMPLETED/PAID, we use step 4 (beyond last step) so step 3 shows as completed
    val currentStep = when (status) {
        JobStatus.OPEN -> 1
        JobStatus.ASSIGNED, JobStatus.IN_PROGRESS -> 2
        JobStatus.COMPLETED, JobStatus.PAID -> 4 // All steps completed
    }

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(Spacing.SM),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(Spacing.Default)
        ) {
            Text(
                text = stringResource(R.string.job_progress),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(Spacing.Default))

            steps.forEachIndexed { index, step ->
                val isCompleted = step.number < currentStep
                val isCurrent = step.number == currentStep
                val isLast = index == steps.lastIndex

                TimelineStepItem(
                    step = step,
                    isCompleted = isCompleted,
                    isCurrent = isCurrent,
                    showConnector = !isLast
                )
            }
        }
    }
}

private data class ProgressStep(
    val number: Int,
    val titleResId: Int
)

@Composable
private fun TimelineStepItem(
    step: ProgressStep,
    isCompleted: Boolean,
    isCurrent: Boolean,
    showConnector: Boolean
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top
    ) {
        // Timeline indicator column
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Circle indicator
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(
                        when {
                            isCompleted -> Color(0xFF4CAF50) // Green for completed
                            isCurrent -> Primary
                            else -> MaterialTheme.colorScheme.outlineVariant
                        }
                    ),
                contentAlignment = Alignment.Center
            ) {
                if (isCompleted) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(18.dp)
                    )
                } else {
                    Text(
                        text = step.number.toString(),
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = if (isCurrent) Color.White else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Connector line
            if (showConnector) {
                Box(
                    modifier = Modifier
                        .width(2.dp)
                        .height(24.dp)
                        .background(
                            if (isCompleted) Color(0xFF4CAF50)
                            else MaterialTheme.colorScheme.outlineVariant
                        )
                )
            }
        }

        Spacer(modifier = Modifier.width(Spacing.SM))

        // Step label
        Text(
            text = stringResource(step.titleResId),
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = if (isCurrent) FontWeight.SemiBold else FontWeight.Normal,
            color = when {
                isCompleted -> Color(0xFF4CAF50)
                isCurrent -> Primary
                else -> MaterialTheme.colorScheme.onSurfaceVariant
            },
            modifier = Modifier.padding(top = Spacing.XS)
        )
    }
}
