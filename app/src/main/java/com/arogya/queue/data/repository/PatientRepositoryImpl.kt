package com.arogya.queue.data.repository

import com.arogya.queue.core.sync.SyncManager
import com.arogya.queue.data.local.dao.PatientDao
import com.arogya.queue.data.mapper.toDomain
import com.arogya.queue.data.mapper.toEntity
import com.arogya.queue.domain.model.Patient
import com.arogya.queue.domain.repository.PatientRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import javax.inject.Inject

class PatientRepositoryImpl @Inject constructor(
    private val patientDao: PatientDao,
    private val syncManager: SyncManager
) : PatientRepository {

    override fun getAllPatients(): Flow<List<Patient>> {
        return patientDao.getAllPatients().map { list ->
            list.map { it.toDomain() }
        }
    }

    override suspend fun registerPatient(patient: Patient): Boolean {
        val entity = patient.toEntity()
        patientDao.insertPatient(entity)
        
        val payload = Json.encodeToString(patient)
        syncManager.addEvent("PATIENT", "CREATE", payload)
        
        return true
    }
}
