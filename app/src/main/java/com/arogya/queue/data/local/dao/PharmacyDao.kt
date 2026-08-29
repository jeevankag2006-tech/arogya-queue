package com.arogya.queue.data.local.dao

import androidx.room.*
import com.arogya.queue.data.local.entity.MedicineEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PharmacyDao {
    @Query("SELECT * FROM medicines")
    fun getInventory(): Flow<List<MedicineEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMedicines(medicines: List<MedicineEntity>)

    @Update
    suspend fun updateMedicine(medicine: MedicineEntity)
}
