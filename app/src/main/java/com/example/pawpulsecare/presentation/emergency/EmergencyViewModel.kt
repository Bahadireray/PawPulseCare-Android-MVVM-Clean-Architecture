package com.example.pawpulsecare.presentation.emergency

import androidx.lifecycle.viewModelScope
import com.example.pawpulsecare.core.base.BaseViewModel
import com.example.pawpulsecare.core.base.UiEvent
import com.example.pawpulsecare.core.base.UiState
import com.example.pawpulsecare.domain.model.EmergencyVet
import com.example.pawpulsecare.domain.usecase.PetHealthUseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

data class EmergencyUiState(
    val isLoading: Boolean = true,
    val vets: List<EmergencyVet> = emptyList()
) : UiState

sealed interface EmergencyUiEvent : UiEvent {
    data object Refresh : EmergencyUiEvent
}

@HiltViewModel
class EmergencyViewModel @Inject constructor(private val useCases: PetHealthUseCases) :
    BaseViewModel<EmergencyUiState, EmergencyUiEvent>(EmergencyUiState()) {
    init {
        load()
    }

    override fun onEvent(event: EmergencyUiEvent) {
        load()
    }

    private fun load() = viewModelScope.launch {
        runCatching { useCases.getEmergencyVets() }
            .onSuccess { setState { copy(isLoading = false, vets = it) } }
            .onFailure { setState { copy(isLoading = false) }; handleError(it) }
    }
}
