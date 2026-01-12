package com.poslic.features.messaging.domain.model

import java.util.Date

/**
 * Domain model for a chat message
 */
data class Message(
    val id: String,
    val conversationId: String,
    val senderId: String,
    val type: MessageType,
    val content: String,
    val offerAmount: Double? = null,
    val offerStatus: OfferStatus? = null,
    val createdAt: Date,
    val isRead: Boolean = false,
    val sendingStatus: SendingStatus = SendingStatus.SENT
)

enum class MessageType {
    TEXT,
    OFFER,
    SYSTEM
}

enum class OfferStatus {
    PENDING,
    ACCEPTED,
    DECLINED
}

/**
 * Status of a message being sent
 */
enum class SendingStatus {
    SENDING,  // Message is being sent (show clock icon)
    SENT,     // Message was sent successfully (show checkmark)
    FAILED    // Message failed to send (show red border + retry)
}
