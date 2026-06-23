package com.example.pawpulsecare.data.mapper

import com.example.pawpulsecare.data.remote.dto.AppointmentDto
import com.example.pawpulsecare.data.remote.dto.CalendarEventDto
import com.example.pawpulsecare.data.remote.dto.EmergencyVetDto
import com.example.pawpulsecare.data.remote.dto.HealthRecordDto
import com.example.pawpulsecare.data.remote.dto.PetDto
import com.example.pawpulsecare.data.remote.dto.ReminderDto
import com.example.pawpulsecare.data.remote.dto.SyncItemDto
import com.example.pawpulsecare.data.remote.dto.VaccineDto
import com.example.pawpulsecare.data.remote.dto.WeightRecordDto
import com.example.pawpulsecare.domain.model.AppointmentStatus
import com.example.pawpulsecare.domain.model.CalendarEvent
import com.example.pawpulsecare.domain.model.EmergencyVet
import com.example.pawpulsecare.domain.model.Gender
import com.example.pawpulsecare.domain.model.HealthRecord
import com.example.pawpulsecare.domain.model.HealthRecordType
import com.example.pawpulsecare.domain.model.Pet
import com.example.pawpulsecare.domain.model.PetName
import com.example.pawpulsecare.domain.model.PetType
import com.example.pawpulsecare.domain.model.Reminder
import com.example.pawpulsecare.domain.model.ReminderType
import com.example.pawpulsecare.domain.model.SyncItem
import com.example.pawpulsecare.domain.model.SyncStatus
import com.example.pawpulsecare.domain.model.Vaccine
import com.example.pawpulsecare.domain.model.VaccineStatus
import com.example.pawpulsecare.domain.model.VetAppointment
import com.example.pawpulsecare.domain.model.WeightRecord

fun PetDto.toDomain() = Pet(
    id = id,
    displayName = when (name.uppercase()) {
        "MIA" -> PetName.MIA
        "KARAMEL" -> PetName.KARAMEL
        else -> PetName.LEO
    },
    type = runCatching { PetType.valueOf(type) }.getOrDefault(PetType.OTHER),
    breed = breed,
    gender = runCatching { Gender.valueOf(gender) }.getOrDefault(Gender.UNKNOWN),
    birthDate = birthDate,
    ageLabel = ageLabel,
    weight = weight,
    targetWeight = targetWeight,
    microchipNumber = microchipNumber,
    allergies = allergies,
    ownerName = ownerName,
    primaryVetName = primaryVetName,
    profileImageName = profileImageName
)

fun VaccineDto.toDomain() = Vaccine(
    id,
    petId,
    name,
    date,
    runCatching { VaccineStatus.valueOf(status) }.getOrDefault(VaccineStatus.PLANNED),
    veterinarianName,
    reminderDaysBefore,
    note
)

fun AppointmentDto.toDomain() = VetAppointment(
    id,
    petId,
    clinicName,
    veterinarianName,
    appointmentDate,
    time,
    reason,
    address,
    runCatching { AppointmentStatus.valueOf(status) }.getOrDefault(AppointmentStatus.PLANNED)
)

fun ReminderDto.toDomain() = Reminder(
    id,
    petId,
    runCatching { ReminderType.valueOf(type) }.getOrDefault(ReminderType.FOOD),
    title,
    description,
    time,
    repeatLabel,
    isActive
)

fun HealthRecordDto.toDomain() = HealthRecord(
    id,
    petId,
    runCatching { HealthRecordType.valueOf(type) }.getOrDefault(HealthRecordType.NOTE),
    title,
    description,
    date,
    veterinarianName
)

fun WeightRecordDto.toDomain() = WeightRecord(id, petId, weight, date, note)
fun EmergencyVetDto.toDomain() = EmergencyVet(
    id,
    clinicName,
    veterinarianName,
    phone,
    address,
    distanceKm,
    isOpen,
    latitude,
    longitude
)

fun CalendarEventDto.toDomain() = CalendarEvent(id, petId, title, date, time, type)
fun SyncItemDto.toDomain() = SyncItem(
    id,
    entityName,
    description,
    runCatching { SyncStatus.valueOf(status) }.getOrDefault(SyncStatus.PENDING),
    updatedAt
)
