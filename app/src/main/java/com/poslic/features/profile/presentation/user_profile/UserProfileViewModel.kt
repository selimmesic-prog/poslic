package com.poslic.features.profile.presentation.user_profile

import com.poslic.core.presentation.BaseViewModel
import com.poslic.features.profile.domain.model.ReviewRole
import com.poslic.features.profile.domain.usecase.GetUserProfileUseCase
import com.poslic.features.profile.domain.usecase.GetUserReviewsUseCase
import com.poslic.features.profile.presentation.model.ProfileError
import com.poslic.features.profile.presentation.user_profile.contract.UserProfileEffect
import com.poslic.features.profile.presentation.user_profile.contract.UserProfileIntent
import com.poslic.features.profile.presentation.user_profile.contract.UserProfileState

/**
 * ViewModel for viewing another user's profile.
 */
class UserProfileViewModel(
    private val getUserProfileUseCase: GetUserProfileUseCase,
    private val getUserReviewsUseCase: GetUserReviewsUseCase
) : BaseViewModel<UserProfileState, UserProfileIntent, UserProfileEffect>(UserProfileState()) {

    override fun onIntent(intent: UserProfileIntent) {
        when (intent) {
            is UserProfileIntent.LoadProfile -> loadProfile(intent.userId)
            is UserProfileIntent.OnReviewTabSelected -> onReviewTabSelected(intent.role)
            is UserProfileIntent.OnBackClicked -> setEffect { UserProfileEffect.NavigateBack }
        }
    }

    private fun loadProfile(userId: String) {
        setState { copy(userId = userId) }

        launch(
            onError = { error ->
                setState { copy(isLoading = false) }
                setEffect { UserProfileEffect.ShowError(ProfileError.fromException(error)) }
            }
        ) {
            setState { copy(isLoading = true) }

            val result = getUserProfileUseCase(
                GetUserProfileUseCase.Params(
                    userId = userId,
                    checkContactPrivacy = true
                )
            )

            result.fold(
                onSuccess = { profile ->
                    // Contact is visible if phone is not empty (privacy check passed)
                    val isContactVisible = profile.phone.isNotBlank()
                    setState {
                        copy(
                            profile = profile,
                            isLoading = false,
                            isContactVisible = isContactVisible
                        )
                    }
                    // Load reviews for the current tab
                    loadReviews(userId, currentState.selectedReviewTab)
                },
                onFailure = { error ->
                    setState { copy(isLoading = false) }
                    setEffect { UserProfileEffect.ShowError(ProfileError.fromException(error)) }
                }
            )
        }
    }

    private fun onReviewTabSelected(role: ReviewRole) {
        setState { copy(selectedReviewTab = role) }
        val userId = currentState.userId
        if (userId.isNotBlank()) {
            loadReviews(userId, role)
        }
    }

    private fun loadReviews(userId: String, role: ReviewRole) {
        launch(
            onError = {
                setState { copy(isReviewsLoading = false) }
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
}
