package com.example.pawpulsecare.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.pawpulsecare.data.local.entity.PetEntity
import com.example.pawpulsecare.data.local.entity.SyncQueueEntity
import com.example.pawpulsecare.data.local.entity.VaccineEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PawPulseDao {
    @Query("SELECT * FROM pets")
    fun observePets(): Flow<List<PetEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertPets(items: List<PetEntity>)

    @Query("SELECT * FROM vaccines WHERE petId = :petId ORDER BY date ASC")
    fun observeVaccines(petId: String): Flow<List<VaccineEntity>>

    @Query("SELECT * FROM sync_queue WHERE status != 'SYNCED'")
    fun observePendingSync(): Flow<List<SyncQueueEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun enqueueSync(item: SyncQueueEntity)
}
