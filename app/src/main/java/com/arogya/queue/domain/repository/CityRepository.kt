package com.arogya.queue.domain.repository

import com.arogya.queue.domain.model.Hospital
import kotlinx.coroutines.flow.Flow

interface CityRepository {
    fun getHospitals(): Flow<List<Hospital>>
}
