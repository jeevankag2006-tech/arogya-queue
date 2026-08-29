package com.arogya.queue.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class Patient(
    val id: String,
    val name: String,
    val age: Int,
    val gender: String,
    val phone: String,
    val symptoms: List<String> = emptyList()
)
