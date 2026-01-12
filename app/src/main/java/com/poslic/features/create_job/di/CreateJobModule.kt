package com.poslic.features.create_job.di

import com.poslic.features.create_job.data.repository.CreateJobRepositoryImpl
import com.poslic.features.create_job.domain.repository.CreateJobRepository
import com.poslic.features.create_job.domain.usecase.CreateJobUseCase
import com.poslic.features.create_job.presentation.CreateJobViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

/**
 * Koin DI module for Create Job feature.
 */
val createJobModule = module {
    // Repository
    singleOf(::CreateJobRepositoryImpl) bind CreateJobRepository::class

    // Use Cases
    singleOf(::CreateJobUseCase)

    // ViewModels
    viewModelOf(::CreateJobViewModel)
}
