package com.arogya.queue.core.sync

import android.content.Context
import androidx.work.*
import com.arogya.queue.data.local.dao.SyncDao
import com.arogya.queue.data.local.entity.SyncEventEntity
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SyncManager @Inject constructor(
    @ApplicationContext private val context: Context,
    private val syncDao: SyncDao
) {
    val pendingEvents: Flow<List<SyncEventEntity>> = syncDao.getPendingEvents()

    fun triggerSync() {
        val constraints = Constraints.Builder()
            .setRequiredNetworkType(NetworkType.CONNECTED)
            .build()

        val syncRequest = OneTimeWorkRequestBuilder<SyncWorker>()
            .setConstraints(constraints)
            .setBackoffCriteria(
                BackoffPolicy.EXPONENTIAL,
                WorkRequest.MIN_BACKOFF_MILLIS,
                java.util.concurrent.TimeUnit.MILLISECONDS
            )
            .build()

        WorkManager.getInstance(context).enqueueUniqueWork(
            "arogya_sync",
            ExistingWorkPolicy.REPLACE,
            syncRequest
        )
    }

    suspend fun addEvent(entityType: String, operation: String, payload: String) {
        syncDao.insertEvent(
            SyncEventEntity(
                entityType = entityType,
                operation = operation,
                payload = payload
            )
        )
        triggerSync()
    }
}
