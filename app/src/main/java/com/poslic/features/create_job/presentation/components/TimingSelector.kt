package com.poslic.features.create_job.presentation.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SelectableDates
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.poslic.R
import com.poslic.core.ui.theme.CornerRadius
import com.poslic.core.ui.theme.Primary
import com.poslic.core.ui.theme.Spacing
import com.poslic.features.create_job.domain.model.JobTiming
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * Timing selector component with date pickers.
 *
 * - "Jedan dan" shows a single date picker
 * - "Period" shows start and end date pickers
 * - "Fleksibilno" shows no date picker
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TimingSelector(
    selectedTiming: JobTiming,
    selectedDate: Date?,
    startDate: Date?,
    endDate: Date?,
    showDatePicker: Boolean,
    showStartDatePicker: Boolean,
    showEndDatePicker: Boolean,
    onTimingSelected: (JobTiming) -> Unit,
    onDateSelected: (Date) -> Unit,
    onStartDateSelected: (Date) -> Unit,
    onEndDateSelected: (Date) -> Unit,
    onShowDatePicker: () -> Unit,
    onHideDatePicker: () -> Unit,
    onShowStartDatePicker: () -> Unit,
    onHideStartDatePicker: () -> Unit,
    onShowEndDatePicker: () -> Unit,
    onHideEndDatePicker: () -> Unit,
    dateError: String?,
    modifier: Modifier = Modifier
) {
    val dateFormatter = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault())

    Column(modifier = modifier) {
        Text(
            text = stringResource(R.string.job_timing),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(Spacing.SM))

        // Timing chips
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(Spacing.SM)
        ) {
            FilterChip(
                selected = selectedTiming == JobTiming.ONE_DAY,
                onClick = { onTimingSelected(JobTiming.ONE_DAY) },
                label = { Text(stringResource(R.string.timing_one_day)) },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = Primary.copy(alpha = 0.1f),
                    selectedLabelColor = Primary
                )
            )

            FilterChip(
                selected = selectedTiming == JobTiming.PERIOD,
                onClick = { onTimingSelected(JobTiming.PERIOD) },
                label = { Text(stringResource(R.string.timing_period)) },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = Primary.copy(alpha = 0.1f),
                    selectedLabelColor = Primary
                )
            )

            FilterChip(
                selected = selectedTiming == JobTiming.FLEXIBLE,
                onClick = { onTimingSelected(JobTiming.FLEXIBLE) },
                label = { Text(stringResource(R.string.timing_flexible)) },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = Primary.copy(alpha = 0.1f),
                    selectedLabelColor = Primary
                )
            )
        }

        // Date selection based on timing type
        when (selectedTiming) {
            JobTiming.ONE_DAY -> {
                Spacer(modifier = Modifier.height(Spacing.MD))

                DateSelectionButton(
                    label = stringResource(R.string.select_date),
                    selectedDate = selectedDate?.let { dateFormatter.format(it) },
                    onClick = onShowDatePicker,
                    hasError = dateError != null
                )
            }

            JobTiming.PERIOD -> {
                Spacer(modifier = Modifier.height(Spacing.MD))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(Spacing.MD)
                ) {
                    DateSelectionButton(
                        label = stringResource(R.string.select_start_date),
                        selectedDate = startDate?.let { dateFormatter.format(it) },
                        onClick = onShowStartDatePicker,
                        hasError = dateError != null && startDate == null,
                        modifier = Modifier.weight(1f)
                    )

                    DateSelectionButton(
                        label = stringResource(R.string.select_end_date),
                        selectedDate = endDate?.let { dateFormatter.format(it) },
                        onClick = onShowEndDatePicker,
                        hasError = dateError != null && endDate == null,
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            JobTiming.FLEXIBLE -> {
                // No date selection needed
            }
        }

        // Error message
        if (dateError != null) {
            Spacer(modifier = Modifier.height(Spacing.XS))
            Text(
                text = dateError,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.error
            )
        }
    }

    // Date picker dialogs
    if (showDatePicker) {
        DatePickerDialogComponent(
            onDateSelected = { date ->
                onDateSelected(date)
            },
            onDismiss = onHideDatePicker,
            minDate = System.currentTimeMillis()
        )
    }

    if (showStartDatePicker) {
        DatePickerDialogComponent(
            onDateSelected = { date ->
                onStartDateSelected(date)
            },
            onDismiss = onHideStartDatePicker,
            minDate = System.currentTimeMillis()
        )
    }

    if (showEndDatePicker) {
        DatePickerDialogComponent(
            onDateSelected = { date ->
                onEndDateSelected(date)
            },
            onDismiss = onHideEndDatePicker,
            minDate = startDate?.time ?: System.currentTimeMillis()
        )
    }
}

