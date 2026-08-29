package com.arogya.queue.di

import android.content.Context
import androidx.room.Room
import com.arogya.queue.data.local.ArogyaDatabase
import com.arogya.queue.data.local.dao.*
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): ArogyaDatabase {
        return Room.databaseBuilder(
            context,
            ArogyaDatabase::class.java,
            "arogya_queue_db"
        ).build()
    }

    @Provides
    fun providePatientDao(db: ArogyaDatabase): PatientDao = db.patientDao()

    @Provides
    fun provideQueueDao(db: ArogyaDatabase): QueueDao = db.queueDao()

    @Provides
    fun provideBedDao(db: ArogyaDatabase): BedDao = db.bedDao()

    @Provides
    fun providePharmacyDao(db: ArogyaDatabase): PharmacyDao = db.pharmacyDao()

    @Provides
    fun provideSyncDao(db: ArogyaDatabase): SyncDao = db.syncDao()

    @Provides
    fun provideOperationsDao(db: ArogyaDatabase): OperationsDao = db.operationsDao()

    @Provides
    fun provideAuditDao(db: ArogyaDatabase): AuditDao = db.auditDao()

    @Provides
    fun providePaymentDao(db: ArogyaDatabase): PaymentDao = db.paymentDao()
}
