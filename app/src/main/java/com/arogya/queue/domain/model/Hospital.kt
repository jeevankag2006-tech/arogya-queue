package com.arogya.queue.domain.model

data class Hospital(
    val id: String,
    val name: String,
    val opdWaitTime: Int,
    val availableBeds: Int,
    val icuOccupancy: Int,
    val status: HospitalStatus
)

enum class HospitalStatus {
    GREEN, YELLOW, RED
}
