package com.arogya.queue.data.repository

import com.arogya.queue.domain.model.QueueToken
import com.arogya.queue.domain.model.TokenStatus
import com.arogya.queue.domain.repository.QueueRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FakeQueueRepository @Inject constructor() : QueueRepository {
    private val queue = MutableStateFlow<List<QueueToken>>(
        listOf(
            QueueToken("G145", "P001", "General Medicine", 11, 27, TokenStatus.WAITING),
            QueueToken("G146", "P002", "General Medicine", 12, 32, TokenStatus.WAITING)
        )
    )

    override fun getQueueForDepartment(department: String): Flow<List<QueueToken>> {
        return queue.map { list -> list.filter { it.department == department } }
    }

    override suspend fun generateToken(patientId: String, department: String): QueueToken {
        val newToken = QueueToken(
            tokenNumber = "G${(147..999).random()}",
            patientId = patientId,
            department = department,
            position = queue.value.size + 1,
            estimatedWaitMinutes = (queue.value.size + 1) * 5,
            status = TokenStatus.WAITING
        )
        queue.value = queue.value + newToken
        return newToken
    }

    override suspend fun updateTokenStatus(tokenNumber: String, status: String) {
        queue.value = queue.value.map {
            if (it.tokenNumber == tokenNumber) {
                it.copy(status = TokenStatus.valueOf(status))
            } else it
        }
    }
}
