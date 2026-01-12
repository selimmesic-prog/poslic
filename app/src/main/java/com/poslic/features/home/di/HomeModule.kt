package com.poslic.features.home.di

import com.poslic.features.home.data.repository.HomeRepositoryImpl
import com.poslic.features.home.domain.repository.HomeRepository
import com.poslic.features.home.domain.usecase.GetAvailableJobsUseCase
import com.poslic.features.home.domain.usecase.RecordSwipeUseCase
import com.poslic.features.home.domain.usecase.ResetSkippedJobsUseCase
import com.poslic.features.home.presentation.HomeViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

/**
 * Koin DI module for Home feature.
 */
val homeModule = module {
    // Repository
    singleOf(::HomeRepositoryImpl) bind HomeRepository::class

    // Use Cases
    singleOf(::GetAvailableJobsUseCase)
    singleOf(::RecordSwipeUseCase)
    singleOf(::ResetSkippedJobsUseCase)

    // ViewModels
    viewModelOf(::HomeViewModel)
}
