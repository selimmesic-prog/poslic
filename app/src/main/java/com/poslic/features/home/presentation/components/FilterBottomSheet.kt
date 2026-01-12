package com.poslic.features.home.presentation.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import com.poslic.R
import com.poslic.core.ui.theme.Primary
import com.poslic.core.ui.theme.Spacing
import com.poslic.features.create_job.domain.model.BiHEntity
import com.poslic.features.create_job.domain.model.BiHMunicipalities
import com.poslic.features.create_job.domain.model.FederationCanton
import com.poslic.features.create_job.domain.model.JobCategory
import com.poslic.features.create_job.domain.model.JobSubcategory
import com.poslic.features.create_job.domain.model.RSRegion

/**
 * Filter bottom sheet for home screen job filtering.
 * Supports multi-select for both categories and locations.
 */
@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun FilterBottomSheet(
    // Category filters
    selectedCategories: Set<JobCategory>,
    selectedSubcategories: Set<JobSubcategory>,
    expandedCategory: JobCategory?,
    onCategoryToggle: (JobCategory) -> Unit,
    onSubcategoryToggle: (JobCategory, JobSubcategory) -> Unit,
    onSelectAllSubcategories: (JobCategory) -> Unit,
    // Location filters - multi-select
    selectedEntities: Set<BiHEntity>,
    selectedCantons: Set<FederationCanton>,
    selectedRegions: Set<RSRegion>,
    selectedMunicipalities: Set<String>,
    expandedEntity: BiHEntity?,
    expandedCanton: FederationCanton?,
    expandedRegion: RSRegion?,
    onEntityToggle: (BiHEntity) -> Unit,
    onCantonToggle: (FederationCanton) -> Unit,
    onRegionToggle: (RSRegion) -> Unit,
    onMunicipalityToggle: (String) -> Unit,
    onSelectAllCantons: (BiHEntity) -> Unit,
    onSelectAllRegions: (BiHEntity) -> Unit,
    onSelectAllMunicipalities: (BiHEntity) -> Unit,
    // Actions
    onClearFilters: () -> Unit,
    onApplyFilters: () -> Unit,
    onDismiss: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = Spacing.Default)
                .padding(bottom = Spacing.XL)
        ) {
            // Title
            Text(
                text = stringResource(R.string.filters),
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(Spacing.LG))

            // Category section
            Text(
                text = stringResource(R.string.category),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(Spacing.SM))

            // Category chips - multi-select, tap to select/expand
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(Spacing.SM),
                verticalArrangement = Arrangement.spacedBy(Spacing.SM)
            ) {
                JobCategory.entries.forEach { category ->
                    val isSelected = category in selectedCategories
                    FilterChip(
                        selected = isSelected,
                        onClick = { onCategoryToggle(category) },
                        label = { Text(stringResource(category.titleResId)) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = Primary.copy(alpha = 0.15f),
                            selectedLabelColor = Primary
                        )
                    )
                }
            }

            // Subcategory section - only for expanded category
            AnimatedVisibility(
                visible = expandedCategory != null,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut()
            ) {
                expandedCategory?.let { category ->
                    val categorySubcategories = category.subcategories
                    val selectedInCategory = selectedSubcategories.filter { it in categorySubcategories }.toSet()
                    val allSelected = selectedInCategory.isEmpty()

                    Column {
                        Spacer(modifier = Modifier.height(Spacing.Default))

                        HorizontalDivider(
                            color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
                        )

                        Spacer(modifier = Modifier.height(Spacing.Default))

                        Text(
                            text = stringResource(category.titleResId),
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Medium,
                            color = Primary
                        )

                        Spacer(modifier = Modifier.height(Spacing.SM))

                        FlowRow(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(Spacing.SM),
                            verticalArrangement = Arrangement.spacedBy(Spacing.SM)
                        ) {
                            // "All" option
                            FilterChip(
                                selected = allSelected,
                                onClick = { onSelectAllSubcategories(category) },
                                label = { Text(stringResource(R.string.filter_all_subcategories)) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = Primary.copy(alpha = 0.15f),
                                    selectedLabelColor = Primary
                                )
                            )

                            // Individual subcategories
                            categorySubcategories.forEach { subcategory ->
                                FilterChip(
                                    selected = subcategory in selectedSubcategories,
                                    onClick = { onSubcategoryToggle(category, subcategory) },
                                    label = { Text(stringResource(subcategory.titleResId)) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = Primary.copy(alpha = 0.15f),
                                        selectedLabelColor = Primary
                                    )
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(Spacing.LG))

            HorizontalDivider(
                color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
            )

            Spacer(modifier = Modifier.height(Spacing.LG))

            // Location section
            Text(
                text = stringResource(R.string.location),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(Spacing.SM))

            // Entity selection - multi-select
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(Spacing.SM),
                verticalArrangement = Arrangement.spacedBy(Spacing.SM)
            ) {
                BiHEntity.entries.forEach { entity ->
                    FilterChip(
                        selected = entity in selectedEntities,
                        onClick = { onEntityToggle(entity) },
                        label = { Text(stringResource(entity.titleResId)) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = Primary.copy(alpha = 0.15f),
                            selectedLabelColor = Primary
                        )
                    )
                }
            }

            // Canton/Region selection based on expanded entity
            AnimatedVisibility(
                visible = expandedEntity != null,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut()
            ) {
                Column {
                    when (expandedEntity) {
                        BiHEntity.FEDERATION -> {
                            val allCantonsSelected = selectedCantons.isEmpty()

                            Spacer(modifier = Modifier.height(Spacing.Default))

                            HorizontalDivider(
                                color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
                            )

                            Spacer(modifier = Modifier.height(Spacing.Default))

                            Text(
                                text = stringResource(R.string.select_canton),
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.Medium,
                                color = Primary
                            )

                            Spacer(modifier = Modifier.height(Spacing.SM))

                            FlowRow(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(Spacing.SM),
                                verticalArrangement = Arrangement.spacedBy(Spacing.SM)
                            ) {
                                // "All cantons" option
                                FilterChip(
                                    selected = allCantonsSelected,
                                    onClick = { onSelectAllCantons(BiHEntity.FEDERATION) },
                                    label = { Text(stringResource(R.string.filter_all_cantons)) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = Primary.copy(alpha = 0.15f),
                                        selectedLabelColor = Primary
                                    )
                                )

                                FederationCanton.entries.forEach { canton ->
                                    FilterChip(
                                        selected = canton in selectedCantons,
                                        onClick = { onCantonToggle(canton) },
                                        label = { Text(stringResource(canton.titleResId)) },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = Primary.copy(alpha = 0.15f),
                                            selectedLabelColor = Primary
                                        )
                                    )
                                }
                            }

                            // Municipality selection for expanded canton only
                            AnimatedVisibility(
                                visible = expandedCanton != null,
                                enter = expandVertically() + fadeIn(),
                                exit = shrinkVertically() + fadeOut()
                            ) {
                                expandedCanton?.let { canton ->
                                    val municipalities = BiHMunicipalities.getMunicipalitiesForCanton(canton)
                                    val selectedInCanton = selectedMunicipalities.filter { it in municipalities }.toSet()
                                    val allMunicipalitiesSelected = selectedInCanton.isEmpty()

                                    Column {
                                        Spacer(modifier = Modifier.height(Spacing.Default))

                                        Text(
                                            text = stringResource(canton.titleResId),
                                            style = MaterialTheme.typography.bodyMedium,
                                            fontWeight = FontWeight.Medium,
                                            color = Primary
                                        )

                                        Spacer(modifier = Modifier.height(Spacing.SM))

                                        FlowRow(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.spacedBy(Spacing.SM),
                                            verticalArrangement = Arrangement.spacedBy(Spacing.SM)
                                        ) {
                                            // "All municipalities" option
                                            FilterChip(
                                                selected = allMunicipalitiesSelected,
                                                onClick = { onSelectAllMunicipalities(BiHEntity.FEDERATION) },
                                                label = { Text(stringResource(R.string.filter_all_municipalities)) },
                                                colors = FilterChipDefaults.filterChipColors(
                                                    selectedContainerColor = Primary.copy(alpha = 0.15f),
                                                    selectedLabelColor = Primary
                                                )
                                            )

                                            municipalities.forEach { municipality ->
                                                FilterChip(
                                                    selected = municipality in selectedMunicipalities,
                                                    onClick = { onMunicipalityToggle(municipality) },
                                                    label = { Text(municipality) },
                                                    colors = FilterChipDefaults.filterChipColors(
                                                        selectedContainerColor = Primary.copy(alpha = 0.15f),
                                                        selectedLabelColor = Primary
                                                    )
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        BiHEntity.REPUBLIKA_SRPSKA -> {
                            val allRegionsSelected = selectedRegions.isEmpty()

                            Spacer(modifier = Modifier.height(Spacing.Default))

                            HorizontalDivider(
                                color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
                            )

                            Spacer(modifier = Modifier.height(Spacing.Default))

                            Text(
                                text = stringResource(R.string.select_region),
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.Medium,
                                color = Primary
                            )

                            Spacer(modifier = Modifier.height(Spacing.SM))

                            FlowRow(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(Spacing.SM),
                                verticalArrangement = Arrangement.spacedBy(Spacing.SM)
                            ) {
                                // "All regions" option
                                FilterChip(
                                    selected = allRegionsSelected,
                                    onClick = { onSelectAllRegions(BiHEntity.REPUBLIKA_SRPSKA) },
                                    label = { Text(stringResource(R.string.filter_all_regions)) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = Primary.copy(alpha = 0.15f),
                                        selectedLabelColor = Primary
                                    )
                                )

                                RSRegion.entries.forEach { region ->
                                    FilterChip(
                                        selected = region in selectedRegions,
                                        onClick = { onRegionToggle(region) },
                                        label = { Text(stringResource(region.titleResId)) },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = Primary.copy(alpha = 0.15f),
                                            selectedLabelColor = Primary
                                        )
                                    )
                                }
                            }

                            // Municipality selection for expanded region only
                            AnimatedVisibility(
                                visible = expandedRegion != null,
                                enter = expandVertically() + fadeIn(),
                                exit = shrinkVertically() + fadeOut()
                            ) {
                                expandedRegion?.let { region ->
                                    val municipalities = BiHMunicipalities.getMunicipalitiesForRegion(region)
                                    val selectedInRegion = selectedMunicipalities.filter { it in municipalities }.toSet()
                                    val allMunicipalitiesSelected = selectedInRegion.isEmpty()

                                    Column {
                                        Spacer(modifier = Modifier.height(Spacing.Default))

                                        Text(
                                            text = stringResource(region.titleResId),
                                            style = MaterialTheme.typography.bodyMedium,
                                            fontWeight = FontWeight.Medium,
                                            color = Primary
                                        )

                                        Spacer(modifier = Modifier.height(Spacing.SM))

                                        FlowRow(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.spacedBy(Spacing.SM),
                                            verticalArrangement = Arrangement.spacedBy(Spacing.SM)
                                        ) {
                                            // "All municipalities" option
                                            FilterChip(
                                                selected = allMunicipalitiesSelected,
                                                onClick = { onSelectAllMunicipalities(BiHEntity.REPUBLIKA_SRPSKA) },
                                                label = { Text(stringResource(R.string.filter_all_municipalities)) },
                                                colors = FilterChipDefaults.filterChipColors(
                                                    selectedContainerColor = Primary.copy(alpha = 0.15f),
                                                    selectedLabelColor = Primary
                                                )
                                            )

                                            municipalities.forEach { municipality ->
                                                FilterChip(
                                                    selected = municipality in selectedMunicipalities,
                                                    onClick = { onMunicipalityToggle(municipality) },
                                                    label = { Text(municipality) },
                                                    colors = FilterChipDefaults.filterChipColors(
                                                        selectedContainerColor = Primary.copy(alpha = 0.15f),
                                                        selectedLabelColor = Primary
                                                    )
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        BiHEntity.BRCKO_DISTRICT -> {
                            Spacer(modifier = Modifier.height(Spacing.Default))

                            HorizontalDivider(
                                color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
                            )

                            Spacer(modifier = Modifier.height(Spacing.Default))

                            FilterChip(
                                selected = "Brčko" in selectedMunicipalities,
                                onClick = { onMunicipalityToggle("Brčko") },
                                label = { Text("Brčko") },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = Primary.copy(alpha = 0.15f),
                                    selectedLabelColor = Primary
                                )
                            )
                        }

                        null -> { }
                    }
                }
            }

            Spacer(modifier = Modifier.height(Spacing.XL))

            // Action buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(Spacing.SM)
            ) {
                OutlinedButton(
                    onClick = onClearFilters,
                    modifier = Modifier.weight(1f)
                ) {
                    Text(stringResource(R.string.clear_filters))
                }

                Button(
                    onClick = onApplyFilters,
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(containerColor = Primary)
                ) {
                    Text(stringResource(R.string.show_results))
                }
            }
        }
    }
}
