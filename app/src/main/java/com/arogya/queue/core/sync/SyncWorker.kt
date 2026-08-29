package com.arogya.queue.core.sync

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.arogya.queue.data.local.dao.SyncDao
import com.arogya.queue.data.remote.ApiService
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import kotlinx.coroutines.flow.first

@HiltWorker
class SyncWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted params: WorkerParameters,
    private val syncDao: SyncDao,
    private val apiService: ApiService
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        val pendingEvents = syncDao.getPendingEvents().first()
        if (pendingEvents.isEmpty()) return Result.success()

        var allSuccessful = true

        for (event in pendingEvents) {
            try {
                val response = apiService.syncEvent(
                    mapOf(
                        "entityType" to event.entityType,
                        "operation" to event.operation,
                        "payload" to event.payload
                    )
                )

                if (response.isSuccessful) {
                    syncDao.updateEvent(event.copy(syncStatus = "SYNCED"))
                } else {
                    allSuccessful = false
                    syncDao.updateEvent(
                        event.copy(
                            retryCount = event.retryCount + 1,
                            lastAttemptAt = System.currentTimeMillis()
                        )
                    )
                }
            } catch (e: Exception) {
                allSuccessful = false
                e.printStackTrace()
            }
        }

        return if (allSuccessful) Result.success() else Result.retry()
    }
}
