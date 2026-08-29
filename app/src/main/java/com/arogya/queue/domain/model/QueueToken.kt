package com.arogya.queue.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class QueueToken(
    val tokenNumber: String,
    val patientId: String,
    val department: String,
    val position: Int,
    val estimatedWaitMinutes: Int,
    val status: TokenStatus
)

@Serializable
enum class TokenStatus {
    WAITING, CALLED, IN_PROGRESS, COMPLETED, CANCELLED
}
