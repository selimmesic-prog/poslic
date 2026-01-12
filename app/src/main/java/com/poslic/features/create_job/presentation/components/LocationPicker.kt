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
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import com.poslic.R
import com.poslic.core.ui.components.PoslicButton
import com.poslic.core.ui.theme.Primary
import com.poslic.core.ui.theme.Spacing
import com.poslic.features.create_job.domain.model.BiHEntity
import com.poslic.features.create_job.domain.model.BiHLocationSelection
import com.poslic.features.create_job.domain.model.BiHMunicipalities
import com.poslic.features.create_job.domain.model.FederationCanton
import com.poslic.features.create_job.domain.model.RSRegion

/**
 * Location picker bottom sheet with BiH hierarchy and confirmation.
 * Users can select entity, canton/region, and municipality in one flow, then confirm.
 */
@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun LocationPickerSheet(
    location: BiHLocationSelection,
    onEntitySelected: (BiHEntity) -> Unit,
    onCantonSelected: (FederationCanton) -> Unit,
    onRegionSelected: (RSRegion) -> Unit,
    onMunicipalitySelected: (String) -> Unit,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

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
            // Entity selection
            Text(
                text = stringResource(R.string.select_entity),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(Spacing.Default))

            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(Spacing.SM),
                verticalArrangement = Arrangement.spacedBy(Spacing.SM)
            ) {
                BiHEntity.entries.forEach { entity ->
                    FilterChip(
                        selected = location.entity == entity,
                        onClick = { onEntitySelected(entity) },
                        label = { Text(stringResource(entity.titleResId)) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = Primary.copy(alpha = 0.1f),
                            selectedLabelColor = Primary
                        )
                    )
                }
            }

            // Canton/Region selection (based on entity)
            when (location.entity) {
                BiHEntity.FEDERATION -> {
                    Spacer(modifier = Modifier.height(Spacing.XL))

                    Text(
                        text = stringResource(R.string.select_canton),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Medium
                    )

                    Spacer(modifier = Modifier.height(Spacing.SM))

                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(Spacing.SM),
                        verticalArrangement = Arrangement.spacedBy(Spacing.SM)
                    ) {
                        FederationCanton.entries.forEach { canton ->
                            FilterChip(
                                selected = location.canton == canton,
                                onClick = { onCantonSelected(canton) },
                                label = { Text(stringResource(canton.titleResId)) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = Primary.copy(alpha = 0.1f),
                                    selectedLabelColor = Primary
                                )
                            )
                        }
                    }

                    // Municipality selection
                    if (location.canton != null) {
                        val municipalities = BiHMunicipalities.getMunicipalitiesForCanton(location.canton)
                        if (municipalities.isNotEmpty()) {
                            Spacer(modifier = Modifier.height(Spacing.XL))

                            Text(
                                text = stringResource(R.string.select_municipality),
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Medium
                            )

                            Spacer(modifier = Modifier.height(Spacing.SM))

                            FlowRow(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(Spacing.SM),
                                verticalArrangement = Arrangement.spacedBy(Spacing.SM)
                            ) {
                                municipalities.forEach { municipality ->
                                    FilterChip(
                                        selected = location.municipality == municipality,
                                        onClick = { onMunicipalitySelected(municipality) },
                                        label = { Text(municipality) },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = Primary.copy(alpha = 0.1f),
                                            selectedLabelColor = Primary
                                        )
                                    )
                                }
                            }
                        }
                    }
                }

                BiHEntity.REPUBLIKA_SRPSKA -> {
                    Spacer(modifier = Modifier.height(Spacing.XL))

                    Text(
                        text = stringResource(R.string.select_region),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Medium
                    )

                    Spacer(modifier = Modifier.height(Spacing.SM))

                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(Spacing.SM),
                        verticalArrangement = Arrangement.spacedBy(Spacing.SM)
                    ) {
                        RSRegion.entries.forEach { region ->
                            FilterChip(
                                selected = location.region == region,
                                onClick = { onRegionSelected(region) },
                                label = { Text(stringResource(region.titleResId)) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = Primary.copy(alpha = 0.1f),
                                    selectedLabelColor = Primary
                                )
                            )
                        }
                    }

                    // Municipality selection
                    if (location.region != null) {
                        val municipalities = BiHMunicipalities.getMunicipalitiesForRegion(location.region)
                        if (municipalities.isNotEmpty()) {
                            Spacer(modifier = Modifier.height(Spacing.XL))

                            Text(
                                text = stringResource(R.string.select_municipality),
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Medium
                            )

                            Spacer(modifier = Modifier.height(Spacing.SM))

                            FlowRow(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(Spacing.SM),
                                verticalArrangement = Arrangement.spacedBy(Spacing.SM)
                            ) {
                                municipalities.forEach { municipality ->
                                    FilterChip(
                                        selected = location.municipality == municipality,
                                        onClick = { onMunicipalitySelected(municipality) },
                                        label = { Text(municipality) },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = Primary.copy(alpha = 0.1f),
                                            selectedLabelColor = Primary
                                        )
                                    )
                                }
                            }
                        }
                    }
                }

                BiHEntity.BRCKO_DISTRICT -> {
                    // Brčko is a single municipality
                    Spacer(modifier = Modifier.height(Spacing.XL))

                    FilterChip(
                        selected = location.municipality == "Brčko",
                        onClick = { onMunicipalitySelected("Brčko") },
                        label = { Text("Brčko") },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = Primary.copy(alpha = 0.1f),
                            selectedLabelColor = Primary
                        )
                    )
                }

                null -> { }
            }

            // Confirm button
            Spacer(modifier = Modifier.height(Spacing.XL))

            PoslicButton(
                text = stringResource(R.string.confirm),
                onClick = onConfirm,
                enabled = location.isComplete(),
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

/**
 * Location display (clickable to open picker).
 */
@Composable
fun LocationDisplay(
    location: BiHLocationSelection,
    onClick: () -> Unit,
    error: String?,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(
            text = stringResource(R.string.job_location),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(Spacing.XS))

        Text(
            text = if (location.isComplete()) {
                location.toDisplayString()
            } else {
                stringResource(R.string.select_municipality)
            },
            style = MaterialTheme.typography.bodyLarge,
            color = if (location.isComplete()) {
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
