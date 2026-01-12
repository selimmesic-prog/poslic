package com.poslic.features.job_details.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import com.poslic.R
import com.poslic.core.ui.theme.Primary
import com.poslic.core.ui.theme.Spacing
import com.poslic.features.create_job.domain.model.JobStatus

/**
 * Badge component showing the job status with appropriate color.
 */
@Composable
fun JobStatusBadge(
    status: JobStatus,
    modifier: Modifier = Modifier
) {
    val (backgroundColor, textColor, textResId) = when (status) {
        JobStatus.OPEN -> Triple(
            Primary.copy(alpha = 0.1f),
            Primary,
            R.string.status_open
        )
        JobStatus.ASSIGNED -> Triple(
            Color(0xFF2196F3).copy(alpha = 0.1f),
            Color(0xFF2196F3),
            R.string.assigned
        )
        JobStatus.IN_PROGRESS -> Triple(
            Color(0xFFFFA000).copy(alpha = 0.1f),
            Color(0xFFFFA000),
            R.string.status_in_progress
        )
        JobStatus.COMPLETED -> Triple(
            Color(0xFF4CAF50).copy(alpha = 0.1f),
            Color(0xFF4CAF50),
            R.string.status_completed
        )
        JobStatus.PAID -> Triple(
            Color(0xFF9C27B0).copy(alpha = 0.1f),
            Color(0xFF9C27B0),
            R.string.finished
        )
    }

    Text(
        text = stringResource(textResId),
        style = MaterialTheme.typography.labelMedium,
        fontWeight = FontWeight.SemiBold,
        color = textColor,
        modifier = modifier
            .clip(RoundedCornerShape(Spacing.SM))
            .background(backgroundColor)
            .padding(horizontal = Spacing.SM, vertical = Spacing.XS)
    )
}
