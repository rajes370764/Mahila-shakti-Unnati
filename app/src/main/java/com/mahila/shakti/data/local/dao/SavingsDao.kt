package com.mahila.shakti.data.local.dao

import androidx.room.*
import com.mahila.shakti.data.local.entity.SavingsEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SavingsDao {
    @Query("SELECT * FROM savings")
    fun getAllSavings(): Flow<List<SavingsEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(savings: SavingsEntity)

    @Delete
    suspend fun delete(savings: SavingsEntity)
}
