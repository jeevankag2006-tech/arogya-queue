package com.arogya.queue.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class PatientDto(
    val name: String,
    val age: Int,
    val phone: String,
    val symptoms: String,
    val department: String
)
