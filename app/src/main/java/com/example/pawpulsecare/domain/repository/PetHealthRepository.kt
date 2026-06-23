package com.example.pawpulsecare.domain.repository

import com.example.pawpulsecare.domain.model.CalendarEvent
import com.example.pawpulsecare.domain.model.DashboardSummary
import com.example.pawpulsecare.domain.model.EmergencyVet
import com.example.pawpulsecare.domain.model.HealthRecord
import com.example.pawpulsecare.domain.model.Pet
import com.example.pawpulsecare.domain.model.Reminder
import com.example.pawpulsecare.domain.model.SyncItem
import com.example.pawpulsecare.domain.model.Vaccine
import com.example.pawpulsecare.domain.model.VetAppointment
import com.example.pawpulsecare.domain.model.WeightRecord

interface PetHealthRepository {
    suspend fun getDashboard(petId: String? = null): DashboardSummary
    suspend fun getPets(): List<Pet>
    suspend fun getPet(petId: String): Pet
    suspend fun getVaccines(petId: String): List<Vaccine>
    suspend fun markVaccineCompleted(vaccineId: String)
    suspend fun getAppointments(petId: String? = null): List<VetAppointment>
    suspend fun getReminders(petId: String? = null): List<Reminder>
    suspend fun toggleReminder(reminderId: String, enabled: Boolean)
    suspend fun getHealthHistory(petId: String): List<HealthRecord>
    suspend fun getWeightRecords(petId: String): List<WeightRecord>
    suspend fun addWeightRecord(petId: String, weight: Double, note: String)
    suspend fun getEmergencyVets(): List<EmergencyVet>
    suspend fun getCalendarEvents(petId: String? = null): List<CalendarEvent>
    suspend fun getSyncItems(): List<SyncItem>
    suspend fun retrySync(syncItemId: String)
}
