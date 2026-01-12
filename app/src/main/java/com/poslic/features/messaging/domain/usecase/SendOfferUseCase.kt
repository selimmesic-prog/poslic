package com.poslic.features.messaging.domain.usecase

import android.util.Log
import com.poslic.core.domain.usecase.BaseUseCaseParams
import com.poslic.features.messaging.domain.model.Message
import com.poslic.features.messaging.domain.repository.MessagingRepository

class SendOfferUseCase(
    private val repository: MessagingRepository
) : BaseUseCaseParams<SendOfferUseCase.Params, Message>() {

    companion object {
        private const val TAG = "SendOfferUseCase"
    }

    override suspend fun execute(params: Params): Message {
        Log.d(TAG, "execute: Sending offer - conversationId=${params.conversationId}, senderId=${params.senderId}, amount=${params.amount}")
        return try {
            val result = repository.sendOffer(
                conversationId = params.conversationId,
                senderId = params.senderId,
                amount = params.amount
            )
            val message = result.getOrThrow()
            Log.d(TAG, "execute: Offer sent successfully, messageId=${message.id}")
            message
        } catch (e: Exception) {
            Log.e(TAG, "execute: Failed to send offer", e)
            throw e
        }
    }

    data class Params(
        val conversationId: String,
        val senderId: String,
        val amount: Double
    )
}
