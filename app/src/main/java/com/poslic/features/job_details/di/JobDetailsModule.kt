package com.poslic.features.job_details.di

import com.poslic.features.job_details.data.repository.JobDetailsRepositoryImpl
import com.poslic.features.job_details.domain.repository.JobDetailsRepository
import com.poslic.features.job_details.domain.usecase.ApplyToJobUseCase
import com.poslic.features.job_details.domain.usecase.CheckApplicationStatusUseCase
import com.poslic.features.job_details.domain.usecase.GetAssignedWorkerUseCase
import com.poslic.features.job_details.domain.usecase.GetJobApplicantsUseCase
import com.poslic.features.job_details.domain.usecase.GetJobDetailsUseCase
import com.poslic.features.job_details.presentation.JobDetailsViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

/**
 * Koin DI module for Job Details feature.
 */
val jobDetailsModule = module {
    // Repository
    singleOf(::JobDetailsRepositoryImpl) bind JobDetailsRepository::class

    // Use Cases
    singleOf(::GetJobDetailsUseCase)
    singleOf(::ApplyToJobUseCase)
    singleOf(::CheckApplicationStatusUseCase)
    singleOf(::GetJobApplicantsUseCase)
    singleOf(::GetAssignedWorkerUseCase)

    // ViewModels
    viewModelOf(::JobDetailsViewModel)
}
