package com.poslic.features.messaging.domain.usecase

import com.poslic.core.domain.usecase.BaseUseCaseParams
import com.poslic.features.messaging.domain.repository.MessagingRepository

class MarkJobAsCompletedUseCase(
    private val repository: MessagingRepository
) : BaseUseCaseParams<MarkJobAsCompletedUseCase.Params, Unit>() {

    override suspend fun execute(params: Params) {
        repository.markJobAsCompleted(
            jobId = params.jobId,
            conversationId = params.conversationId
        ).getOrThrow()
    }

    data class Params(
        val jobId: String,
        val conversationId: String
    )
}
