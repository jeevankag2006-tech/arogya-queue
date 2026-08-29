package com.arogya.queue.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.arogya.queue.data.local.dao.*
import com.arogya.queue.data.local.entity.*

@Database(
    entities = [
        PatientEntity::class,
        QueueTokenEntity::class,
        BedEntity::class,
        MedicineEntity::class,
        SyncEventEntity::class,
        TriageEntity::class,
        PatientJourneyEntity::class,
        AdmissionEntity::class,
        DischargeEntity::class,
        PrescriptionEntity::class,
        LabOrderEntity::class,
        ReferralEntity::class,
        AlertEntity::class,
        AuditLogEntity::class,
        PaymentEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class ArogyaDatabase : RoomDatabase() {
    abstract fun patientDao(): PatientDao
    abstract fun queueDao(): QueueDao
    abstract fun bedDao(): BedDao
    abstract fun pharmacyDao(): PharmacyDao
    abstract fun syncDao(): SyncDao
    abstract fun operationsDao(): OperationsDao
    abstract fun auditDao(): AuditDao
    abstract fun paymentDao(): PaymentDao
}
