package com.poslic.features.my_jobs.di

import com.poslic.features.my_jobs.data.repository.MyJobsRepositoryImpl
import com.poslic.features.my_jobs.domain.repository.MyJobsRepository
import com.poslic.features.my_jobs.domain.usecase.GetJobApplicantsUseCase
import com.poslic.features.my_jobs.domain.usecase.GetMyApplicationsPaginatedUseCase
import com.poslic.features.my_jobs.domain.usecase.GetMyApplicationsUseCase
import com.poslic.features.my_jobs.domain.usecase.GetMyListingsPaginatedUseCase
import com.poslic.features.my_jobs.domain.usecase.GetMyListingsUseCase
import com.poslic.features.my_jobs.presentation.MyJobsViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

/**
 * Koin DI module for My Jobs feature.
 */
val myJobsModule = module {
    // Repository
    singleOf(::MyJobsRepositoryImpl) bind MyJobsRepository::class

    // Use Cases
    singleOf(::GetMyApplicationsUseCase)
    singleOf(::GetMyListingsUseCase)
    singleOf(::GetJobApplicantsUseCase)
    singleOf(::GetMyApplicationsPaginatedUseCase)
    singleOf(::GetMyListingsPaginatedUseCase)

    // ViewModels
    viewModelOf(::MyJobsViewModel)
}
