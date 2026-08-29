package com.arogya.queue.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "sync_events")
data class SyncEventEntity(
    @PrimaryKey(autoGenerate = true) val localId: Long = 0,
    val serverId: String? = null,
    val entityType: String,
    val operation: String, // CREATE, UPDATE, DELETE
    val payload: String, // JSON payload
    val createdAt: Long = System.currentTimeMillis(),
    val syncStatus: String = "PENDING", // PENDING, SYNCED, FAILED
    val retryCount: Int = 0,
    val lastAttemptAt: Long? = null
)
