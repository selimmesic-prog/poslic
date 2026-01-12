package com.poslic.features.profile.presentation.profile.components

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
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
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
import com.poslic.core.ui.theme.CornerRadius
import com.poslic.core.ui.theme.Primary
import com.poslic.core.ui.theme.Spacing
import com.poslic.features.profile.domain.model.ReviewRole
import java.util.Locale

/**
 * Reviews section with tabs for Worker/Employer reviews.
 * Shows a compact summary card that navigates to the full reviews list.
 */
@Composable
fun ReviewsSection(
    selectedRole: ReviewRole,
    clientRating: Float,
    taskerRating: Float,
    clientReviewCount: Int,
    taskerReviewCount: Int,
    onRoleSelected: (ReviewRole) -> Unit,
    onSeeAllClicked: (ReviewRole) -> Unit = {},
    isLoading: Boolean,
    modifier: Modifier = Modifier
) {
    // Display 0.0 if no reviews exist, otherwise show actual rating
    val displayedTaskerRating = if (taskerReviewCount > 0) taskerRating else 0f
    val displayedClientRating = if (clientReviewCount > 0) clientRating else 0f

    // Current rating and count based on selected tab
    val currentRating = if (selectedRole == ReviewRole.TASKER) displayedTaskerRating else displayedClientRating
    val currentCount = if (selectedRole == ReviewRole.TASKER) taskerReviewCount else clientReviewCount

    Column(modifier = modifier.fillMaxWidth()) {
        // Section title
        Text(
            text = stringResource(R.string.reviews),
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(Spacing.MD))

        // Segmented control for role selection
        ReviewRoleSegmentedControl(
            selectedRole = selectedRole,
            taskerRating = displayedTaskerRating,
            clientRating = displayedClientRating,
            onRoleSelected = onRoleSelected
        )

        Spacer(modifier = Modifier.height(Spacing.Default))

        // Summary Card
        ReviewSummaryCard(
            rating = currentRating,
            reviewCount = currentCount
        )
    }
}

/**
 * Compact summary card showing average rating and review count.
 */
@Composable
private fun ReviewSummaryCard(
    rating: Float,
    reviewCount: Int,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(Spacing.Default),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Large star icon
            Icon(
                imageVector = Icons.Default.Star,
                contentDescription = null,
                modifier = Modifier.size(40.dp),
                tint = Primary
            )

            Spacer(modifier = Modifier.width(Spacing.MD))

            Column {
                // Large rating number
                Text(
                    text = String.format(Locale.getDefault(), "%.1f", rating),
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                // Review count text
                Text(
                    text = when (reviewCount) {
                        0 -> stringResource(R.string.no_reviews)
                        1 -> stringResource(R.string.based_on_one_review)
                        else -> stringResource(R.string.based_on_reviews, reviewCount)
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

/**
 * Modern segmented control for switching between Worker and Employer reviews.
 */
@Composable
private fun ReviewRoleSegmentedControl(
    selectedRole: ReviewRole,
    taskerRating: Float,
    clientRating: Float,
    onRoleSelected: (ReviewRole) -> Unit,
    modifier: Modifier = Modifier
) {
    val segmentCornerRadius = CornerRadius.MD

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(segmentCornerRadius),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(4.dp)
        ) {
            // Worker segment
            SegmentButton(
                label = stringResource(R.string.as_worker),
                rating = taskerRating,
                isSelected = selectedRole == ReviewRole.TASKER,
                onClick = { onRoleSelected(ReviewRole.TASKER) },
                modifier = Modifier.weight(1f)
            )

            // Employer segment
            SegmentButton(
                label = stringResource(R.string.as_employer),
                rating = clientRating,
                isSelected = selectedRole == ReviewRole.CLIENT,
                onClick = { onRoleSelected(ReviewRole.CLIENT) },
                modifier = Modifier.weight(1f)
            )
        }
    }
}

/**
 * Individual segment button within the segmented control.
 */
@Composable
private fun SegmentButton(
    label: String,
    rating: Float,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val backgroundColor = if (isSelected) Color.White else Color.Transparent
    val contentColor = if (isSelected) Primary else MaterialTheme.colorScheme.onSurfaceVariant
    val elevation = if (isSelected) 2.dp else 0.dp

    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(CornerRadius.SM))
            .clickable { onClick() },
        shape = RoundedCornerShape(CornerRadius.SM),
        color = backgroundColor,
        shadowElevation = elevation
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = Spacing.MD, horizontal = Spacing.SM),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
                color = contentColor
            )

            Spacer(modifier = Modifier.width(Spacing.XS))

            Icon(
                imageVector = Icons.Default.Star,
                contentDescription = null,
                modifier = Modifier.size(14.dp),
                tint = if (isSelected) Primary else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
            )

            Spacer(modifier = Modifier.width(2.dp))

            Text(
                text = String.format(Locale.getDefault(), "%.1f", rating),
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
                color = contentColor
            )
        }
    }
}
