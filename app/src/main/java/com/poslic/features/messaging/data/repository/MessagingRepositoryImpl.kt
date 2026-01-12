package com.poslic.features.messaging.data.repository

import android.util.Log
import com.poslic.features.messaging.domain.model.Conversation
import com.poslic.features.messaging.domain.model.Message
import com.poslic.features.messaging.domain.model.MessageType
import com.poslic.features.messaging.domain.model.OfferStatus
import com.poslic.features.messaging.domain.repository.MessagingRepository
import com.poslic.features.profile.data.remote.dto.UserProfileDto
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.postgrest.query.Order
import io.github.jan.supabase.realtime.PostgresAction
import io.github.jan.supabase.realtime.Realtime
import io.github.jan.supabase.realtime.channel
import io.github.jan.supabase.realtime.postgresChangeFlow
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.datetime.Instant
import kotlinx.datetime.toJavaInstant
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import kotlinx.serialization.json.put
import java.util.Date
import java.util.UUID

/**
 * Supabase implementation of MessagingRepository.
 */
class MessagingRepositoryImpl(
    private val postgrest: Postgrest,
    private val auth: Auth,
    private val realtime: Realtime
) : MessagingRepository {

    companion object {
        private const val TAG = "MessagingRepository"
    }

    override fun getConversations(userId: String, archived: Boolean, limit: Int): Flow<List<Conversation>> = flow {
        Log.d(TAG, "Loading conversations for user: $userId, archived: $archived")

        // Initial fetch
        val conversations = fetchConversations(userId, archived, limit)
        emit(conversations)

        // Subscribe to realtime changes
        val channel = realtime.channel("conversations-$userId-$archived")

        channel.subscribe()
        Log.d(TAG, "Subscribed to realtime conversations for user: $userId, archived: $archived")

        channel.postgresChangeFlow<PostgresAction>(schema = "public") {
            table = "conversations"
        }.collect { action ->
            Log.d(TAG, "Realtime conversation action received: $action")
            when (action) {
                is PostgresAction.Insert, is PostgresAction.Update, is PostgresAction.Delete -> {
                    val updatedConversations = fetchConversations(userId, archived, limit)
                    emit(updatedConversations)
                }
                else -> {}
            }
        }
    }

    private suspend fun fetchConversations(userId: String, archived: Boolean, limit: Int): List<Conversation> {
        val dtos = postgrest.from("conversations")
            .select {
                filter {
                    contains("participant_ids", listOf(userId))
                    eq("is_archived", archived)
                }
                order("last_message_at", Order.DESCENDING)
                limit(limit.toLong())
            }
            .decodeList<ConversationDto>()

        val conversations = dtos.mapNotNull { dto ->
            val otherUserId = dto.participantIds.firstOrNull { it != userId } ?: return@mapNotNull null
            val otherUserInfo = dto.participantInfo?.get(otherUserId)?.jsonObject

            Conversation(
                id = dto.id,
                jobId = dto.jobId,
                jobTitle = dto.jobTitle ?: "",
                participantIds = dto.participantIds,
                otherUserId = otherUserId,
                otherUserName = otherUserInfo?.get("name")?.jsonPrimitive?.content ?: "Korisnik",
                otherUserPhotoUrl = otherUserInfo?.get("photo_url")?.jsonPrimitive?.content?.takeIf { it.isNotEmpty() },
                lastMessage = dto.lastMessage,
                lastMessageAt = dto.lastMessageAt?.let { Date.from(it.toJavaInstant()) },
                unreadCount = 0,
                isArchived = dto.isArchived,
                createdAt = dto.createdAt?.let { Date.from(it.toJavaInstant()) } ?: Date()
            )
        }

        // Fetch missing user info for conversations with missing name or photo
        return conversations.map { conversation ->
            if (conversation.otherUserName == "Korisnik" || conversation.otherUserPhotoUrl == null) {
                try {
                    val user = postgrest.from("users")
                        .select {
                            filter { eq("id", conversation.otherUserId) }
                        }
                        .decodeList<UserProfileDto>()
                        .firstOrNull()

                    val name = if (conversation.otherUserName == "Korisnik") {
                        user?.displayName?.ifEmpty { "Korisnik" } ?: "Korisnik"
                    } else {
                        conversation.otherUserName
                    }
                    val photoUrl = user?.photoUrl?.takeIf { it.isNotEmpty() }

                    conversation.copy(
                        otherUserName = name,
                        otherUserPhotoUrl = photoUrl ?: conversation.otherUserPhotoUrl
                    )
                } catch (e: Exception) {
                    Log.e(TAG, "Failed to fetch user info for ${conversation.otherUserId}", e)
                    conversation
                }
            } else {
                conversation
            }
        }
    }

    override suspend fun getOrCreateConversation(
        jobId: String,
        jobTitle: String,
        currentUserId: String,
        otherUserId: String,
        otherUserName: String,
        otherUserPhotoUrl: String?
    ): Result<Conversation> = runCatching {
        Log.d(TAG, "getOrCreateConversation: START - jobId=$jobId, currentUserId=$currentUserId, otherUserId=$otherUserId")

        // Check if conversation already exists
        val existingConversations = postgrest.from("conversations")
            .select {
                filter {
                    eq("job_id", jobId)
                    contains("participant_ids", listOf(currentUserId))
                }
            }
            .decodeList<ConversationDto>()

        val existingDto = existingConversations.firstOrNull { dto ->
            dto.participantIds.contains(otherUserId)
        }

        if (existingDto != null) {
            Log.d(TAG, "getOrCreateConversation: Using existing conversation id=${existingDto.id}")
            val otherUserInfo = existingDto.participantInfo?.get(otherUserId)?.jsonObject

            return@runCatching Conversation(
                id = existingDto.id,
                jobId = existingDto.jobId,
                jobTitle = existingDto.jobTitle ?: "",
                participantIds = existingDto.participantIds,
                otherUserId = otherUserId,
                otherUserName = otherUserInfo?.get("name")?.jsonPrimitive?.content ?: otherUserName,
                otherUserPhotoUrl = otherUserInfo?.get("photo_url")?.jsonPrimitive?.content,
                lastMessage = existingDto.lastMessage,
                lastMessageAt = existingDto.lastMessageAt?.let { Date.from(it.toJavaInstant()) },
                unreadCount = 0,
                isArchived = existingDto.isArchived,
                createdAt = existingDto.createdAt?.let { Date.from(it.toJavaInstant()) } ?: Date()
            )
        }

        // Fetch current user's info
        val currentUser = postgrest.from("users")
            .select {
                filter { eq("id", currentUserId) }
            }
            .decodeList<UserProfileDto>()
            .firstOrNull()

        val currentUserName = currentUser?.displayName?.ifEmpty { "Korisnik" } ?: "Korisnik"
        val currentUserPhotoUrl = currentUser?.photoUrl

        // Create new conversation
        val conversationId = UUID.randomUUID().toString()
        val now = Date()

        val participantInfo = buildJsonObject {
            put(otherUserId, buildJsonObject {
                put("name", otherUserName)
                put("photo_url", otherUserPhotoUrl)
            })
            put(currentUserId, buildJsonObject {
                put("name", currentUserName)
                put("photo_url", currentUserPhotoUrl)
            })
        }

        val insertDto = ConversationInsertDto(
            id = conversationId,
            jobId = jobId,
            jobTitle = jobTitle,
            participantIds = listOf(currentUserId, otherUserId),
            participantInfo = participantInfo,
            lastMessage = null,
            isArchived = false
        )

        postgrest.from("conversations").insert(insertDto)
        Log.d(TAG, "getOrCreateConversation: Conversation created: $conversationId")

        Conversation(
            id = conversationId,
            jobId = jobId,
            jobTitle = jobTitle,
            participantIds = listOf(currentUserId, otherUserId),
            otherUserId = otherUserId,
            otherUserName = otherUserName,
            otherUserPhotoUrl = otherUserPhotoUrl,
            lastMessage = null,
            lastMessageAt = now,
            unreadCount = 0,
            isArchived = false,
            createdAt = now
        )
    }

    override fun getMessages(conversationId: String): Flow<List<Message>> = flow {
        Log.d(TAG, "Loading messages for conversation: $conversationId")

        // Initial fetch
        val messages = fetchMessages(conversationId)
        emit(messages)

        // Subscribe to realtime changes
        val channel = realtime.channel("messages-$conversationId")

        channel.subscribe()
        Log.d(TAG, "Subscribed to realtime messages for conversation: $conversationId")

        channel.postgresChangeFlow<PostgresAction>(schema = "public") {
            table = "messages"
        }.collect { action ->
            Log.d(TAG, "Realtime message action received: $action")
            when (action) {
                is PostgresAction.Insert, is PostgresAction.Update, is PostgresAction.Delete -> {
                    val updatedMessages = fetchMessages(conversationId)
                    emit(updatedMessages)
                }
                else -> {}
            }
        }
    }

    private suspend fun fetchMessages(conversationId: String): List<Message> {
        val dtos = postgrest.from("messages")
            .select {
                filter { eq("conversation_id", conversationId) }
                order("created_at", Order.ASCENDING)
            }
            .decodeList<MessageDto>()

        return dtos.map { it.toDomain() }
    }

    override suspend fun sendOffer(
        conversationId: String,
        senderId: String,
        amount: Double
    ): Result<Message> = runCatching {
        val messageId = UUID.randomUUID().toString()
        val now = Date()
        val content = "Ponuda: ${"%.2f".format(amount)} KM"

        val messageInsert = MessageInsertDto(
            id = messageId,
            conversationId = conversationId,
            senderId = senderId,
            type = "OFFER",
            content = content,
            offerAmount = amount,
            offerStatus = "pending",
            isRead = false
        )

        postgrest.from("messages").insert(messageInsert)

        // Update conversation's last message
        postgrest.from("conversations")
            .update(
                ConversationLastMessageUpdateDto(
                    lastMessage = content,
                    lastMessageAt = kotlinx.datetime.Clock.System.now().toString()
                )
            ) {
                filter { eq("id", conversationId) }
            }

        Log.d(TAG, "Offer sent: $amount in conversation: $conversationId")

        Message(
            id = messageId,
            conversationId = conversationId,
            senderId = senderId,
            type = MessageType.OFFER,
            content = content,
            offerAmount = amount,
            offerStatus = OfferStatus.PENDING,
            createdAt = now,
            isRead = false
        )
    }

    override suspend fun acceptOffer(
        messageId: String,
        conversationId: String,
        jobId: String,
        workerId: String,
        offerAmount: Double
    ): Result<Unit> = runCatching {
        // 1. Update offer status to accepted
        postgrest.from("messages")
            .update(OfferStatusUpdateDto(offerStatus = "accepted")) {
                filter { eq("id", messageId) }
            }

        Log.d(TAG, "Offer accepted: $messageId")

        // 2. Update job status to IN_PROGRESS and assign worker
        postgrest.from("jobs")
            .update(
                JobAssignWorkerUpdateDto(
                    status = "in_progress",
                    assignedTo = workerId,
                    agreedPrice = offerAmount.toInt()
                )
            ) {
                filter { eq("id", jobId) }
            }

        Log.d(TAG, "Job $jobId updated to in_progress, assigned to $workerId")

        // 3. Accept the worker's application
        val existingApplication = postgrest.from("applications")
            .select {
                filter {
                    eq("job_id", jobId)
                    eq("applicant_id", workerId)
                }
            }
            .decodeList<ApplicationDto>()

        if (existingApplication.isNotEmpty()) {
            val appId = existingApplication.first().id
            postgrest.from("applications")
                .update(ApplicationStatusUpdateDto(status = "accepted")) {
                    filter { eq("id", appId) }
                }
            Log.d(TAG, "Application $appId accepted")
        } else {
            // Create an application if it doesn't exist
            postgrest.from("applications").insert(
                ApplicationInsertDto(
                    applicantId = workerId,
                    jobId = jobId,
                    status = "accepted"
                )
            )
            Log.d(TAG, "Created and accepted new application for worker $workerId on job $jobId")
        }

        // 4. Reject all other pending applicants for this job
        val otherApplications = postgrest.from("applications")
            .select {
                filter {
                    eq("job_id", jobId)
                    eq("status", "pending")
                    neq("applicant_id", workerId)
                }
            }
            .decodeList<ApplicationDto>()

        otherApplications.forEach { app ->
            postgrest.from("applications")
                .update(ApplicationStatusUpdateDto(status = "rejected")) {
                    filter { eq("id", app.id) }
                }
        }

        Log.d(TAG, "Rejected ${otherApplications.size} other applicants for job $jobId")
    }

    override suspend fun archiveConversation(conversationId: String): Result<Unit> = runCatching {
        postgrest.from("conversations")
            .update(ArchivedUpdateDto(isArchived = true)) {
                filter { eq("id", conversationId) }
            }
    }

    override suspend fun markJobAsCompleted(jobId: String, conversationId: String): Result<Unit> = runCatching {
        // 1. Update job status to COMPLETED
        postgrest.from("jobs")
            .update(JobStatusUpdateDto(status = "completed")) {
                filter { eq("id", jobId) }
            }

        Log.d(TAG, "Job completed: $jobId")

        // 2. Archive the conversation
        postgrest.from("conversations")
            .update(ArchivedUpdateDto(isArchived = true)) {
                filter { eq("id", conversationId) }
            }

        Log.d(TAG, "Conversation archived: $conversationId")
    }

    override suspend fun getJobStatus(jobId: String): Result<String> = runCatching {
        val job = postgrest.from("jobs")
            .select {
                filter { eq("id", jobId) }
            }
            .decodeList<JobDto>()
            .firstOrNull()

        job?.status ?: "open"
    }
}

