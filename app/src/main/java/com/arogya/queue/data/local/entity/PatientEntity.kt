package com.arogya.queue.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "patients")
data class PatientEntity(
    @PrimaryKey val id: String,
    val name: String,
    val age: Int,
    val gender: String,
    val phone: String,
    val symptoms: String, // Comma-separated or JSON
    val department: String? = null,
    val serverId: String? = null,
    val syncStatus: String = "SYNCED"
)
