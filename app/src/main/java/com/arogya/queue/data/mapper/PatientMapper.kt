package com.arogya.queue.data.mapper

import com.arogya.queue.data.local.entity.PatientEntity
import com.arogya.queue.domain.model.Patient

fun Patient.toEntity(): PatientEntity {
    return PatientEntity(
        id = id.ifEmpty { java.util.UUID.randomUUID().toString() },
        name = name,
        age = age,
        gender = gender,
        phone = phone,
        symptoms = symptoms.joinToString(", ")
    )
}

fun PatientEntity.toDomain(): Patient {
    return Patient(
        id = id,
        name = name,
        age = age,
        gender = gender,
        phone = phone,
        symptoms = symptoms.split(", ")
    )
}
