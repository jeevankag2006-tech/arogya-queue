package com.arogya.queue.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class Prescription(
    val id: String,
    val patientId: String,
    val doctorId: String,
    val medicines: List<PrescriptionItem>,
    val createdAt: Long,
    val status: String
)

@Serializable
data class PrescriptionItem(
    val medicineId: String,
    val name: String,
    val dosage: String,
    val frequency: String,
    val duration: String
)

@Serializable
data class LabOrder(
    val id: String,
    val patientId: String,
    val testType: String,
    val status: LabStatus,
    val createdAt: Long
)

@Serializable
enum class LabStatus {
    PENDING, SAMPLE_COLLECTED, PROCESSING, REPORT_READY, COMPLETED
}

@Serializable
data class Referral(
    val id: String,
    val patientId: String,
    val fromHospitalId: String,
    val toHospitalId: String,
    val specialty: String,
    val status: String,
    val createdAt: Long
)

@Serializable
data class Alert(
    val id: String,
    val type: AlertType,
    val message: String,
    val createdAt: Long,
    val isRead: Boolean
)

@Serializable
enum class AlertType {
    CRITICAL, WARNING, INFO
}

@Serializable
data class Payment(
    val paymentId: String,
    val orderId: String,
    val patientId: String,
    val hospitalId: String,
    val amount: Long,
    val currency: String,
    val status: PaymentStatus,
    val method: String? = null,
    val razorpayPaymentId: String? = null,
    val razorpaySignature: String? = null,
    val createdAt: Long,
    val updatedAt: Long
)

@Serializable
enum class PaymentStatus {
    CREATED, PENDING, SUCCESS, FAILED, CANCELLED
}

@Serializable
data class AuditLog(
    val id: Long,
    val userId: String,
    val role: String,
    val action: String,
    val entity: String,
    val entityId: String,
    val previousStatus: String? = null,
    val newStatus: String? = null,
    val hospitalId: String,
    val timestamp: Long
)
