package com.poslic.features.profile.presentation.profile

import com.poslic.core.presentation.BaseViewModel
import com.poslic.features.auth.domain.usecase.LogoutUseCase
import com.poslic.features.profile.domain.model.ReviewRole
import com.poslic.features.profile.domain.usecase.GetCurrentUserProfileUseCase
import com.poslic.features.profile.domain.usecase.GetUserReviewsUseCase
import com.poslic.features.profile.presentation.model.ProfileError
import com.poslic.features.profile.presentation.profile.contract.ProfileEffect
import com.poslic.features.profile.presentation.profile.contract.ProfileIntent
import com.poslic.features.profile.presentation.profile.contract.ProfileState

/**
 * ViewModel for the Profile screen (own profile view).
 */
class ProfileViewModel(
    private val getCurrentUserProfileUseCase: GetCurrentUserProfileUseCase,
    private val getUserReviewsUseCase: GetUserReviewsUseCase,
    private val logoutUseCase: LogoutUseCase
) : BaseViewModel<ProfileState, ProfileIntent, ProfileEffect>(ProfileState()) {

    init {
        loadProfile()
    }

    override fun onIntent(intent: ProfileIntent) {
        when (intent) {
            is ProfileIntent.LoadProfile -> loadProfile()
            is ProfileIntent.OnRefresh -> loadProfile()
            is ProfileIntent.OnReviewTabSelected -> onReviewTabSelected(intent.role)
            is ProfileIntent.OnSeeAllReviewsClicked -> onSeeAllReviewsClicked(intent.role)
            is ProfileIntent.OnEditProfileClicked -> setEffect { ProfileEffect.NavigateToEditProfile }
            is ProfileIntent.OnChangePasswordClicked -> setEffect { ProfileEffect.NavigateToChangePassword }
            is ProfileIntent.OnMyInterestsClicked -> setEffect { ProfileEffect.NavigateToMyInterests }
            is ProfileIntent.OnLogoutClicked -> setState { copy(showLogoutDialog = true) }
            is ProfileIntent.OnLogoutConfirmed -> {
                setState { copy(showLogoutDialog = false) }
                logout()
            }
            is ProfileIntent.OnLogoutDismissed -> setState { copy(showLogoutDialog = false) }
        }
    }

    private fun onSeeAllReviewsClicked(role: ReviewRole) {
        currentState.profile?.let { profile ->
            setEffect { ProfileEffect.NavigateToReviewsList(profile.uid, role) }
        }
    }

    private fun loadProfile() {
        launch(
            onError = { error ->
                setState { copy(isLoading = false) }
                setEffect { ProfileEffect.ShowError(ProfileError.fromException(error)) }
            }
        ) {
            setState { copy(isLoading = true) }

            val result = getCurrentUserProfileUseCase()
            result.fold(
                onSuccess = { profile ->
                    setState { copy(profile = profile, isLoading = false) }
                    // Load reviews for the current tab
                    loadReviews(profile.uid, currentState.selectedReviewTab)
                },
                onFailure = { error ->
                    setState { copy(isLoading = false) }
                    setEffect { ProfileEffect.ShowError(ProfileError.fromException(error)) }
                }
            )
        }
    }

    private fun onReviewTabSelected(role: ReviewRole) {
        setState { copy(selectedReviewTab = role) }
        currentState.profile?.let { profile ->
            loadReviews(profile.uid, role)
        }
    }

    private fun loadReviews(userId: String, role: ReviewRole) {
        launch(
            onError = { error ->
                setState { copy(isReviewsLoading = false) }
                // Don't show error for reviews loading failure
            }
        ) {
            setState { copy(isReviewsLoading = true) }

            val result = getUserReviewsUseCase(
                GetUserReviewsUseCase.Params(
                    userId = userId,
                    role = role
                )
            )

            result.fold(
                onSuccess = { reviews ->
                    setState { copy(reviews = reviews, isReviewsLoading = false) }
                },
                onFailure = {
                    setState { copy(reviews = emptyList(), isReviewsLoading = false) }
                }
            )
        }
    }

    private fun logout() {
        launch(
            onError = { error ->
                setEffect { ProfileEffect.ShowError(ProfileError.fromException(error)) }
            }
        ) {
            logoutUseCase()
            setEffect { ProfileEffect.NavigateToLogin }
        }
    }
}
