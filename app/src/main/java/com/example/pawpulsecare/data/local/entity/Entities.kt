package com.example.pawpulsecare.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "pets")
data class PetEntity(
    @PrimaryKey val id: String,
    val name: String,
    val type: String,
    val breed: String,
    val weight: Double,
    val microchipNumber: String
)

@Entity(tableName = "vaccines")
data class VaccineEntity(
    @PrimaryKey val id: String,
    val petId: String,
    val name: String,
    val date: String,
    val status: String
)

@Entity(tableName = "appointments")
data class AppointmentEntity(
    @PrimaryKey val id: String,
    val petId: String,
    val clinicName: String,
    val appointmentDate: String,
    val reason: String,
    val status: String
)

@Entity(tableName = "reminders")
data class ReminderEntity(
    @PrimaryKey val id: String,
    val petId: String,
    val type: String,
    val title: String,
    val time: String,
    val isActive: Boolean
)

@Entity(tableName = "health_records")
data class HealthRecordEntity(
    @PrimaryKey val id: String,
    val petId: String,
    val type: String,
    val title: String,
    val description: String,
    val date: String
)

@Entity(tableName = "weight_records")
data class WeightRecordEntity(
    @PrimaryKey val id: String,
    val petId: String,
    val weight: Double,
    val date: String,
    val note: String
)

@Entity(tableName = "sync_queue")
data class SyncQueueEntity(
    @PrimaryKey val id: String,
    val entityName: String,
    val payload: String,
    val status: String,
    val updatedAt: String
)
