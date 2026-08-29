package com.arogya.queue.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "payments")
data class PaymentEntity(
    @PrimaryKey val paymentId: String,
    val orderId: String,
    val patientId: String,
    val hospitalId: String,
    val amount: Long,
    val currency: String,
    val status: String, // CREATED, PENDING, SUCCESS, FAILED
    val method: String? = null,
    val razorpayPaymentId: String? = null,
    val razorpaySignature: String? = null,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)
