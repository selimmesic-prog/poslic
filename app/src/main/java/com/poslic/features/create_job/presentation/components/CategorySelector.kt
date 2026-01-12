package com.poslic.features.create_job.presentation.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import com.poslic.R
import com.poslic.core.ui.components.PoslicButton
import com.poslic.core.ui.theme.Primary
import com.poslic.core.ui.theme.Spacing
import com.poslic.features.create_job.domain.model.JobCategory
import com.poslic.features.create_job.domain.model.JobSubcategory

/**
 * Category selector bottom sheet with multi-step selection and confirmation.
 * Users can select main category and subcategory in one flow, then confirm.
 */
@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun CategorySelectorSheet(
    selectedCategory: JobCategory?,
    selectedSubcategory: JobSubcategory?,
    onCategorySelected: (JobCategory) -> Unit,
    onSubcategorySelected: (JobSubcategory?) -> Unit,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    // Local state for selections within the sheet
    var localCategory by remember(selectedCategory) { mutableStateOf(selectedCategory) }
    var localSubcategory by remember(selectedSubcategory) { mutableStateOf(selectedSubcategory) }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        modifier = modifier
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(Spacing.Default)
                .padding(bottom = Spacing.XL)
        ) {
            // Title
            Text(
                text = stringResource(R.string.select_category),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(Spacing.Default))

            // Main categories
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(Spacing.SM),
                verticalArrangement = Arrangement.spacedBy(Spacing.SM)
            ) {
                JobCategory.entries.forEach { category ->
                    FilterChip(
                        selected = localCategory == category,
                        onClick = {
                            localCategory = category
                            localSubcategory = null // Reset subcategory when main category changes
                            onCategorySelected(category)
                        },
                        label = { Text(stringResource(category.titleResId)) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = Primary.copy(alpha = 0.1f),
                            selectedLabelColor = Primary
                        )
                    )
                }
            }

            // Subcategories (if category selected and has subcategories)
            if (localCategory != null && localCategory!!.subcategories.isNotEmpty()) {
                Spacer(modifier = Modifier.height(Spacing.XL))

                Text(
                    text = stringResource(R.string.select_subcategory),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Medium
                )

                Spacer(modifier = Modifier.height(Spacing.SM))

                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(Spacing.SM),
                    verticalArrangement = Arrangement.spacedBy(Spacing.SM)
                ) {
                    localCategory!!.subcategories.forEach { subcategory ->
                        FilterChip(
                            selected = localSubcategory == subcategory,
                            onClick = {
                                localSubcategory = subcategory
                                onSubcategorySelected(subcategory)
                            },
                            label = { Text(stringResource(subcategory.titleResId)) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = Primary.copy(alpha = 0.1f),
                                selectedLabelColor = Primary
                            )
                        )
                    }
                }
            }

            // Confirm button
            Spacer(modifier = Modifier.height(Spacing.XL))

            PoslicButton(
                text = stringResource(R.string.confirm),
                onClick = onConfirm,
                enabled = localCategory != null,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

/**
 * Category display chip (clickable to open selector).
 */
@Composable
fun CategoryDisplayChip(
    category: JobCategory?,
    subcategory: JobSubcategory?,
    onClick: () -> Unit,
    error: String?,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(
            text = stringResource(R.string.job_category),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(Spacing.XS))

        Text(
            text = if (category != null) {
                val categoryName = stringResource(category.titleResId)
                if (subcategory != null) {
                    "$categoryName - ${stringResource(subcategory.titleResId)}"
                } else {
                    categoryName
                }
            } else {
                stringResource(R.string.select_category)
            },
            style = MaterialTheme.typography.bodyLarge,
            color = if (category != null) {
                MaterialTheme.colorScheme.onBackground
            } else {
                MaterialTheme.colorScheme.onSurfaceVariant
            },
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onClick() }
                .padding(vertical = Spacing.SM)
        )

        if (error != null) {
            Text(
                text = error,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.error
            )
        }
    }
}
