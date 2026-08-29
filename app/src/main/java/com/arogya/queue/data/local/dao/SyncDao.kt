package com.arogya.queue.data.local.dao

import androidx.room.*
import com.arogya.queue.data.local.entity.SyncEventEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SyncDao {
    @Query("SELECT * FROM sync_events WHERE syncStatus = 'PENDING' ORDER BY createdAt ASC")
    fun getPendingEvents(): Flow<List<SyncEventEntity>>

    @Insert
    suspend fun insertEvent(event: SyncEventEntity)

    @Update
    suspend fun updateEvent(event: SyncEventEntity)

    @Query("DELETE FROM sync_events WHERE syncStatus = 'SYNCED'")
    suspend fun clearSyncedEvents()
}
