package com.example.pawpulsecare.domain.usecase

import com.example.pawpulsecare.domain.repository.PetHealthRepository
import javax.inject.Inject

class GetDashboardUseCase @Inject constructor(private val repository: PetHealthRepository) {
    suspend operator fun invoke(petId: String? = null) = repository.getDashboard(petId)
}

class GetPetsUseCase @Inject constructor(private val repository: PetHealthRepository) {
    suspend operator fun invoke() = repository.getPets()
}

class GetPetUseCase @Inject constructor(private val repository: PetHealthRepository) {
    suspend operator fun invoke(petId: String) = repository.getPet(petId)
}

class GetVaccinesUseCase @Inject constructor(private val repository: PetHealthRepository) {
    suspend operator fun invoke(petId: String) = repository.getVaccines(petId)
}

class MarkVaccineCompletedUseCase @Inject constructor(private val repository: PetHealthRepository) {
    suspend operator fun invoke(vaccineId: String) = repository.markVaccineCompleted(vaccineId)
}

class GetAppointmentsUseCase @Inject constructor(private val repository: PetHealthRepository) {
    suspend operator fun invoke(petId: String? = null) = repository.getAppointments(petId)
}

class GetRemindersUseCase @Inject constructor(private val repository: PetHealthRepository) {
    suspend operator fun invoke(petId: String? = null) = repository.getReminders(petId)
}

class ToggleReminderUseCase @Inject constructor(private val repository: PetHealthRepository) {
    suspend operator fun invoke(reminderId: String, enabled: Boolean) =
        repository.toggleReminder(reminderId, enabled)
}

class GetHealthHistoryUseCase @Inject constructor(private val repository: PetHealthRepository) {
    suspend operator fun invoke(petId: String) = repository.getHealthHistory(petId)
}

class GetWeightRecordsUseCase @Inject constructor(private val repository: PetHealthRepository) {
    suspend operator fun invoke(petId: String) = repository.getWeightRecords(petId)
}

class AddWeightRecordUseCase @Inject constructor(private val repository: PetHealthRepository) {
    suspend operator fun invoke(petId: String, weight: Double, note: String) =
        repository.addWeightRecord(petId, weight, note)
}

class GetEmergencyVetsUseCase @Inject constructor(private val repository: PetHealthRepository) {
    suspend operator fun invoke() = repository.getEmergencyVets()
}

class GetCalendarEventsUseCase @Inject constructor(private val repository: PetHealthRepository) {
    suspend operator fun invoke(petId: String? = null) = repository.getCalendarEvents(petId)
}

class GetSyncItemsUseCase @Inject constructor(private val repository: PetHealthRepository) {
    suspend operator fun invoke() = repository.getSyncItems()
}

class RetrySyncUseCase @Inject constructor(private val repository: PetHealthRepository) {
    suspend operator fun invoke(syncItemId: String) = repository.retrySync(syncItemId)
}

data class PetHealthUseCases @Inject constructor(
    val getDashboard: GetDashboardUseCase,
    val getPets: GetPetsUseCase,
    val getPet: GetPetUseCase,
    val getVaccines: GetVaccinesUseCase,
    val markVaccineCompleted: MarkVaccineCompletedUseCase,
    val getAppointments: GetAppointmentsUseCase,
    val getReminders: GetRemindersUseCase,
    val toggleReminder: ToggleReminderUseCase,
    val getHealthHistory: GetHealthHistoryUseCase,
    val getWeightRecords: GetWeightRecordsUseCase,
    val addWeightRecord: AddWeightRecordUseCase,
    val getEmergencyVets: GetEmergencyVetsUseCase,
    val getCalendarEvents: GetCalendarEventsUseCase,
    val getSyncItems: GetSyncItemsUseCase,
    val retrySync: RetrySyncUseCase
)
