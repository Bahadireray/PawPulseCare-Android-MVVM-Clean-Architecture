package com.example.pawpulsecare.domain.model

enum class PetType { DOG, CAT, BIRD, OTHER }
enum class PetName { MIA, KARAMEL, LEO }
enum class Gender { FEMALE, MALE, UNKNOWN }
enum class VaccineStatus { PLANNED, UPCOMING, OVERDUE, COMPLETED }
enum class AppointmentStatus { PLANNED, COMPLETED, CANCELLED }
enum class ReminderType { FOOD, MEDICINE }
enum class HealthRecordType { VETERINARY_CHECK, VACCINE, MEDICINE, WEIGHT, SURGERY, NOTE }
enum class SyncStatus { PENDING, SYNCED, FAILED }

data class Pet(
    val id: String,
    val displayName: PetName,
    val type: PetType,
    val breed: String,
    val gender: Gender,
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

data class Vaccine(
    val id: String,
    val petId: String,
    val name: String,
    val date: String,
    val status: VaccineStatus,
    val veterinarianName: String,
    val reminderDaysBefore: Int,
    val note: String
)

data class VetAppointment(
    val id: String,
    val petId: String,
    val clinicName: String,
    val veterinarianName: String,
    val appointmentDate: String,
    val time: String,
    val reason: String,
    val address: String,
    val status: AppointmentStatus
)

data class Reminder(
    val id: String,
    val petId: String,
    val type: ReminderType,
    val title: String,
    val description: String,
    val time: String,
    val repeatLabel: String,
    val isActive: Boolean
)

data class HealthRecord(
    val id: String,
    val petId: String,
    val type: HealthRecordType,
    val title: String,
    val description: String,
    val date: String,
    val veterinarianName: String?
)

data class WeightRecord(
    val id: String,
    val petId: String,
    val weight: Double,
    val date: String,
    val note: String
)

data class EmergencyVet(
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

data class CalendarEvent(
    val id: String,
    val petId: String,
    val title: String,
    val date: String,
    val time: String,
    val type: String
)

data class SyncItem(
    val id: String,
    val entityName: String,
    val description: String,
    val status: SyncStatus,
    val updatedAt: String
)

data class DashboardSummary(
    val selectedPet: Pet,
    val pets: List<Pet>,
    val upcomingVaccines: List<Vaccine>,
    val appointments: List<VetAppointment>,
    val reminders: List<Reminder>,
    val syncCount: Int,
    val weightRecords: List<WeightRecord>,
    val insight: String
)
