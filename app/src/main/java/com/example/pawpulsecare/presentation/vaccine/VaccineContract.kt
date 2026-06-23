package com.example.pawpulsecare.presentation.vaccine

import com.example.pawpulsecare.core.base.UiEvent
import com.example.pawpulsecare.core.base.UiState
import com.example.pawpulsecare.domain.model.Vaccine

data class VaccineUiState(
    val isLoading: Boolean = true,
    val vaccines: List<Vaccine> = emptyList()
) : UiState

sealed interface VaccineUiEvent : UiEvent {
    data class MarkCompleted(val vaccineId: String) : VaccineUiEvent
    data object Refresh : VaccineUiEvent
}
