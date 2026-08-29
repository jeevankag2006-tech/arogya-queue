package com.arogya.queue.data.local.dao

import androidx.room.*
import com.arogya.queue.data.local.entity.*
import kotlinx.coroutines.flow.Flow

@Dao
interface OperationsDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTriage(record: TriageEntity)

    @Query("SELECT * FROM triage_records WHERE patientId = :patientId")
    fun getTriageForPatient(patientId: String): Flow<List<TriageEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertJourneyStep(step: PatientJourneyEntity)

    @Query("SELECT * FROM patient_journey WHERE patientId = :patientId ORDER BY timestamp ASC")
    fun getJourneyForPatient(patientId: String): Flow<List<PatientJourneyEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPrescription(prescription: PrescriptionEntity)

    @Query("SELECT * FROM prescriptions WHERE patientId = :patientId")
    fun getPrescriptionsForPatient(patientId: String): Flow<List<PrescriptionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLabOrder(order: LabOrderEntity)

    @Query("SELECT * FROM lab_orders WHERE patientId = :patientId")
    fun getLabOrdersForPatient(patientId: String): Flow<List<LabOrderEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReferral(referral: ReferralEntity)

    @Query("SELECT * FROM referrals")
    fun getAllReferrals(): Flow<List<ReferralEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAlert(alert: AlertEntity)

    @Query("SELECT * FROM alerts ORDER BY createdAt DESC")
    fun getAllAlerts(): Flow<List<AlertEntity>>
}
