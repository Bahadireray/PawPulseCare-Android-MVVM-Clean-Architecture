package com.example.pawpulsecare.presentation.home

import com.example.pawpulsecare.core.base.UiEvent
import com.example.pawpulsecare.core.base.UiState
import com.example.pawpulsecare.domain.model.Pet
import com.example.pawpulsecare.domain.model.Reminder
import com.example.pawpulsecare.domain.model.Vaccine
import com.example.pawpulsecare.domain.model.VetAppointment
import com.example.pawpulsecare.domain.model.WeightRecord

data class HomeUiState(
    val isLoading: Boolean = true,
    val selectedPet: Pet? = null,
    val pets: List<Pet> = emptyList(),
    val vaccines: List<Vaccine> = emptyList(),
    val appointments: List<VetAppointment> = emptyList(),
    val reminders: List<Reminder> = emptyList(),
    val weightRecords: List<WeightRecord> = emptyList(),
    val syncCount: Int = 0,
    val insight: String = ""
) : UiState

sealed interface HomeUiEvent : UiEvent {
    data class PetSelected(val petId: String) : HomeUiEvent
    data object Refresh : HomeUiEvent
}
