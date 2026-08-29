package com.arogya.queue.domain.repository

import com.arogya.queue.domain.model.Patient

import kotlinx.coroutines.flow.Flow

interface PatientRepository {
    fun getAllPatients(): Flow<List<Patient>>
    suspend fun registerPatient(patient: Patient): Boolean
}
