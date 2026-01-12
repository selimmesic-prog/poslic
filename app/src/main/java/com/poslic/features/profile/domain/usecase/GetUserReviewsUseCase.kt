package com.poslic.features.profile.domain.usecase

import com.poslic.core.domain.usecase.BaseUseCaseParams
import com.poslic.features.profile.domain.model.Review
import com.poslic.features.profile.domain.model.ReviewRole
import com.poslic.features.profile.domain.repository.ProfileRepository

/**
 * Use case to get reviews for a user.
 * Can filter by role (as client or as tasker).
 */
class GetUserReviewsUseCase(
    private val repository: ProfileRepository
) : BaseUseCaseParams<GetUserReviewsUseCase.Params, List<Review>>() {

    override suspend fun execute(params: Params): List<Review> {
        return repository.getUserReviews(
            userId = params.userId,
            role = params.role
        )
    }

    data class Params(
        val userId: String,
        val role: ReviewRole? = null
    )
}
