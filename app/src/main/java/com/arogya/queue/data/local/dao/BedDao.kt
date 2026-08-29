package com.arogya.queue.data.local.dao

import androidx.room.*
import com.arogya.queue.data.local.entity.BedEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface BedDao {
    @Query("SELECT * FROM beds")
    fun getAllBeds(): Flow<List<BedEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBeds(beds: List<BedEntity>)

    @Update
    suspend fun updateBed(bed: BedEntity)
}
