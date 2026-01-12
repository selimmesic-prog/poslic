package com.poslic.features.profile.di

import com.poslic.features.profile.data.remote.PhotonService
import com.poslic.features.profile.data.repository.AddressSearchRepositoryImpl
import com.poslic.features.profile.data.repository.ProfileRepositoryImpl
import com.poslic.features.profile.domain.repository.AddressSearchRepository
import com.poslic.features.profile.domain.repository.ProfileRepository
import com.poslic.features.profile.domain.usecase.GetCurrentUserProfileUseCase
import com.poslic.features.profile.domain.usecase.GetFavoriteCategoriesUseCase
import com.poslic.features.profile.domain.usecase.GetFavoriteSubcategoriesUseCase
import com.poslic.features.profile.domain.usecase.GetUserProfileUseCase
import com.poslic.features.profile.domain.usecase.GetUserReviewsUseCase
import com.poslic.features.profile.domain.usecase.SearchAddressesUseCase
import com.poslic.features.profile.domain.usecase.UpdateFavoriteCategoriesUseCase
import com.poslic.features.profile.domain.usecase.UpdateFavoriteSubcategoriesUseCase
import com.poslic.features.profile.domain.usecase.UpdateProfileUseCase
import com.poslic.features.profile.domain.usecase.UploadProfilePhotoUseCase
import com.poslic.features.profile.presentation.profile.ProfileViewModel
import com.poslic.features.profile.presentation.user_profile.UserProfileViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

/**
 * Koin DI module for Profile feature.
 */
val profileModule = module {
    // Services
    singleOf(::PhotonService)

    // Repositories
    singleOf(::ProfileRepositoryImpl) bind ProfileRepository::class
    singleOf(::AddressSearchRepositoryImpl) bind AddressSearchRepository::class

    // Use Cases
    singleOf(::GetCurrentUserProfileUseCase)
    singleOf(::GetUserProfileUseCase)
    singleOf(::UpdateProfileUseCase)
    singleOf(::UploadProfilePhotoUseCase)
    singleOf(::GetUserReviewsUseCase)
    singleOf(::GetFavoriteCategoriesUseCase)
    singleOf(::UpdateFavoriteCategoriesUseCase)
    singleOf(::GetFavoriteSubcategoriesUseCase)
    singleOf(::UpdateFavoriteSubcategoriesUseCase)
    singleOf(::SearchAddressesUseCase)

    // ViewModels
    viewModelOf(::ProfileViewModel)
    viewModelOf(::UserProfileViewModel)
}
