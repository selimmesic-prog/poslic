package com.poslic.features.home.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material3.Card
import androidx.compose.material3.IconButton
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.poslic.R
import com.poslic.core.ui.theme.ComponentSize
import com.poslic.core.ui.theme.CornerRadius
import com.poslic.core.ui.theme.Elevation
import com.poslic.core.ui.theme.Primary
import com.poslic.core.ui.theme.PrimaryDark
import com.poslic.core.ui.theme.PrimaryLight
import com.poslic.core.ui.theme.Spacing
import com.poslic.core.ui.theme.StarFilled
import com.poslic.core.ui.theme.TextSecondary
import com.poslic.features.create_job.domain.model.Job
import com.poslic.features.create_job.domain.model.JobTiming
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * Premium job card component for swipeable deck.
 * Designed with Material Design principles for visual hierarchy and polish.
 */
@Composable
fun JobCard(
    job: Job,
    onClientClick: (() -> Unit)? = null,
    onInfoClicked: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val cardShape = RoundedCornerShape(CornerRadius.XXL)

    Card(
        modifier = modifier
            .fillMaxSize()
            .clip(cardShape),
        shape = cardShape,
        elevation = CardDefaults.cardElevation(
            defaultElevation = Elevation.LG,
            pressedElevation = Elevation.XL
        ),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .clip(cardShape)
                .background(MaterialTheme.colorScheme.surface)
                .padding(Spacing.XL)
        ) {
            // Top Section: Category Tag + Info Button
            Box(
                modifier = Modifier.fillMaxWidth()
            ) {
                CategoryTag(
                    category = stringResource(job.category.titleResId),
                    subcategory = job.subcategory?.let { stringResource(it.titleResId) }
                )

                if (onInfoClicked != null) {
                    IconButton(
                        onClick = onInfoClicked,
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .size(48.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Info,
                            contentDescription = stringResource(R.string.job_info),
                            tint = Primary,
                            modifier = Modifier.size(28.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(Spacing.LG))

            // Title - Most prominent element
            Text(
                text = job.title,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                lineHeight = 32.sp
            )

            Spacer(modifier = Modifier.height(Spacing.MD))

            // Description
            Text(
                text = job.description,
                style = MaterialTheme.typography.bodyLarge,
                color = TextSecondary,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis,
                lineHeight = 24.sp
            )

            Spacer(modifier = Modifier.height(Spacing.LG))

            // Info Row: Location + Timing/Date combined
            JobInfoRow(
                location = job.location.toDisplayString(),
                timingDisplay = getTimingDisplayText(job)
            )

            Spacer(modifier = Modifier.weight(1f))

            // Price Section - Premium styled
            PriceSection(price = job.price, agreedPrice = job.agreedPrice)

            Spacer(modifier = Modifier.height(Spacing.LG))

            // Subtle divider
            HorizontalDivider(
                color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f),
                thickness = 1.dp
            )

            Spacer(modifier = Modifier.height(Spacing.LG))

            // Client Section - Trust builder
            ClientSection(
                clientName = job.clientName,
                clientPhotoUrl = job.clientPhotoUrl,
                rating = job.clientRating,
                onClick = onClientClick
            )
        }
    }
}

@Composable
private fun CategoryTag(
    category: String,
    subcategory: String?
) {
    Surface(
        shape = RoundedCornerShape(CornerRadius.SM),
        color = Primary.copy(alpha = 0.08f)
    ) {
        Text(
            text = if (subcategory != null) "$category • $subcategory" else category,
            style = MaterialTheme.typography.labelMedium,
            color = Primary,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(
                horizontal = Spacing.MD,
                vertical = Spacing.XS
            )
        )
    }
}

@Composable
private fun JobInfoRow(
    location: String,
    timingDisplay: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(Spacing.LG),
        verticalAlignment = Alignment.CenterVertically
    ) {
        InfoChip(
            icon = Icons.Outlined.LocationOn,
            text = location,
            modifier = Modifier.weight(1f)
        )
        InfoChip(
            icon = Icons.Outlined.Schedule,
            text = timingDisplay,
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
private fun InfoChip(
    icon: ImageVector,
    text: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .background(
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                shape = RoundedCornerShape(CornerRadius.SM)
            )
            .padding(horizontal = Spacing.MD, vertical = Spacing.SM),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = TextSecondary,
            modifier = Modifier.size(ComponentSize.IconSM)
        )
        Spacer(modifier = Modifier.width(Spacing.XS))
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = TextSecondary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
private fun PriceSection(price: Int, agreedPrice: Int? = null) {
    val displayPrice = agreedPrice ?: price
    val hasAgreedPrice = agreedPrice != null && agreedPrice != price

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                brush = Brush.horizontalGradient(
                    colors = listOf(
                        Primary,
                        PrimaryLight
                    )
                ),
                shape = RoundedCornerShape(CornerRadius.LG)
            )
            .padding(vertical = Spacing.LG, horizontal = Spacing.XL),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Show original price struck through if there's an agreed price
            if (hasAgreedPrice) {
                Text(
                    text = "$price KM",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Medium,
                    color = Color.White.copy(alpha = 0.7f),
                    textDecoration = androidx.compose.ui.text.style.TextDecoration.LineThrough
                )
            }
            Row(
                verticalAlignment = Alignment.Bottom,
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = displayPrice.toString(),
                    style = MaterialTheme.typography.displaySmall,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.White,
                    letterSpacing = (-1).sp
                )
                Spacer(modifier = Modifier.width(Spacing.XS))
                Text(
                    text = "KM",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color.White.copy(alpha = 0.9f),
                    modifier = Modifier.padding(bottom = 6.dp)
                )
            }
        }
    }
}

