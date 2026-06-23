package com.example.pawpulsecare.data.repository

import com.example.pawpulsecare.data.mapper.toDomain
import com.example.pawpulsecare.data.remote.mock.MockPetHealthRemoteDataSource
import com.example.pawpulsecare.domain.model.AppointmentStatus
import com.example.pawpulsecare.domain.model.CalendarEvent
import com.example.pawpulsecare.domain.model.DashboardSummary
import com.example.pawpulsecare.domain.model.EmergencyVet
import com.example.pawpulsecare.domain.model.HealthRecord
import com.example.pawpulsecare.domain.model.Pet
import com.example.pawpulsecare.domain.model.Reminder
import com.example.pawpulsecare.domain.model.SyncItem
import com.example.pawpulsecare.domain.model.Vaccine
import com.example.pawpulsecare.domain.model.VaccineStatus
import com.example.pawpulsecare.domain.model.VetAppointment
import com.example.pawpulsecare.domain.model.WeightRecord
import com.example.pawpulsecare.domain.repository.PetHealthRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PetHealthRepositoryImpl @Inject constructor(
    private val remoteDataSource: MockPetHealthRemoteDataSource
) : PetHealthRepository {

    override suspend fun getDashboard(petId: String?): DashboardSummary {
        val data = remoteDataSource.fetchAll()
        val pets = data.pets.map { it.toDomain() }
        val selectedPet = pets.firstOrNull { it.id == petId } ?: pets.first()
        return DashboardSummary(
            selectedPet = selectedPet,
            pets = pets,
            upcomingVaccines = data.vaccines.map { it.toDomain() }
                .filter { it.petId == selectedPet.id && it.status != VaccineStatus.COMPLETED },
            appointments = data.appointments.map { it.toDomain() }
                .filter { it.petId == selectedPet.id && it.status == AppointmentStatus.PLANNED },
            reminders = data.reminders.map { it.toDomain() }.filter { it.petId == selectedPet.id },
            syncCount = data.syncItems.count { it.status != "SYNCED" },
            weightRecords = data.weightRecords.map { it.toDomain() }
                .filter { it.petId == selectedPet.id },
            insight = "Mia gained 0.6 kg this month. Keep monitoring food portions and activity."
        )
    }

    override suspend fun getPets(): List<Pet> =
        remoteDataSource.fetchAll().pets.map { it.toDomain() }

    override suspend fun getPet(petId: String): Pet = getPets().first { it.id == petId }

    override suspend fun getVaccines(petId: String): List<Vaccine> =
        remoteDataSource.fetchAll().vaccines.map { it.toDomain() }.filter { it.petId == petId }

    override suspend fun markVaccineCompleted(vaccineId: String) = Unit

    override suspend fun getAppointments(petId: String?): List<VetAppointment> =
        remoteDataSource.fetchAll().appointments.map { it.toDomain() }
            .filter { petId == null || it.petId == petId }

    override suspend fun getReminders(petId: String?): List<Reminder> =
        remoteDataSource.fetchAll().reminders.map { it.toDomain() }
            .filter { petId == null || it.petId == petId }

    override suspend fun toggleReminder(reminderId: String, enabled: Boolean) = Unit

    override suspend fun getHealthHistory(petId: String): List<HealthRecord> =
        remoteDataSource.fetchAll().healthRecords.map { it.toDomain() }.filter { it.petId == petId }

    override suspend fun getWeightRecords(petId: String): List<WeightRecord> =
        remoteDataSource.fetchAll().weightRecords.map { it.toDomain() }.filter { it.petId == petId }

    override suspend fun addWeightRecord(petId: String, weight: Double, note: String) = Unit

    override suspend fun getEmergencyVets(): List<EmergencyVet> =
        remoteDataSource.fetchAll().emergencyVets.map { it.toDomain() }

    override suspend fun getCalendarEvents(petId: String?): List<CalendarEvent> =
        remoteDataSource.fetchAll().calendarEvents.map { it.toDomain() }
            .filter { petId == null || it.petId == petId }

    override suspend fun getSyncItems(): List<SyncItem> =
        remoteDataSource.fetchAll().syncItems.map { it.toDomain() }

    override suspend fun retrySync(syncItemId: String) = Unit
}
