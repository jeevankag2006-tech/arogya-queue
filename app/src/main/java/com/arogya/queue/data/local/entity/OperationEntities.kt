package com.arogya.queue.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "prescriptions")
data class PrescriptionEntity(
    @PrimaryKey val id: String,
    val patientId: String,
    val doctorId: String,
    val medicines: String, // JSON array of items
    val createdAt: Long = System.currentTimeMillis(),
    val status: String = "PENDING"
)

@Entity(tableName = "lab_orders")
data class LabOrderEntity(
    @PrimaryKey val id: String,
    val patientId: String,
    val testType: String,
    val status: String,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "referrals")
data class ReferralEntity(
    @PrimaryKey val id: String,
    val patientId: String,
    val fromHospitalId: String,
    val toHospitalId: String,
    val specialty: String,
    val status: String,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "alerts")
data class AlertEntity(
    @PrimaryKey val id: String,
    val type: String, // CRITICAL, WARNING, INFO
    val message: String,
    val createdAt: Long = System.currentTimeMillis(),
    val isRead: Boolean = false
)
