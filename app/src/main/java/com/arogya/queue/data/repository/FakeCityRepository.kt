package com.arogya.queue.data.repository

import com.arogya.queue.domain.model.Hospital
import com.arogya.queue.domain.model.HospitalStatus
import com.arogya.queue.domain.repository.CityRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FakeCityRepository @Inject constructor() : CityRepository {
    private val hospitals = MutableStateFlow(
        listOf(
            Hospital("H001", "LNJP Hospital", 95, 12, 95, HospitalStatus.RED),
            Hospital("H002", "GTB Hospital", 24, 45, 52, HospitalStatus.GREEN),
            Hospital("H003", "DDU Hospital", 52, 28, 78, HospitalStatus.YELLOW)
        )
    )

    override fun getHospitals(): Flow<List<Hospital>> = hospitals
}
