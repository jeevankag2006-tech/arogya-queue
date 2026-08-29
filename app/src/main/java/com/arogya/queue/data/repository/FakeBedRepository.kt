package com.arogya.queue.data.repository

import com.arogya.queue.domain.model.Bed
import com.arogya.queue.domain.model.BedCategory
import com.arogya.queue.domain.model.BedStatus
import com.arogya.queue.domain.repository.BedRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FakeBedRepository @Inject constructor() : BedRepository {
    private val beds = MutableStateFlow(
        listOf(
            Bed("B-101", BedCategory.ICU, BedStatus.OCCUPIED, "201", true),
            Bed("B-102", BedCategory.ICU, BedStatus.AVAILABLE, "201", true),
            Bed("B-201", BedCategory.GENERAL, BedStatus.READY, "305", false),
            Bed("B-202", BedCategory.GENERAL, BedStatus.CLEANING, "305", false)
        )
    )

    override fun getAllBeds(): Flow<List<Bed>> = beds

    override suspend fun updateBedStatus(bedId: String, status: String) {
        beds.value = beds.value.map {
            if (it.id == bedId) it.copy(status = BedStatus.valueOf(status))
            else it
        }
    }
}
