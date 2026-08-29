package com.arogya.queue.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "beds")
data class BedEntity(
    @PrimaryKey val id: String,
    val category: String,
    val status: String,
    val roomNumber: String,
    val hasVentilator: Boolean
)
