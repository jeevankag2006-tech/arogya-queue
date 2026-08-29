package com.arogya.queue.data.mapper

import com.arogya.queue.data.local.entity.*
import com.arogya.queue.domain.model.*
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

fun Prescription.toEntity(): PrescriptionEntity {
    return PrescriptionEntity(
        id = id,
        patientId = patientId,
        doctorId = doctorId,
        medicines = Json.encodeToString(medicines),
        createdAt = createdAt,
        status = status
    )
}

fun PrescriptionEntity.toDomain(): Prescription {
    return Prescription(
        id = id,
        patientId = patientId,
        doctorId = doctorId,
        medicines = Json.decodeFromString(medicines),
        createdAt = createdAt,
        status = status
    )
}

fun LabOrder.toEntity(): LabOrderEntity {
    return LabOrderEntity(
        id = id,
        patientId = patientId,
        testType = testType,
        status = status.name,
        createdAt = createdAt
    )
}

fun LabOrderEntity.toDomain(): LabOrder {
    return LabOrder(
        id = id,
        patientId = patientId,
        testType = testType,
        status = LabStatus.valueOf(status),
        createdAt = createdAt
    )
}

fun Referral.toEntity(): ReferralEntity {
    return ReferralEntity(
        id = id,
        patientId = patientId,
        fromHospitalId = fromHospitalId,
        toHospitalId = toHospitalId,
        specialty = specialty,
        status = status,
        createdAt = createdAt
    )
}

fun ReferralEntity.toDomain(): Referral {
    return Referral(
        id = id,
        patientId = patientId,
        fromHospitalId = fromHospitalId,
        toHospitalId = toHospitalId,
        specialty = specialty,
        status = status,
        createdAt = createdAt
    )
}

fun Alert.toEntity(): AlertEntity {
    return AlertEntity(
        id = id,
        type = type.name,
        message = message,
        createdAt = createdAt,
        isRead = isRead
    )
}

fun AlertEntity.toDomain(): Alert {
    return Alert(
        id = id,
        type = AlertType.valueOf(type),
        message = message,
        createdAt = createdAt,
        isRead = isRead
    )
}

fun Payment.toEntity(): PaymentEntity {
    return PaymentEntity(
        paymentId = paymentId,
        orderId = orderId,
        patientId = patientId,
        hospitalId = hospitalId,
        amount = amount,
        currency = currency,
        status = status.name,
        method = method,
        razorpayPaymentId = razorpayPaymentId,
        razorpaySignature = razorpaySignature,
        createdAt = createdAt,
        updatedAt = updatedAt
    )
}

fun PaymentEntity.toDomain(): Payment {
    return Payment(
        paymentId = paymentId,
        orderId = orderId,
        patientId = patientId,
        hospitalId = hospitalId,
        amount = amount,
        currency = currency,
        status = PaymentStatus.valueOf(status),
        method = method,
        razorpayPaymentId = razorpayPaymentId,
        razorpaySignature = razorpaySignature,
        createdAt = createdAt,
        updatedAt = updatedAt
    )
}

fun AuditLog.toEntity(): AuditLogEntity {
    return AuditLogEntity(
        id = id,
        userId = userId,
        role = role,
        action = action,
        entity = entity,
        entityId = entityId,
        previousStatus = previousStatus,
        newStatus = newStatus,
        hospitalId = hospitalId,
        timestamp = timestamp
    )
}

fun AuditLogEntity.toDomain(): AuditLog {
    return AuditLog(
        id = id,
        userId = userId,
        role = role,
        action = action,
        entity = entity,
        entityId = entityId,
        previousStatus = previousStatus,
        newStatus = newStatus,
        hospitalId = hospitalId,
        timestamp = timestamp
    )
}
