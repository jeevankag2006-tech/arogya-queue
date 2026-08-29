package com.arogya.queue.domain.repository

import com.arogya.queue.domain.model.Medicine
import kotlinx.coroutines.flow.Flow

interface PharmacyRepository {
    fun getInventory(): Flow<List<Medicine>>
    suspend fun dispenseMedicine(medicineId: String, quantity: Int)
}
