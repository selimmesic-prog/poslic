package com.poslic.features.messaging.domain.usecase

import android.util.Log
import com.poslic.core.domain.usecase.BaseUseCaseParams
import com.poslic.features.messaging.domain.repository.MessagingRepository

class AcceptOfferUseCase(
    private val repository: MessagingRepository
) : BaseUseCaseParams<AcceptOfferUseCase.Params, Unit>() {

    companion object {
        private const val TAG = "AcceptOfferUseCase"
    }

    override suspend fun execute(params: Params) {
        Log.d(TAG, "execute: Accepting offer - messageId=${params.messageId}, jobId=${params.jobId}, workerId=${params.workerId}, amount=${params.offerAmount}")
        try {
            repository.acceptOffer(
                messageId = params.messageId,
                conversationId = params.conversationId,
                jobId = params.jobId,
                workerId = params.workerId,
                offerAmount = params.offerAmount
            ).getOrThrow()
            Log.d(TAG, "execute: Offer accepted successfully")
        } catch (e: Exception) {
            Log.e(TAG, "execute: Failed to accept offer", e)
            throw e
        }
    }

    data class Params(
        val messageId: String,
        val conversationId: String,
        val jobId: String,
        val workerId: String,
        val offerAmount: Double
    )
}
