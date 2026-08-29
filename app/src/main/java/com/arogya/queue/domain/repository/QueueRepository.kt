package com.arogya.queue.domain.repository

import com.arogya.queue.domain.model.QueueToken
import kotlinx.coroutines.flow.Flow

interface QueueRepository {
    fun getQueueForDepartment(department: String): Flow<List<QueueToken>>
    suspend fun generateToken(patientId: String, department: String): QueueToken
    suspend fun updateTokenStatus(tokenNumber: String, status: String)
}
