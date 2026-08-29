package com.arogya.queue.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "patient_journey")
data class PatientJourneyEntity(
    @PrimaryKey val id: String,
    val patientId: String,
    val stepName: String,
    val status: String, // COMPLETED, IN_PROGRESS, UPCOMING
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "admissions")
data class AdmissionEntity(
    @PrimaryKey val id: String,
    val patientId: String,
    val bedId: String,
    val admittedAt: Long = System.currentTimeMillis(),
    val reason: String
)

@Entity(tableName = "discharges")
data class DischargeEntity(
    @PrimaryKey val id: String,
    val admissionId: String,
    val dischargedAt: Long = System.currentTimeMillis(),
    val summary: String
)
