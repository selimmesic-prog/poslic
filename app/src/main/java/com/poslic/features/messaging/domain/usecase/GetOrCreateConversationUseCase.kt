package com.poslic.features.messaging.domain.usecase

import android.util.Log
import com.poslic.core.domain.usecase.BaseUseCaseParams
import com.poslic.features.messaging.domain.model.Conversation
import com.poslic.features.messaging.domain.repository.MessagingRepository

class GetOrCreateConversationUseCase(
    private val repository: MessagingRepository
) : BaseUseCaseParams<GetOrCreateConversationUseCase.Params, Conversation>() {

    companion object {
        private const val TAG = "GetOrCreateConversationUseCase"
    }

    override suspend fun execute(params: Params): Conversation {
        Log.d(TAG, "execute called with params: jobId=${params.jobId}, currentUserId=${params.currentUserId}, otherUserId=${params.otherUserId}, otherUserName=${params.otherUserName}")
        return try {
            val result = repository.getOrCreateConversation(
                jobId = params.jobId,
                jobTitle = params.jobTitle,
                currentUserId = params.currentUserId,
                otherUserId = params.otherUserId,
                otherUserName = params.otherUserName,
                otherUserPhotoUrl = params.otherUserPhotoUrl
            )
            Log.d(TAG, "repository.getOrCreateConversation returned: isSuccess=${result.isSuccess}, isFailure=${result.isFailure}")
            if (result.isFailure) {
                Log.e(TAG, "repository returned failure: ${result.exceptionOrNull()?.message}", result.exceptionOrNull())
            }
            val conversation = result.getOrThrow()
            Log.d(TAG, "execute success: conversationId=${conversation.id}")
            conversation
        } catch (e: Exception) {
            Log.e(TAG, "execute caught exception: ${e.message}", e)
            throw e
        }
    }

    data class Params(
        val jobId: String,
        val jobTitle: String,
        val currentUserId: String,
        val otherUserId: String,
        val otherUserName: String,
        val otherUserPhotoUrl: String?
    )
}
