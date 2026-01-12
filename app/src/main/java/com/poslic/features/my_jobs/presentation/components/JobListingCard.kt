package com.poslic.features.my_jobs.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.People
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
import com.poslic.features.create_job.domain.model.Job
import com.poslic.features.create_job.domain.model.JobStatus
import java.text.SimpleDateFormat
import java.util.Locale

/**
 * Redesigned job listing card with improved visual hierarchy.
 * Layout:
 * - Top Row: Category (left, small grey) + Price (right, pill background) + Menu
 * - Middle: Job Title (prominent, maxLines=2)
 * - Bottom Row: Location + Date + Status badge
 * - 3-dot menu with 48dp touch target
 */
@Composable
fun JobListingCard(
    job: Job,
    onClick: () -> Unit,
    onEditClick: () -> Unit,
    onDeleteClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showMenu by remember { mutableStateOf(false) }
    val canEditOrDelete = job.status == JobStatus.OPEN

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
            // Top Row: Category (left) + Price (right) + Menu
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Category - small, grey text
                Text(
                    text = stringResource(job.category.titleResId),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.weight(1f)
                )

                // Price - pill background with enhanced styling
                PriceBadge(price = job.price, agreedPrice = job.agreedPrice)

                // Spacer between price and menu for visual separation
                Spacer(modifier = Modifier.width(Spacing.SM))

                // 3-dot menu with 48dp touch target for accessibility
                Box(
                    modifier = Modifier.size(48.dp),
                    contentAlignment = Alignment.Center
                ) {
                    IconButton(
                        onClick = { showMenu = true },
                        modifier = Modifier.size(48.dp),
                        colors = IconButtonDefaults.iconButtonColors(
                            contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Default.MoreVert,
                            contentDescription = stringResource(R.string.more_options),
                            modifier = Modifier.size(24.dp)
                        )
                    }

                    DropdownMenu(
                        expanded = showMenu,
                        onDismissRequest = { showMenu = false }
                    ) {
                        DropdownMenuItem(
                            text = { Text(stringResource(R.string.edit_job)) },
                            onClick = {
                                showMenu = false
                                if (canEditOrDelete) {
                                    onEditClick()
                                }
                            },
                            enabled = canEditOrDelete
                        )
                        DropdownMenuItem(
                            text = {
                                Text(
                                    text = stringResource(R.string.delete_job),
                                    color = if (canEditOrDelete) {
                                        MaterialTheme.colorScheme.error
                                    } else {
                                        MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f)
                                    }
                                )
                            },
                            onClick = {
                                showMenu = false
                                if (canEditOrDelete) {
                                    onDeleteClick()
                                }
                            },
                            enabled = canEditOrDelete
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(Spacing.SM))

            // Job title - prominent, max 2 lines with ellipsis
            Text(
                text = job.title,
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
                        text = job.location.toDisplayString().ifEmpty { "-" },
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
                        text = formatDate(job.createdAt),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Spacer(modifier = Modifier.width(Spacing.SM))

                // Applicant count badge for OPEN jobs
                if (job.status == JobStatus.OPEN && job.applicantCount > 0) {
                    ApplicantCountBadge(count = job.applicantCount)
                    Spacer(modifier = Modifier.width(Spacing.SM))
                }

                // Status badge on right
                JobStatusBadge(status = job.status)
            }
        }
    }
}

/**
 * Enhanced price badge with pill background.
 * - Light translucent green background
 * - Dark green text for contrast
 * - Amount is larger, "KM" is smaller
 * - Shows agreed price when available (original price struck through)
 */
@Composable
private fun PriceBadge(price: Int, agreedPrice: Int? = null) {
    val displayPrice = agreedPrice ?: price
    val hasAgreedPrice = agreedPrice != null && agreedPrice != price

    Row(
        modifier = Modifier
            .background(
                color = Primary.copy(alpha = 0.1f),
                shape = RoundedCornerShape(50) // Pill shape
            )
            .padding(horizontal = 8.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (hasAgreedPrice) {
            // Original price struck through
            Text(
                text = "$price",
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Medium,
                color = PrimaryDark.copy(alpha = 0.6f),
                textDecoration = androidx.compose.ui.text.style.TextDecoration.LineThrough
            )
            Spacer(modifier = Modifier.width(4.dp))
        }
        Text(
            text = displayPrice.toString(),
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

/**
 * Badge showing the number of applicants for an open job.
 */
@Composable
private fun ApplicantCountBadge(count: Int) {
    Row(
        modifier = Modifier
            .background(
                color = Color(0xFF2196F3).copy(alpha = 0.1f),
                shape = RoundedCornerShape(Spacing.XS)
            )
            .padding(horizontal = Spacing.SM, vertical = Spacing.XXS),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = Icons.Default.People,
            contentDescription = null,
            tint = Color(0xFF2196F3),
            modifier = Modifier.size(12.dp)
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(
            text = stringResource(R.string.applicants_count, count),
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFF2196F3)
        )
    }
}

@Composable
private fun JobStatusBadge(status: JobStatus) {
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
            R.string.in_progress
        )
        JobStatus.COMPLETED -> Triple(
            Color(0xFF4CAF50).copy(alpha = 0.1f),
            Color(0xFF4CAF50),
            R.string.finished
        )
        JobStatus.PAID -> Triple(
            Color(0xFF4CAF50).copy(alpha = 0.1f),
            Color(0xFF4CAF50),
            R.string.finished
        )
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