@Composable
private fun DateSelectionButton(
    label: String,
    selectedDate: String?,
    onClick: () -> Unit,
    hasError: Boolean,
    modifier: Modifier = Modifier
) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier,
        shape = RoundedCornerShape(Spacing.SM),
        border = BorderStroke(
            width = 1.dp,
            color = if (hasError) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.outline
        )
    ) {
        Icon(
            imageVector = Icons.Default.CalendarToday,
            contentDescription = null,
            modifier = Modifier.size(18.dp),
            tint = if (hasError) MaterialTheme.colorScheme.error else Primary
        )
        Spacer(modifier = Modifier.width(Spacing.SM))
        Text(
            text = selectedDate ?: label,
            color = if (selectedDate != null) {
                MaterialTheme.colorScheme.onSurface
            } else if (hasError) {
                MaterialTheme.colorScheme.error
            } else {
                MaterialTheme.colorScheme.onSurfaceVariant
            }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DatePickerDialogComponent(
    onDateSelected: (Date) -> Unit,
    onDismiss: () -> Unit,
    minDate: Long
) {
    val datePickerState = rememberDatePickerState(
        selectableDates = object : SelectableDates {
            override fun isSelectableDate(utcTimeMillis: Long): Boolean {
                return utcTimeMillis >= minDate - 86400000 // Allow today (subtract one day buffer)
            }
        }
    )

    DatePickerDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            TextButton(
                onClick = {
                    datePickerState.selectedDateMillis?.let { millis ->
                        onDateSelected(Date(millis))
                    }
                }
            ) {
                Text(stringResource(R.string.confirm), color = Primary)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(stringResource(R.string.cancel))
            }
        }
    ) {
        DatePicker(state = datePickerState)
    }
}

// Backwards compatibility overload for simpler usage
@Composable
fun TimingSelector(
    selectedTiming: JobTiming,
    onTimingSelected: (JobTiming) -> Unit,
    modifier: Modifier = Modifier
) {
    TimingSelector(
        selectedTiming = selectedTiming,
        selectedDate = null,
        startDate = null,
        endDate = null,
        showDatePicker = false,
        showStartDatePicker = false,
        showEndDatePicker = false,
        onTimingSelected = onTimingSelected,
        onDateSelected = {},
        onStartDateSelected = {},
        onEndDateSelected = {},
        onShowDatePicker = {},
        onHideDatePicker = {},
        onShowStartDatePicker = {},
        onHideStartDatePicker = {},
        onShowEndDatePicker = {},
        onHideEndDatePicker = {},
        dateError = null,
        modifier = modifier
    )
}