@Composable
private fun ClientSection(
    clientName: String,
    clientPhotoUrl: String?,
    rating: Float?,
    onClick: (() -> Unit)? = null
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .then(
                if (onClick != null) {
                    Modifier.clickable(onClick = onClick)
                } else {
                    Modifier
                }
            )
            .padding(vertical = Spacing.XS),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        // Client Avatar + Name
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.weight(1f)
        ) {
            // Avatar
            Box(
                modifier = Modifier
                    .size(ComponentSize.AvatarMedium)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.surfaceVariant)
                    .border(
                        width = 2.dp,
                        color = Primary.copy(alpha = 0.2f),
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                if (clientPhotoUrl != null) {
                    AsyncImage(
                        model = clientPhotoUrl,
                        contentDescription = clientName,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                } else {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = null,
                        tint = TextSecondary,
                        modifier = Modifier.size(ComponentSize.IconMD)
                    )
                }
            }

            Spacer(modifier = Modifier.width(Spacing.MD))

            Column {
                Text(
                    text = clientName,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = stringResource(R.string.employer),
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary
                )
            }
        }

        // Rating Badge - always show, default to 0.0 for users without reviews
        RatingBadge(rating = rating ?: 0f)
    }
}

@Composable
private fun RatingBadge(rating: Float) {
    Surface(
        shape = RoundedCornerShape(CornerRadius.SM),
        color = StarFilled.copy(alpha = 0.12f)
    ) {
        Row(
            modifier = Modifier.padding(
                horizontal = Spacing.SM,
                vertical = Spacing.XS
            ),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(Spacing.XXS)
        ) {
            Icon(
                imageVector = Icons.Default.Star,
                contentDescription = null,
                tint = StarFilled,
                modifier = Modifier.size(ComponentSize.IconXS)
            )
            Text(
                text = String.format("%.1f", rating),
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = StarFilled
            )
        }
    }
}

/**
 * Returns a user-friendly display text for the job timing.
 * - ONE_DAY: Shows the selected date (e.g., "15.01.2026")
 * - PERIOD: Shows the date range (e.g., "15.01 - 20.01")
 * - FLEXIBLE: Shows the localized "Flexible" label
 */
@Composable
private fun getTimingDisplayText(job: Job): String {
    val dateFormatter = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault())
    val shortDateFormatter = SimpleDateFormat("dd.MM", Locale.getDefault())

    return when (job.timing) {
        JobTiming.ONE_DAY -> {
            job.selectedDate?.let { dateFormatter.format(it) }
                ?: stringResource(R.string.timing_one_day)
        }
        JobTiming.PERIOD -> {
            val start = job.startDate?.let { shortDateFormatter.format(it) }
            val end = job.endDate?.let { shortDateFormatter.format(it) }
            if (start != null && end != null) {
                "$start - $end"
            } else {
                stringResource(R.string.timing_period)
            }
        }
        JobTiming.FLEXIBLE -> stringResource(R.string.timing_flexible)
    }
}

private fun JobTiming.toStringRes(): Int {
    return when (this) {
        JobTiming.ONE_DAY -> R.string.timing_one_day
        JobTiming.PERIOD -> R.string.timing_period
        JobTiming.FLEXIBLE -> R.string.timing_flexible
    }
}
