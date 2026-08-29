package com.arogya.queue.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.arogya.queue.data.local.entity.AuditLogEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface AuditDao {
    @Insert
    suspend fun insertAudit(log: AuditLogEntity)

    @Query("SELECT * FROM audit_logs ORDER BY timestamp DESC")
    fun getAllLogs(): Flow<List<AuditLogEntity>>
}