/**
 * Modern timing selector with large chips and icons.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TimingSelectorModern(
    selectedTiming: JobTiming,
    selectedDate: Date?,
    startDate: Date?,
    endDate: Date?,
    showDatePicker: Boolean,
    showStartDatePicker: Boolean,
    showEndDatePicker: Boolean,
    onTimingSelected: (JobTiming) -> Unit,
    onDateSelected: (Date) -> Unit,
    onStartDateSelected: (Date) -> Unit,
    onEndDateSelected: (Date) -> Unit,
    onShowDatePicker: () -> Unit,
    onHideDatePicker: () -> Unit,
    onShowStartDatePicker: () -> Unit,
    onHideStartDatePicker: () -> Unit,
    onShowEndDatePicker: () -> Unit,
    onHideEndDatePicker: () -> Unit,
    dateError: String?,
    modifier: Modifier = Modifier
) {
    val dateFormatter = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault())

    Column(modifier = modifier) {
        Text(
            text = stringResource(R.string.job_timing),
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(Spacing.MD))

        // Large modern timing chips
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(Spacing.SM)
        ) {
            TimingChipModern(
                icon = Icons.Default.CalendarToday,
                label = stringResource(R.string.timing_one_day),
                selected = selectedTiming == JobTiming.ONE_DAY,
                onClick = { onTimingSelected(JobTiming.ONE_DAY) },
                modifier = Modifier.weight(1f)
            )

            TimingChipModern(
                icon = Icons.Default.DateRange,
                label = stringResource(R.string.timing_period),
                selected = selectedTiming == JobTiming.PERIOD,
                onClick = { onTimingSelected(JobTiming.PERIOD) },
                modifier = Modifier.weight(1f)
            )

            TimingChipModern(
                icon = Icons.Default.Schedule,
                label = stringResource(R.string.timing_flexible),
                selected = selectedTiming == JobTiming.FLEXIBLE,
                onClick = { onTimingSelected(JobTiming.FLEXIBLE) },
                modifier = Modifier.weight(1f)
            )
        }

        // Date selection based on timing type
        when (selectedTiming) {
            JobTiming.ONE_DAY -> {
                Spacer(modifier = Modifier.height(Spacing.MD))

                DateSelectionButtonModern(
                    label = stringResource(R.string.select_date),
                    selectedDate = selectedDate?.let { dateFormatter.format(it) },
                    onClick = onShowDatePicker,
                    hasError = dateError != null
                )
            }

            JobTiming.PERIOD -> {
                Spacer(modifier = Modifier.height(Spacing.MD))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(Spacing.MD)
                ) {
                    DateSelectionButtonModern(
                        label = stringResource(R.string.select_start_date),
                        selectedDate = startDate?.let { dateFormatter.format(it) },
                        onClick = onShowStartDatePicker,
                        hasError = dateError != null && startDate == null,
                        modifier = Modifier.weight(1f)
                    )

                    DateSelectionButtonModern(
                        label = stringResource(R.string.select_end_date),
                        selectedDate = endDate?.let { dateFormatter.format(it) },
                        onClick = onShowEndDatePicker,
                        hasError = dateError != null && endDate == null,
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            JobTiming.FLEXIBLE -> {
                // No date selection needed
            }
        }

        // Error message
        if (dateError != null) {
            Spacer(modifier = Modifier.height(Spacing.XS))
            Text(
                text = dateError,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.error
            )
        }
    }

    // Date picker dialogs
    if (showDatePicker) {
        DatePickerDialogComponent(
            onDateSelected = { date ->
                onDateSelected(date)
            },
            onDismiss = onHideDatePicker,
            minDate = System.currentTimeMillis()
        )
    }

    if (showStartDatePicker) {
        DatePickerDialogComponent(
            onDateSelected = { date ->
                onStartDateSelected(date)
            },
            onDismiss = onHideStartDatePicker,
            minDate = System.currentTimeMillis()
        )
    }

    if (showEndDatePicker) {
        DatePickerDialogComponent(
            onDateSelected = { date ->
                onEndDateSelected(date)
            },
            onDismiss = onHideEndDatePicker,
            minDate = startDate?.time ?: System.currentTimeMillis()
        )
    }
}

/**
 * Modern timing chip with icon.
 */
@Composable
private fun TimingChipModern(
    icon: ImageVector,
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val backgroundColor = if (selected) Primary.copy(alpha = 0.12f) else Color.Transparent
    val borderColor = if (selected) Primary else MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)
    val contentColor = if (selected) Primary else MaterialTheme.colorScheme.onSurfaceVariant

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(CornerRadius.MD))
            .background(backgroundColor)
            .border(
                width = if (selected) 2.dp else 1.dp,
                color = borderColor,
                shape = RoundedCornerShape(CornerRadius.MD)
            )
            .clickable { onClick() }
            .padding(vertical = Spacing.MD, horizontal = Spacing.SM),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = contentColor,
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.height(Spacing.XS))
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
                color = contentColor
            )
        }
    }
}

/**
 * Modern date selection button.
 */
@Composable
private fun DateSelectionButtonModern(
    label: String,
    selectedDate: String?,
    onClick: () -> Unit,
    hasError: Boolean,
    modifier: Modifier = Modifier
) {
    val borderColor = when {
        hasError -> MaterialTheme.colorScheme.error
        selectedDate != null -> Primary
        else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)
    }

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(CornerRadius.MD))
            .border(
                width = if (hasError || selectedDate != null) 2.dp else 1.dp,
                color = borderColor,
                shape = RoundedCornerShape(CornerRadius.MD)
            )
            .clickable { onClick() }
            .padding(Spacing.MD),
        contentAlignment = Alignment.Center
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = Icons.Default.CalendarMonth,
                contentDescription = null,
                modifier = Modifier.size(20.dp),
                tint = when {
                    hasError -> MaterialTheme.colorScheme.error
                    selectedDate != null -> Primary
                    else -> MaterialTheme.colorScheme.onSurfaceVariant
                }
            )
            Spacer(modifier = Modifier.width(Spacing.SM))
            Text(
                text = selectedDate ?: label,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = if (selectedDate != null) FontWeight.Medium else FontWeight.Normal,
                color = when {
                    selectedDate != null -> MaterialTheme.colorScheme.onSurface
                    hasError -> MaterialTheme.colorScheme.error
                    else -> MaterialTheme.colorScheme.onSurfaceVariant
                }
            )
        }
    }
}
