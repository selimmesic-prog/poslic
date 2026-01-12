package com.poslic.features.create_job.presentation

import com.poslic.R
import com.poslic.core.presentation.BaseViewModel
import com.poslic.features.create_job.domain.model.BiHEntity
import com.poslic.features.create_job.domain.model.BiHLocationSelection
import com.poslic.features.create_job.domain.model.FederationCanton
import com.poslic.features.create_job.domain.model.JobCategory
import com.poslic.features.create_job.domain.model.JobSubcategory
import com.poslic.features.create_job.domain.model.JobTiming
import com.poslic.features.create_job.domain.model.RSRegion
import com.poslic.features.create_job.domain.usecase.CreateJobUseCase
import java.util.Date
import com.poslic.features.create_job.presentation.contract.CreateJobEffect
import com.poslic.features.create_job.presentation.contract.CreateJobIntent
import com.poslic.features.create_job.presentation.contract.CreateJobState
import com.poslic.features.create_job.presentation.model.CreateJobError
import com.poslic.features.create_job.presentation.model.CreateJobValidationError

/**
 * ViewModel for Create Job screen.
 */
class CreateJobViewModel(
    private val createJobUseCase: CreateJobUseCase
) : BaseViewModel<CreateJobState, CreateJobIntent, CreateJobEffect>(CreateJobState()) {

    override fun onIntent(intent: CreateJobIntent) {
        when (intent) {
            is CreateJobIntent.OnTitleChanged -> onTitleChanged(intent.title)
            is CreateJobIntent.OnDescriptionChanged -> onDescriptionChanged(intent.description)
            is CreateJobIntent.OnCategorySelected -> onCategorySelected(intent.category)
            is CreateJobIntent.OnSubcategorySelected -> onSubcategorySelected(intent.subcategory)
            is CreateJobIntent.OnPriceChanged -> onPriceChanged(intent.price)
            is CreateJobIntent.OnEntitySelected -> onEntitySelected(intent.entity)
            is CreateJobIntent.OnCantonSelected -> onCantonSelected(intent.canton)
            is CreateJobIntent.OnRegionSelected -> onRegionSelected(intent.region)
            is CreateJobIntent.OnMunicipalitySelected -> onMunicipalitySelected(intent.municipality)
            is CreateJobIntent.OnTimingSelected -> onTimingSelected(intent.timing)
            is CreateJobIntent.OnRequirementsChanged -> onRequirementsChanged(intent.requirements)

            // Date selection
            is CreateJobIntent.OnDateSelected -> onDateSelected(intent.date)
            is CreateJobIntent.OnStartDateSelected -> onStartDateSelected(intent.date)
            is CreateJobIntent.OnEndDateSelected -> onEndDateSelected(intent.date)
            is CreateJobIntent.OnShowDatePicker -> setState { copy(showDatePicker = true) }
            is CreateJobIntent.OnHideDatePicker -> setState { copy(showDatePicker = false) }
            is CreateJobIntent.OnShowStartDatePicker -> setState { copy(showStartDatePicker = true) }
            is CreateJobIntent.OnHideStartDatePicker -> setState { copy(showStartDatePicker = false) }
            is CreateJobIntent.OnShowEndDatePicker -> setState { copy(showEndDatePicker = true) }
            is CreateJobIntent.OnHideEndDatePicker -> setState { copy(showEndDatePicker = false) }

            is CreateJobIntent.OnShowCategoryPicker -> setState { copy(showCategoryPicker = true) }
            is CreateJobIntent.OnHideCategoryPicker -> setState { copy(showCategoryPicker = false) }
            is CreateJobIntent.OnShowLocationPicker -> setState { copy(showLocationPicker = true) }
            is CreateJobIntent.OnHideLocationPicker -> setState { copy(showLocationPicker = false) }
            is CreateJobIntent.OnCreateClicked -> createJob()
            is CreateJobIntent.OnBackClicked -> setEffect { CreateJobEffect.NavigateBack }
            is CreateJobIntent.OnFillDummyData -> fillDummyData()
        }
    }

    /**
     * Fills the form with dummy data for debug/testing purposes.
     */
    private fun fillDummyData() {
        setState {
            copy(
                title = "Potrebno čišćenje stana",
                description = "Potrebno je detaljno očistiti stan od 60m2. Stan se nalazi u centru grada.",
                category = JobCategory.CLEANING,
                subcategory = JobSubcategory.HOME_CLEANING,
                priceText = "50",
                location = BiHLocationSelection(
                    entity = BiHEntity.FEDERATION,
                    canton = FederationCanton.SARAJEVO,
                    municipality = "Centar"
                ),
                timing = JobTiming.FLEXIBLE,
                requirements = "Potrebno donijeti vlastitu opremu za čišćenje.",
                // Clear any errors
                titleError = null,
                descriptionError = null,
                categoryError = null,
                priceError = null,
                locationError = null,
                dateError = null
            )
        }
    }

    private fun onTitleChanged(title: String) {
        setState { copy(title = title, titleError = null) }
    }

    private fun onDescriptionChanged(description: String) {
        setState { copy(description = description, descriptionError = null) }
    }

    private fun onCategorySelected(category: JobCategory) {
        setState {
            copy(
                category = category,
                subcategory = null,
                categoryError = null
                // Don't close picker - user will confirm manually
            )
        }
    }

    private fun onSubcategorySelected(subcategory: JobSubcategory?) {
        setState { copy(subcategory = subcategory) }
    }

    private fun onPriceChanged(price: String) {
        // Only allow digits
        val filtered = price.filter { it.isDigit() }
        setState { copy(priceText = filtered, priceError = null) }
    }

    private fun onEntitySelected(entity: BiHEntity) {
        setState {
            copy(
                location = BiHLocationSelection(entity = entity),
                locationError = null
            )
        }
    }

    private fun onCantonSelected(canton: FederationCanton) {
        setState {
            copy(
                location = location.copy(canton = canton, municipality = ""),
                locationError = null
            )
        }
    }

    private fun onRegionSelected(region: RSRegion) {
        setState {
            copy(
                location = location.copy(region = region, municipality = ""),
                locationError = null
            )
        }
    }

    private fun onMunicipalitySelected(municipality: String) {
        setState {
            copy(
                location = location.copy(municipality = municipality),
                locationError = null
                // Don't close picker - user will confirm manually
            )
        }
    }

    private fun onTimingSelected(timing: JobTiming) {
        // Clear dates when timing type changes
        setState {
            copy(
                timing = timing,
                selectedDate = null,
                startDate = null,
                endDate = null,
                dateError = null
            )
        }
    }

    private fun onDateSelected(date: Date) {
        setState {
            copy(
                selectedDate = date,
                dateError = null,
                showDatePicker = false
            )
        }
    }

    private fun onStartDateSelected(date: Date) {
        setState {
            copy(
                startDate = date,
                dateError = null,
                showStartDatePicker = false
            )
        }
    }

    private fun onEndDateSelected(date: Date) {
        setState {
            copy(
                endDate = date,
                dateError = null,
                showEndDatePicker = false
            )
        }
    }

    private fun onRequirementsChanged(requirements: String) {
        setState { copy(requirements = requirements) }
    }

    private fun createJob() {
        val state = currentState

        // Validate
        val titleError = validateTitle(state.title)
        val descriptionError = validateDescription(state.description)
        val categoryError = validateCategory(state.category)
        val priceError = validatePrice(state.priceText)
        val locationError = validateLocation(state.location)
        val dateError = validateDates(state.timing, state.selectedDate, state.startDate, state.endDate)

        val hasErrors = listOf(titleError, descriptionError, categoryError, priceError, locationError, dateError)
            .any { it != null }

        if (hasErrors) {
            setState {
                copy(
                    titleError = titleError,
                    descriptionError = descriptionError,
                    categoryError = categoryError,
                    priceError = priceError,
                    locationError = locationError,
                    dateError = dateError
                )
            }
            return
        }

        // Create job
        launch(
            onError = { error ->
                setState { copy(isLoading = false) }
                setEffect { CreateJobEffect.ShowError(CreateJobError.fromException(error)) }
            }
        ) {
            setState { copy(isLoading = true) }

            val result = createJobUseCase(
                CreateJobUseCase.Params(
                    title = state.title,
                    description = state.description,
                    category = state.category!!,
                    subcategory = state.subcategory,
                    price = state.priceText.toInt(),
                    location = state.location,
                    timing = state.timing,
                    selectedDate = state.selectedDate,
                    startDate = state.startDate,
                    endDate = state.endDate,
                    requirements = state.requirements.takeIf { it.isNotBlank() }
                )
            )

            result.fold(
                onSuccess = { jobId ->
                    setState { CreateJobState() }  // Reset to initial empty state
                    setEffect { CreateJobEffect.ShowSuccess(R.string.job_created_success) }
                    setEffect { CreateJobEffect.NavigateBack }
                },
                onFailure = { error ->
                    setState { copy(isLoading = false) }
                    setEffect { CreateJobEffect.ShowError(CreateJobError.fromException(error)) }
                }
            )
        }
    }

    private fun validateTitle(title: String): CreateJobValidationError? {
        return when {
            title.isBlank() -> CreateJobValidationError.TitleRequired
            title.length < 5 -> CreateJobValidationError.TitleTooShort
            else -> null
        }
    }

    private fun validateDescription(description: String): CreateJobValidationError? {
        return when {
            description.isBlank() -> CreateJobValidationError.DescriptionRequired
            description.length < 20 -> CreateJobValidationError.DescriptionTooShort
            else -> null
        }
    }

    private fun validateCategory(category: JobCategory?): CreateJobValidationError? {
        return if (category == null) CreateJobValidationError.CategoryRequired else null
    }

    private fun validatePrice(priceText: String): CreateJobValidationError? {
        return when {
            priceText.isBlank() -> CreateJobValidationError.PriceRequired
            priceText.toIntOrNull() == null || priceText.toInt() <= 0 -> CreateJobValidationError.PriceInvalid
            else -> null
        }
    }

    private fun validateLocation(location: BiHLocationSelection): CreateJobValidationError? {
        return if (!location.isComplete()) CreateJobValidationError.LocationRequired else null
    }

    private fun validateDates(
        timing: JobTiming,
        selectedDate: Date?,
        startDate: Date?,
        endDate: Date?
    ): CreateJobValidationError? {
        return when (timing) {
            JobTiming.ONE_DAY -> {
                if (selectedDate == null) CreateJobValidationError.DateRequired else null
            }
            JobTiming.PERIOD -> {
                when {
                    startDate == null -> CreateJobValidationError.StartDateRequired
                    endDate == null -> CreateJobValidationError.EndDateRequired
                    endDate.before(startDate) -> CreateJobValidationError.EndDateBeforeStart
                    else -> null
                }
            }
            JobTiming.FLEXIBLE -> null // No date validation needed for flexible
        }
    }
}
