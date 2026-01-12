package com.poslic.core.utils

/**
 * Job status constants
 */
object JobStatus {
    const val OPEN = "open"
    const val ASSIGNED = "assigned"
    const val IN_PROGRESS = "in_progress"
    const val PENDING_COMPLETION = "pending_completion"
    const val COMPLETED = "completed"
    const val PAID = "paid"
}

/**
 * Application status constants
 */
object ApplicationStatus {
    const val PENDING = "pending"
    const val ACCEPTED = "accepted"
    const val REJECTED = "rejected"
    const val WITHDRAWN = "withdrawn"
}

/**
 * Message type constants
 */
object MessageType {
    const val TEXT = "text"
    const val SYSTEM_OFFER = "system_offer"
    const val SYSTEM_ALERT = "system_alert"
}

/**
 * Offer status constants
 */
object OfferStatus {
    const val PENDING = "pending"
    const val ACCEPTED = "accepted"
    const val DECLINED = "declined"
}

/**
 * Review role constants
 */
object ReviewRole {
    const val CLIENT = "client"
    const val TASKER = "tasker"
}

/**
 * Job urgency constants
 */
object JobUrgency {
    const val FLEXIBLE = "flexible"
}