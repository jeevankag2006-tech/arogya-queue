package com.arogya.queue.domain.repository

import com.arogya.queue.domain.model.Bed
import kotlinx.coroutines.flow.Flow

interface BedRepository {
    fun getAllBeds(): Flow<List<Bed>>
    suspend fun updateBedStatus(bedId: String, status: String)
}
