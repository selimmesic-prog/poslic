package com.poslic.features.create_job.presentation

import android.widget.Toast
import com.poslic.BuildConfig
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
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Sell
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.poslic.R
import com.poslic.core.ui.components.PoslicButton
import com.poslic.core.ui.components.PoslicButtonSize
import com.poslic.core.ui.components.PoslicTextField
import com.poslic.core.ui.theme.CornerRadius
import com.poslic.core.ui.theme.FontSize
import com.poslic.core.ui.theme.Primary
import com.poslic.core.ui.theme.Spacing
import com.poslic.core.utils.ObserveAsEvents
import com.poslic.features.create_job.domain.model.JobCategory
import com.poslic.features.create_job.domain.model.JobSubcategory
import com.poslic.features.create_job.domain.model.BiHLocationSelection
import com.poslic.features.create_job.presentation.components.CategorySelectorSheet
import com.poslic.features.create_job.presentation.components.LocationPickerSheet
import com.poslic.features.create_job.presentation.components.TimingSelectorModern
import com.poslic.features.create_job.presentation.contract.CreateJobEffect
import com.poslic.features.create_job.presentation.contract.CreateJobIntent
import com.poslic.features.create_job.presentation.contract.CreateJobState
import com.poslic.features.create_job.presentation.model.CreateJobValidationError
import org.koin.androidx.compose.koinViewModel

/**
 * Create Job screen with modern, user-friendly design.
 */
