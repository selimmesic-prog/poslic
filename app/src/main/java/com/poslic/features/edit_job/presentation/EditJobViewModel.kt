package com.poslic.features.edit_job.presentation

import com.poslic.R
import com.poslic.core.presentation.BaseViewModel
import com.poslic.features.create_job.domain.model.BiHEntity
import com.poslic.features.create_job.domain.model.BiHLocationSelection
import com.poslic.features.create_job.domain.model.FederationCanton
import com.poslic.features.create_job.domain.model.JobCategory
import com.poslic.features.create_job.domain.model.JobSubcategory
import com.poslic.features.create_job.domain.model.JobTiming
import com.poslic.features.create_job.domain.model.RSRegion
import com.poslic.features.create_job.domain.repository.CreateJobRepository
import com.poslic.features.create_job.presentation.model.CreateJobValidationError
import com.poslic.features.edit_job.presentation.contract.EditJobEffect
import com.poslic.features.edit_job.presentation.contract.EditJobIntent
import com.poslic.features.edit_job.presentation.contract.EditJobState
import java.util.Date

/**
 * ViewModel for Edit Job screen.
 */
class EditJobViewModel(
    private val repository: CreateJobRepository
) : BaseViewModel<EditJobState, EditJobIntent, EditJobEffect>(EditJobState()) {

    override fun onIntent(intent: EditJobIntent) {
        when (intent) {
            is EditJobIntent.LoadJob -> loadJob(intent.jobId)
            is EditJobIntent.OnTitleChanged -> onTitleChanged(intent.title)
            is EditJobIntent.OnDescriptionChanged -> onDescriptionChanged(intent.description)
            is EditJobIntent.OnCategorySelected -> onCategorySelected(intent.category)
            is EditJobIntent.OnSubcategorySelected -> onSubcategorySelected(intent.subcategory)
            is EditJobIntent.OnPriceChanged -> onPriceChanged(intent.price)
            is EditJobIntent.OnEntitySelected -> onEntitySelected(intent.entity)
            is EditJobIntent.OnCantonSelected -> onCantonSelected(intent.canton)
            is EditJobIntent.OnRegionSelected -> onRegionSelected(intent.region)
            is EditJobIntent.OnMunicipalitySelected -> onMunicipalitySelected(intent.municipality)
            is EditJobIntent.OnTimingSelected -> onTimingSelected(intent.timing)
            is EditJobIntent.OnDateSelected -> onDateSelected(intent.date)
            is EditJobIntent.OnStartDateSelected -> onStartDateSelected(intent.date)
            is EditJobIntent.OnEndDateSelected -> onEndDateSelected(intent.date)
            is EditJobIntent.OnRequirementsChanged -> onRequirementsChanged(intent.requirements)
            is EditJobIntent.OnShowCategoryPicker -> setState { copy(showCategoryPicker = true) }
            is EditJobIntent.OnHideCategoryPicker -> setState { copy(showCategoryPicker = false) }
            is EditJobIntent.OnShowLocationPicker -> setState { copy(showLocationPicker = true) }
            is EditJobIntent.OnHideLocationPicker -> setState { copy(showLocationPicker = false) }
            is EditJobIntent.OnShowDatePicker -> setState { copy(showDatePicker = true) }
            is EditJobIntent.OnHideDatePicker -> setState { copy(showDatePicker = false) }
            is EditJobIntent.OnShowStartDatePicker -> setState { copy(showStartDatePicker = true) }
            is EditJobIntent.OnHideStartDatePicker -> setState { copy(showStartDatePicker = false) }
            is EditJobIntent.OnShowEndDatePicker -> setState { copy(showEndDatePicker = true) }
            is EditJobIntent.OnHideEndDatePicker -> setState { copy(showEndDatePicker = false) }
            is EditJobIntent.OnCancelClicked -> setEffect { EditJobEffect.NavigateBack }
            is EditJobIntent.OnSaveClicked -> saveJob()
        }
    }

    private fun loadJob(jobId: String) {
        launch(
            onError = { _ ->
                setState { copy(isLoading = false) }
                setEffect { EditJobEffect.ShowError(R.string.error_load_job) }
                setEffect { EditJobEffect.NavigateBack }
            }
        ) {
            setState { copy(isLoading = true, jobId = jobId) }
            
            val job = repository.getJob(jobId)
            
            if (job == null) {
                setState { copy(isLoading = false) }
                setEffect { EditJobEffect.ShowError(R.string.error_load_job) }
                setEffect { EditJobEffect.NavigateBack }
                return@launch
            }
            
            setState {
                copy(
                    isLoading = false,
                    title = job.title,
                    description = job.description,
                    category = job.category,
                    subcategory = job.subcategory,
                    priceText = job.price.toString(),
                    location = job.location,
                    timing = job.timing,
                    selectedDate = job.selectedDate,
                    startDate = job.startDate,
                    endDate = job.endDate,
                    requirements = job.requirements ?: ""
                )
            }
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
        setState { copy(selectedDate = date, showDatePicker = false, dateError = null) }
    }

    private fun onStartDateSelected(date: Date) {
        setState { copy(startDate = date, showStartDatePicker = false, dateError = null) }
    }

    private fun onEndDateSelected(date: Date) {
        setState { copy(endDate = date, showEndDatePicker = false, dateError = null) }
    }

    private fun onRequirementsChanged(requirements: String) {
        setState { copy(requirements = requirements) }
    }

    private fun saveJob() {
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

        launch(
            onError = { _ ->
                setState { copy(isSaving = false) }
                setEffect { EditJobEffect.ShowError(R.string.error_update_job) }
            }
        ) {
            setState { copy(isSaving = true) }

            repository.updateJob(
                jobId = state.jobId,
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

            setState { copy(isSaving = false) }
            setEffect { EditJobEffect.ShowSuccess(R.string.job_updated) }
            setEffect { EditJobEffect.NavigateBack }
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
            JobTiming.FLEXIBLE -> null
        }
    }
}
