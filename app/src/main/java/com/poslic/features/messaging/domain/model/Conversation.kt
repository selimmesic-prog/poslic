package com.poslic.features.messaging.domain.model

import java.util.Date

/**
 * Domain model for a conversation between two users about a job
 */
data class Conversation(
    val id: String,
    val jobId: String,
    val jobTitle: String,
    val participantIds: List<String>,
    val otherUserId: String,
    val otherUserName: String,
    val otherUserPhotoUrl: String?,
    val lastMessage: String?,
    val lastMessageAt: Date?,
    val unreadCount: Int = 0,
    val isArchived: Boolean = false,
    val createdAt: Date
)