@Composable
fun CreateJobScreen(
    onNavigateBack: () -> Unit,
    onNavigateToJobDetails: (String) -> Unit,
    viewModel: CreateJobViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current

    // Handle effects
    ObserveAsEvents(viewModel.effect) { effect ->
        when (effect) {
            is CreateJobEffect.NavigateBack -> onNavigateBack()
            is CreateJobEffect.NavigateToJobDetails -> onNavigateToJobDetails(effect.jobId)
            is CreateJobEffect.ShowError -> {
                Toast.makeText(
                    context,
                    context.getString(effect.error.messageResId),
                    Toast.LENGTH_LONG
                ).show()
            }
            is CreateJobEffect.ShowSuccess -> {
                Toast.makeText(
                    context,
                    context.getString(effect.messageResId),
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    CreateJobScreenContent(
        state = state,
        onIntent = viewModel::onIntent
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CreateJobScreenContent(
    state: CreateJobState,
    onIntent: (CreateJobIntent) -> Unit
) {
    // Category picker sheet
    if (state.showCategoryPicker) {
        CategorySelectorSheet(
            selectedCategory = state.category,
            selectedSubcategory = state.subcategory,
            onCategorySelected = { onIntent(CreateJobIntent.OnCategorySelected(it)) },
            onSubcategorySelected = { onIntent(CreateJobIntent.OnSubcategorySelected(it)) },
            onConfirm = { onIntent(CreateJobIntent.OnHideCategoryPicker) },
            onDismiss = { onIntent(CreateJobIntent.OnHideCategoryPicker) }
        )
    }

    // Location picker sheet
    if (state.showLocationPicker) {
        LocationPickerSheet(
            location = state.location,
            onEntitySelected = { onIntent(CreateJobIntent.OnEntitySelected(it)) },
            onCantonSelected = { onIntent(CreateJobIntent.OnCantonSelected(it)) },
            onRegionSelected = { onIntent(CreateJobIntent.OnRegionSelected(it)) },
            onMunicipalitySelected = { onIntent(CreateJobIntent.OnMunicipalitySelected(it)) },
            onConfirm = { onIntent(CreateJobIntent.OnHideLocationPicker) },
            onDismiss = { onIntent(CreateJobIntent.OnHideLocationPicker) }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.create_job)) },
                navigationIcon = {
                    IconButton(onClick = { onIntent(CreateJobIntent.OnBackClicked) }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.back)
                        )
                    }
                },
                actions = {
                    if (BuildConfig.DEBUG) {
                        TextButton(onClick = { onIntent(CreateJobIntent.OnFillDummyData) }) {
                            Text("Fill")
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        },
        bottomBar = {
            // Main CTA Button - Full width at bottom
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .imePadding(),
                color = MaterialTheme.colorScheme.background,
                shadowElevation = 8.dp
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = Spacing.Default, vertical = Spacing.MD)
                ) {
                    PoslicButton(
                        text = stringResource(R.string.post_ad),
                        onClick = { onIntent(CreateJobIntent.OnCreateClicked) },
                        isLoading = state.isLoading,
                        enabled = !state.isLoading,
                        size = PoslicButtonSize.Large,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = Spacing.Default)
                .background(MaterialTheme.colorScheme.background)
        ) {
            Spacer(modifier = Modifier.height(Spacing.SM))

            // 1. TITLE - Large headline style
            TitleSection(
                title = state.title,
                onTitleChanged = { onIntent(CreateJobIntent.OnTitleChanged(it)) },
                error = state.titleError
            )

            Spacer(modifier = Modifier.height(Spacing.XL))

            // 2. CATEGORY & LOCATION - Side by side with icons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(Spacing.MD)
            ) {
                SelectableFieldCard(
                    icon = Icons.Default.Sell,
                    label = stringResource(R.string.job_category),
                    value = state.category?.let { category ->
                        val categoryName = stringResource(category.titleResId)
                        state.subcategory?.let { sub ->
                            "$categoryName"
                        } ?: categoryName
                    },
                    placeholder = stringResource(R.string.select_category),
                    onClick = { onIntent(CreateJobIntent.OnShowCategoryPicker) },
                    hasError = state.categoryError != null,
                    modifier = Modifier.weight(1f)
                )

                SelectableFieldCard(
                    icon = Icons.Default.LocationOn,
                    label = stringResource(R.string.job_location),
                    value = if (state.location.isComplete()) {
                        state.location.municipality ?: ""
                    } else null,
                    placeholder = stringResource(R.string.select_municipality),
                    onClick = { onIntent(CreateJobIntent.OnShowLocationPicker) },
                    hasError = state.locationError != null,
                    modifier = Modifier.weight(1f)
                )
            }

            // Error messages for category/location
            if (state.categoryError != null || state.locationError != null) {
                Spacer(modifier = Modifier.height(Spacing.XS))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(Spacing.MD)
                ) {
                    Box(modifier = Modifier.weight(1f)) {
                        state.categoryError?.let {
                            Text(
                                text = it.toErrorString(),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.error
                            )
                        }
                    }
                    Box(modifier = Modifier.weight(1f)) {
                        state.locationError?.let {
                            Text(
                                text = it.toErrorString(),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.error
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(Spacing.XL))

            // 3. PRICE - Hero element
            PriceHeroSection(
                priceText = state.priceText,
                onPriceChanged = { onIntent(CreateJobIntent.OnPriceChanged(it)) },
                error = state.priceError
            )

            Spacer(modifier = Modifier.height(Spacing.XL))

            // 4. TIMING - Modern selection chips with icons
            TimingSelectorModern(
                selectedTiming = state.timing,
                selectedDate = state.selectedDate,
                startDate = state.startDate,
                endDate = state.endDate,
                showDatePicker = state.showDatePicker,
                showStartDatePicker = state.showStartDatePicker,
                showEndDatePicker = state.showEndDatePicker,
                onTimingSelected = { onIntent(CreateJobIntent.OnTimingSelected(it)) },
                onDateSelected = { onIntent(CreateJobIntent.OnDateSelected(it)) },
                onStartDateSelected = { onIntent(CreateJobIntent.OnStartDateSelected(it)) },
                onEndDateSelected = { onIntent(CreateJobIntent.OnEndDateSelected(it)) },
                onShowDatePicker = { onIntent(CreateJobIntent.OnShowDatePicker) },
                onHideDatePicker = { onIntent(CreateJobIntent.OnHideDatePicker) },
                onShowStartDatePicker = { onIntent(CreateJobIntent.OnShowStartDatePicker) },
                onHideStartDatePicker = { onIntent(CreateJobIntent.OnHideStartDatePicker) },
                onShowEndDatePicker = { onIntent(CreateJobIntent.OnShowEndDatePicker) },
                onHideEndDatePicker = { onIntent(CreateJobIntent.OnHideEndDatePicker) },
                dateError = state.dateError?.toErrorString(),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(Spacing.XL))

            // 5. DESCRIPTION - Taller input field
            DescriptionSection(
                description = state.description,
                onDescriptionChanged = { onIntent(CreateJobIntent.OnDescriptionChanged(it)) },
                error = state.descriptionError
            )

            Spacer(modifier = Modifier.height(Spacing.Default))

            // 6. REQUIREMENTS (Optional)
            PoslicTextField(
                value = state.requirements,
                onValueChange = { onIntent(CreateJobIntent.OnRequirementsChanged(it)) },
                label = stringResource(R.string.job_requirements),
                singleLine = false,
                maxLines = 3,
                imeAction = ImeAction.Done,
                onImeAction = { onIntent(CreateJobIntent.OnCreateClicked) },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(Spacing.XL))
        }
    }
}

/**
 * Title section with large headline style.
 */
@Composable
private fun TitleSection(
    title: String,
    onTitleChanged: (String) -> Unit,
    error: CreateJobValidationError?
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        // Question-style label
        Text(
            text = stringResource(R.string.what_needs_to_be_done),
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(Spacing.MD))

        // Large title input
        BasicTextField(
            value = title,
            onValueChange = onTitleChanged,
            textStyle = TextStyle(
                fontSize = FontSize.XXL,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onBackground
            ),
            cursorBrush = SolidColor(Primary),
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
            modifier = Modifier.fillMaxWidth(),
            decorationBox = { innerTextField ->
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(
                            width = if (error != null) 2.dp else 1.dp,
                            color = if (error != null) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.outline.copy(alpha = 0.3f),
                            shape = RoundedCornerShape(CornerRadius.MD)
                        )
                        .padding(Spacing.Default)
                ) {
                    if (title.isEmpty()) {
                        Text(
                            text = stringResource(R.string.job_title_placeholder),
                            style = TextStyle(
                                fontSize = FontSize.XXL,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
                            )
                        )
                    }
                    innerTextField()
                }
            }
        )

        if (error != null) {
            Spacer(modifier = Modifier.height(Spacing.XS))
            Text(
                text = error.toErrorString(),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.error
            )
        }
    }
}

/**
 * Selectable field card with icon.
 */
@Composable
private fun SelectableFieldCard(
    icon: ImageVector,
    label: String,
    value: String?,
    placeholder: String,
    onClick: () -> Unit,
    hasError: Boolean,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(CornerRadius.MD))
            .border(
                width = if (hasError) 2.dp else 1.dp,
                color = if (hasError) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.outline.copy(alpha = 0.3f),
                shape = RoundedCornerShape(CornerRadius.MD)
            )
            .clickable { onClick() }
            .padding(Spacing.MD)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (value != null) Primary else MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(Spacing.SM))
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Spacer(modifier = Modifier.height(Spacing.XS))

        Text(
            text = value ?: placeholder,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = if (value != null) FontWeight.Medium else FontWeight.Normal,
            color = if (value != null) MaterialTheme.colorScheme.onBackground else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
            maxLines = 1
        )
    }
}