// DTOs

@Serializable
data class ConversationDto(
    val id: String,
    @SerialName("job_id")
    val jobId: String,
    @SerialName("job_title")
    val jobTitle: String? = null,
    @SerialName("participant_ids")
    val participantIds: List<String>,
    @SerialName("participant_info")
    val participantInfo: JsonObject? = null,
    @SerialName("last_message")
    val lastMessage: String? = null,
    @SerialName("last_message_at")
    val lastMessageAt: Instant? = null,
    @SerialName("is_archived")
    val isArchived: Boolean = false,
    @SerialName("created_at")
    val createdAt: Instant? = null
)

@Serializable
data class ConversationInsertDto(
    val id: String,
    @SerialName("job_id")
    val jobId: String,
    @SerialName("job_title")
    val jobTitle: String,
    @SerialName("participant_ids")
    val participantIds: List<String>,
    @SerialName("participant_info")
    val participantInfo: JsonObject? = null,
    @SerialName("last_message")
    val lastMessage: String? = null,
    @SerialName("is_archived")
    val isArchived: Boolean = false
)

@Serializable
data class MessageDto(
    val id: String,
    @SerialName("conversation_id")
    val conversationId: String,
    @SerialName("sender_id")
    val senderId: String,
    val type: String = "TEXT",
    val content: String? = null,
    @SerialName("offer_amount")
    val offerAmount: Double? = null,
    @SerialName("offer_status")
    val offerStatus: String? = null,
    @SerialName("is_read")
    val isRead: Boolean = false,
    @SerialName("created_at")
    val createdAt: Instant? = null
) {
    fun toDomain(): Message {
        val messageType = when (type.uppercase()) {
            "TEXT" -> MessageType.TEXT
            "OFFER" -> MessageType.OFFER
            "SYSTEM" -> MessageType.SYSTEM
            else -> MessageType.TEXT
        }

        val status = when (offerStatus?.lowercase()) {
            "pending" -> OfferStatus.PENDING
            "accepted" -> OfferStatus.ACCEPTED
            "declined" -> OfferStatus.DECLINED
            else -> null
        }

        return Message(
            id = id,
            conversationId = conversationId,
            senderId = senderId,
            type = messageType,
            content = content ?: "",
            offerAmount = offerAmount,
            offerStatus = status,
            createdAt = createdAt?.let { Date.from(it.toJavaInstant()) } ?: Date(),
            isRead = isRead
        )
    }
}

