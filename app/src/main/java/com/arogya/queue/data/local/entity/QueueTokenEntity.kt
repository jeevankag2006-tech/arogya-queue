package com.arogya.queue.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "queue_tokens")
data class QueueTokenEntity(
    @PrimaryKey val tokenNumber: String,
    val patientId: String,
    val department: String,
    val position: Int,
    val estimatedWaitMinutes: Int,
    val status: String,
    val createdAt: Long = System.currentTimeMillis()
)
