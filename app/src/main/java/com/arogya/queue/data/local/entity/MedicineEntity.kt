package com.arogya.queue.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "medicines")
data class MedicineEntity(
    @PrimaryKey val id: String,
    val name: String,
    val genericName: String,
    val stock: Int,
    val unit: String,
    val status: String,
    val expiryDate: Long? = null,
    val category: String? = null // ABC/VED
)
