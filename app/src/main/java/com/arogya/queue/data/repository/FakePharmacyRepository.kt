package com.arogya.queue.data.repository

import com.arogya.queue.domain.model.InventoryStatus
import com.arogya.queue.domain.model.Medicine
import com.arogya.queue.domain.repository.PharmacyRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FakePharmacyRepository @Inject constructor() : PharmacyRepository {
    private val inventory = MutableStateFlow(
        listOf(
            Medicine("M001", "Paracetamol", "Acetaminophen", 18000, "units", InventoryStatus.NORMAL),
            Medicine("M002", "Amoxicillin", "Amoxicillin", 50, "vials", InventoryStatus.CRITICAL),
            Medicine("M003", "Cetirizine", "Cetirizine", 400, "tablets", InventoryStatus.LOW)
        )
    )

    override fun getInventory(): Flow<List<Medicine>> = inventory

    override suspend fun dispenseMedicine(medicineId: String, quantity: Int) {
        inventory.value = inventory.value.map {
            if (it.id == medicineId) it.copy(stock = it.stock - quantity)
            else it
        }
    }
}
