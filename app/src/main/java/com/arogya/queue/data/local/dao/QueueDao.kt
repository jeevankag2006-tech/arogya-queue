package com.arogya.queue.data.local.dao

import androidx.room.*
import com.arogya.queue.data.local.entity.QueueTokenEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface QueueDao {
    @Query("SELECT * FROM queue_tokens WHERE department = :department ORDER BY position ASC")
    fun getQueueByDepartment(department: String): Flow<List<QueueTokenEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertToken(token: QueueTokenEntity)

    @Query("DELETE FROM queue_tokens WHERE tokenNumber = :tokenNumber")
    suspend fun deleteToken(tokenNumber: String)
}
