package com.example.pawpulsecare.data.remote.dto

data class PawPulseMockDto(
    val pets: List<PetDto>,
    val vaccines: List<VaccineDto>,
    val appointments: List<AppointmentDto>,
    val reminders: List<ReminderDto>,
    val healthRecords: List<HealthRecordDto>,
    val weightRecords: List<WeightRecordDto>,
    val emergencyVets: List<EmergencyVetDto>,
    val calendarEvents: List<CalendarEventDto>,
    val syncItems: List<SyncItemDto>
)

data class PetDto(
    val id: String,
    val name: String,
    val type: String,
    val breed: String,
    val gender: String,
    val birthDate: String,
    val ageLabel: String,
    val weight: Double,
    val targetWeight: Double,
    val microchipNumber: String,
    val allergies: List<String>,
    val ownerName: String,
    val primaryVetName: String,
    val profileImageName: String
)

data class VaccineDto(
    val id: String,
    val petId: String,
    val name: String,
    val date: String,
    val status: String,
    val veterinarianName: String,
    val reminderDaysBefore: Int,
    val note: String
)

data class AppointmentDto(
    val id: String,
    val petId: String,
    val clinicName: String,
    val veterinarianName: String,
    val appointmentDate: String,
    val time: String,
    val reason: String,
    val address: String,
    val status: String
)

data class ReminderDto(
    val id: String,
    val petId: String,
    val type: String,
    val title: String,
    val description: String,
    val time: String,
    val repeatLabel: String,
    val isActive: Boolean
)

data class HealthRecordDto(
    val id: String,
    val petId: String,
    val type: String,
    val title: String,
    val description: String,
    val date: String,
    val veterinarianName: String?
)

data class WeightRecordDto(
    val id: String,
    val petId: String,
    val weight: Double,
    val date: String,
    val note: String
)

data class EmergencyVetDto(
    val id: String,
    val clinicName: String,
    val veterinarianName: String,
    val phone: String,
    val address: String,
    val distanceKm: Double,
    val isOpen: Boolean,
    val latitude: Double,
    val longitude: Double
)

data class CalendarEventDto(
    val id: String,
    val petId: String,
    val title: String,
    val date: String,
    val time: String,
    val type: String
)

data class SyncItemDto(
    val id: String,
    val entityName: String,
    val description: String,
    val status: String,
    val updatedAt: String
)
