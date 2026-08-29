package com.arogya.queue.data.repository

import com.arogya.queue.core.sync.SyncManager
import com.arogya.queue.data.local.dao.QueueDao
import com.arogya.queue.data.mapper.toDomain
import com.arogya.queue.data.mapper.toEntity
import com.arogya.queue.domain.model.QueueToken
import com.arogya.queue.domain.model.TokenStatus
import com.arogya.queue.domain.repository.QueueRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import javax.inject.Inject

class QueueRepositoryImpl @Inject constructor(
    private val queueDao: QueueDao,
    private val syncManager: SyncManager
) : QueueRepository {

    override fun getQueueForDepartment(department: String): Flow<List<QueueToken>> {
        return queueDao.getQueueByDepartment(department).map { list ->
            list.map { it.toDomain() }
        }
    }

    override suspend fun generateToken(patientId: String, department: String): QueueToken {
        val newToken = QueueToken(
            tokenNumber = "G${(147..999).random()}",
            patientId = patientId,
            department = department,
            position = 1, // Simplified for now
            estimatedWaitMinutes = 15,
            status = TokenStatus.WAITING
        )
        
        queueDao.insertToken(newToken.toEntity())
        
        val payload = Json.encodeToString(newToken)
        syncManager.addEvent("QUEUE_TOKEN", "CREATE", payload)
        
        return newToken
    }

    override suspend fun updateTokenStatus(tokenNumber: String, status: String) {
        // Implementation for local update and sync event
    }
}
