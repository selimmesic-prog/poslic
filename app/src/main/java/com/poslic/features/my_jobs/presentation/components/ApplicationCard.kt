package com.poslic.features.my_jobs.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.poslic.R
import com.poslic.core.ui.theme.CornerRadius
import com.poslic.core.ui.theme.Primary
import com.poslic.core.ui.theme.PrimaryDark
import com.poslic.core.ui.theme.Spacing
import com.poslic.features.my_jobs.domain.model.Application
import com.poslic.features.my_jobs.domain.model.ApplicationStatus
import java.text.SimpleDateFormat
import java.util.Locale

/**
 * Redesigned application card with improved visual hierarchy.
 * Layout:
 * - Top Row: Employer name (left, small grey) + Price (right, bold primary)
 * - Middle: Job Title (prominent, maxLines=2)
 * - Bottom Row: Location + Date + Status badge
 */
@Composable
fun ApplicationCard(
    application: Application,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(CornerRadius.MD),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(Spacing.Default)
        ) {
            // Top Row: Employer name (left) + Price (right)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Employer name - small, grey text
                Text(
                    text = application.clientName,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )

                // Price - pill background with enhanced styling
                PriceBadge(price = application.jobPrice)
            }

            Spacer(modifier = Modifier.height(Spacing.SM))

            // Job title - prominent, max 2 lines with ellipsis
            Text(
                text = application.jobTitle,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(Spacing.MD))

            // Bottom Row: Location + Date + Status badge
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Location and Date combined on left
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    // Location
                    Icon(
                        imageVector = Icons.Default.LocationOn,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(2.dp))
                    Text(
                        text = application.jobLocation.ifEmpty { "-" },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f, fill = false)
                    )

                    Spacer(modifier = Modifier.width(Spacing.MD))

                    // Date
                    Icon(
                        imageVector = Icons.Default.CalendarToday,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(12.dp)
                    )
                    Spacer(modifier = Modifier.width(2.dp))
                    Text(
                        text = formatDate(application.appliedAt),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Spacer(modifier = Modifier.width(Spacing.SM))

                // Status badge on right - shows job completion status if completed, otherwise application status
                ApplicationStatusBadge(
                    status = application.status,
                    jobStatus = application.jobStatus
                )
            }
        }
    }
}

/**
 * Enhanced price badge with pill background.
 * - Light translucent green background
 * - Dark green text for contrast
 * - Amount is larger, "KM" is smaller
 */
@Composable
private fun PriceBadge(price: Int) {
    Row(
        modifier = Modifier
            .background(
                color = Primary.copy(alpha = 0.1f),
                shape = RoundedCornerShape(50) // Pill shape
            )
            .padding(horizontal = 8.dp, vertical = 4.dp),
        verticalAlignment = Alignment.Bottom
    ) {
        Text(
            text = price.toString(),
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = PrimaryDark,
            lineHeight = 20.sp
        )
        Spacer(modifier = Modifier.width(2.dp))
        Text(
            text = "KM",
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.SemiBold,
            color = PrimaryDark,
            modifier = Modifier.padding(bottom = 1.dp) // Align baseline
        )
    }
}

@Composable
private fun ApplicationStatusBadge(
    status: ApplicationStatus,
    jobStatus: String? = null
) {
    // Check if job is completed/paid - show "Zavrseno" instead of application status
    val isJobCompleted = jobStatus?.equals("completed", ignoreCase = true) == true ||
        jobStatus?.equals("paid", ignoreCase = true) == true

    val (backgroundColor, textColor, textResId) = if (isJobCompleted) {
        // Job is completed - show "Zavrseno" with blue color
        Triple(
            Color(0xFF2196F3).copy(alpha = 0.1f),
            Color(0xFF2196F3),
            R.string.finished
        )
    } else {
        when (status) {
            ApplicationStatus.PENDING -> Triple(
                Primary.copy(alpha = 0.1f),
                Primary,
                R.string.application_pending
            )
            ApplicationStatus.ACCEPTED -> Triple(
                Color(0xFF4CAF50).copy(alpha = 0.1f),
                Color(0xFF4CAF50),
                R.string.application_accepted
            )
            ApplicationStatus.REJECTED -> Triple(
                MaterialTheme.colorScheme.error.copy(alpha = 0.1f),
                MaterialTheme.colorScheme.error,
                R.string.application_rejected
            )
            ApplicationStatus.WITHDRAWN -> Triple(
                MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.1f),
                MaterialTheme.colorScheme.onSurfaceVariant,
                R.string.application_withdrawn
            )
        }
    }

    Text(
        text = stringResource(textResId),
        style = MaterialTheme.typography.labelSmall,
        fontWeight = FontWeight.SemiBold,
        color = textColor,
        modifier = Modifier
            .background(backgroundColor, RoundedCornerShape(Spacing.XS))
            .padding(horizontal = Spacing.SM, vertical = Spacing.XXS)
    )
}

private fun formatDate(date: java.util.Date): String {
    val formatter = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault())
    return formatter.format(date)
}