@Serializable
data class MessageInsertDto(
    val id: String,
    @SerialName("conversation_id")
    val conversationId: String,
    @SerialName("sender_id")
    val senderId: String,
    val type: String = "TEXT",
    val content: String? = null,
    @SerialName("offer_amount")
    val offerAmount: Double? = null,
    @SerialName("offer_status")
    val offerStatus: String? = null,
    @SerialName("is_read")
    val isRead: Boolean = false
)

@Serializable
private data class JobDto(
    val id: String,
    val title: String,
    val status: String = "open",
    @SerialName("client_id")
    val clientId: String
)

@Serializable
private data class ApplicationDto(
    val id: String,
    @SerialName("applicant_id")
    val applicantId: String,
    @SerialName("job_id")
    val jobId: String,
    val status: String = "pending"
)

@Serializable
private data class ApplicationStatusUpdateDto(
    val status: String
)

@Serializable
private data class ApplicationInsertDto(
    @SerialName("applicant_id")
    val applicantId: String,
    @SerialName("job_id")
    val jobId: String,
    val status: String
)

@Serializable
private data class OfferStatusUpdateDto(
    @SerialName("offer_status")
    val offerStatus: String
)

@Serializable
private data class ArchivedUpdateDto(
    @SerialName("is_archived")
    val isArchived: Boolean
)

@Serializable
private data class JobStatusUpdateDto(
    val status: String
)

@Serializable
private data class JobAssignWorkerUpdateDto(
    val status: String,
    @SerialName("assigned_to")
    val assignedTo: String,
    @SerialName("agreed_price")
    val agreedPrice: Int
)

@Serializable
private data class ConversationLastMessageUpdateDto(
    @SerialName("last_message")
    val lastMessage: String,
    @SerialName("last_message_at")
    val lastMessageAt: String
)
