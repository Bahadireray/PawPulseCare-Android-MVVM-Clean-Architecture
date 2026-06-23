package com.example.pawpulsecare.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.pawpulsecare.data.local.dao.PawPulseDao
import com.example.pawpulsecare.data.local.entity.AppointmentEntity
import com.example.pawpulsecare.data.local.entity.HealthRecordEntity
import com.example.pawpulsecare.data.local.entity.PetEntity
import com.example.pawpulsecare.data.local.entity.ReminderEntity
import com.example.pawpulsecare.data.local.entity.SyncQueueEntity
import com.example.pawpulsecare.data.local.entity.VaccineEntity
import com.example.pawpulsecare.data.local.entity.WeightRecordEntity

@Database(
    entities = [
        PetEntity::class,
        VaccineEntity::class,
        AppointmentEntity::class,
        ReminderEntity::class,
        HealthRecordEntity::class,
        WeightRecordEntity::class,
        SyncQueueEntity::class
    ],
    version = 1,
    exportSchema = true
)
abstract class PawPulseDatabase : RoomDatabase() {
    abstract fun dao(): PawPulseDao
}