/**
 * Price hero section with large bold typography.
 */
@Composable
private fun PriceHeroSection(
    priceText: String,
    onPriceChanged: (String) -> Unit,
    error: CreateJobValidationError?
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = stringResource(R.string.job_price),
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(Spacing.MD))

        // Hero price input
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(CornerRadius.LG),
            color = Primary.copy(alpha = 0.08f),
            border = if (error != null) {
                androidx.compose.foundation.BorderStroke(2.dp, MaterialTheme.colorScheme.error)
            } else null
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = Spacing.XL, vertical = Spacing.LG),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                BasicTextField(
                    value = priceText,
                    onValueChange = { newValue ->
                        // Only allow digits
                        if (newValue.all { it.isDigit() }) {
                            onPriceChanged(newValue)
                        }
                    },
                    textStyle = TextStyle(
                        fontSize = 48.sp,
                        fontWeight = FontWeight.Bold,
                        color = Primary,
                        textAlign = TextAlign.Center
                    ),
                    cursorBrush = SolidColor(Primary),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number,
                        imeAction = ImeAction.Next
                    ),
                    singleLine = true,
                    modifier = Modifier.weight(1f, fill = false),
                    decorationBox = { innerTextField ->
                        Box(contentAlignment = Alignment.Center) {
                            if (priceText.isEmpty()) {
                                Text(
                                    text = "0",
                                    style = TextStyle(
                                        fontSize = 48.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Primary.copy(alpha = 0.3f),
                                        textAlign = TextAlign.Center
                                    )
                                )
                            }
                            innerTextField()
                        }
                    }
                )

                Spacer(modifier = Modifier.width(Spacing.SM))

                Text(
                    text = "KM",
                    style = TextStyle(
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Bold,
                        color = Primary
                    )
                )
            }
        }

        if (error != null) {
            Spacer(modifier = Modifier.height(Spacing.XS))
            Text(
                text = error.toErrorString(),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.error
            )
        }
    }
}

/**
 * Description section with taller input.
 */
@Composable
private fun DescriptionSection(
    description: String,
    onDescriptionChanged: (String) -> Unit,
    error: CreateJobValidationError?
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = stringResource(R.string.job_description),
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(Spacing.MD))

        BasicTextField(
            value = description,
            onValueChange = onDescriptionChanged,
            textStyle = TextStyle(
                fontSize = FontSize.MD,
                color = MaterialTheme.colorScheme.onBackground,
                lineHeight = 24.sp
            ),
            cursorBrush = SolidColor(Primary),
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Default),
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp),
            decorationBox = { innerTextField ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .border(
                            width = if (error != null) 2.dp else 1.dp,
                            color = if (error != null) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.outline.copy(alpha = 0.3f),
                            shape = RoundedCornerShape(CornerRadius.MD)
                        )
                        .padding(Spacing.Default)
                ) {
                    if (description.isEmpty()) {
                        Text(
                            text = stringResource(R.string.job_description_placeholder),
                            style = TextStyle(
                                fontSize = FontSize.MD,
                                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f),
                                lineHeight = 24.sp
                            )
                        )
                    }
                    innerTextField()
                }
            }
        )

        if (error != null) {
            Spacer(modifier = Modifier.height(Spacing.XS))
            Text(
                text = error.toErrorString(),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.error
            )
        }
    }
}

@Composable
private fun CreateJobValidationError.toErrorString(): String {
    return stringResource(messageResId)
}
