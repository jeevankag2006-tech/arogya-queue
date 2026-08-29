package com.arogya.queue.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "audit_logs")
data class AuditLogEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val userId: String,
    val role: String,
    val action: String,
    val entity: String,
    val entityId: String,
    val previousStatus: String? = null,
    val newStatus: String? = null,
    val hospitalId: String,
    val timestamp: Long = System.currentTimeMillis()
)
