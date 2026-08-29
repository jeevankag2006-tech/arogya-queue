package com.arogya.queue.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "triage_records")
data class TriageEntity(
    @PrimaryKey val id: String,
    val patientId: String,
    val priority: String, // EMERGENCY, URGENT, PRIORITY, ROUTINE
    val reason: String,
    val vitals: String?, // JSON representation
    val createdAt: Long = System.currentTimeMillis()
)
