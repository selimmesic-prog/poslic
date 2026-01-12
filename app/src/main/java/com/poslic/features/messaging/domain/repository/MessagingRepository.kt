package com.poslic.features.messaging.domain.repository

import com.poslic.features.messaging.domain.model.Conversation
import com.poslic.features.messaging.domain.model.Message
import kotlinx.coroutines.flow.Flow

interface MessagingRepository {

    /**
     * Get conversations for the current user (real-time listener)
     */
    fun getConversations(userId: String, archived: Boolean, limit: Int = 100): Flow<List<Conversation>>

    /**
     * Get or create a conversation for a job between two users
     */
    suspend fun getOrCreateConversation(
        jobId: String,
        jobTitle: String,
        currentUserId: String,
        otherUserId: String,
        otherUserName: String,
        otherUserPhotoUrl: String?
    ): Result<Conversation>

    /**
     * Get messages for a conversation as a real-time flow
     */
    fun getMessages(conversationId: String): Flow<List<Message>>

    /**
     * Send an offer message (employer to worker)
     */
    suspend fun sendOffer(
        conversationId: String,
        senderId: String,
        amount: Double
    ): Result<Message>

    /**
     * Accept an offer - updates job status, assigns worker, rejects other applicants
     */
    suspend fun acceptOffer(
        messageId: String,
        conversationId: String,
        jobId: String,
        workerId: String,
        offerAmount: Double
    ): Result<Unit>

    /**
     * Archive a conversation
     */
    suspend fun archiveConversation(conversationId: String): Result<Unit>

    /**
     * Mark job as completed and archive conversation
     */
    suspend fun markJobAsCompleted(jobId: String, conversationId: String): Result<Unit>

    /**
     * Get job status for a conversation
     */
    suspend fun getJobStatus(jobId: String): Result<String>
}
