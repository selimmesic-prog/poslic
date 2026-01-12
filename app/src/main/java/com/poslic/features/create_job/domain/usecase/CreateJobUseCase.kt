package com.poslic.features.create_job.domain.usecase

import com.poslic.core.domain.usecase.BaseUseCaseParams
import com.poslic.features.create_job.domain.model.BiHLocationSelection
import com.poslic.features.create_job.domain.model.JobCategory
import com.poslic.features.create_job.domain.model.JobSubcategory
import com.poslic.features.create_job.domain.model.JobTiming
import com.poslic.features.create_job.domain.repository.CreateJobRepository
import java.util.Date

/**
 * Use case to create a new job.
 * Returns the ID of the created job.
 */
class CreateJobUseCase(
    private val repository: CreateJobRepository
) : BaseUseCaseParams<CreateJobUseCase.Params, String>() {

    override suspend fun execute(params: Params): String {
        return repository.createJob(
            title = params.title.trim(),
            description = params.description.trim(),
            category = params.category,
            subcategory = params.subcategory,
            price = params.price,
            location = params.location,
            timing = params.timing,
            selectedDate = params.selectedDate,
            startDate = params.startDate,
            endDate = params.endDate,
            requirements = params.requirements?.trim()
        )
    }

    data class Params(
        val title: String,
        val description: String,
        val category: JobCategory,
        val subcategory: JobSubcategory?,
        val price: Int,
        val location: BiHLocationSelection,
        val timing: JobTiming,
        val selectedDate: Date?,
        val startDate: Date?,
        val endDate: Date?,
        val requirements: String?
    )
}
