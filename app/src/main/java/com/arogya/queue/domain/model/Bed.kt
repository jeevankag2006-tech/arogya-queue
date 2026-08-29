package com.arogya.queue.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class Bed(
    val id: String,
    val category: BedCategory,
    val status: BedStatus,
    val roomNumber: String,
    val hasVentilator: Boolean = false
)

@Serializable
enum class BedCategory {
    ICU, HDU, GENERAL, PEDIATRIC, MATERNITY, ISOLATION
}

@Serializable
enum class BedStatus {
    AVAILABLE, RESERVED, OCCUPIED, CLEANING, READY, MAINTENANCE
}
