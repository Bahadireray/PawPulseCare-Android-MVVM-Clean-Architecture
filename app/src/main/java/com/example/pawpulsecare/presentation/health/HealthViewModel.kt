package com.example.pawpulsecare.presentation.health

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import com.example.pawpulsecare.core.base.BaseViewModel
import com.example.pawpulsecare.core.base.UiEvent
import com.example.pawpulsecare.core.base.UiState
import com.example.pawpulsecare.domain.model.HealthRecord
import com.example.pawpulsecare.domain.usecase.PetHealthUseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HealthUiState(
    val isLoading: Boolean = true,
    val records: List<HealthRecord> = emptyList()
) : UiState

sealed interface HealthUiEvent : UiEvent {
    data object Refresh : HealthUiEvent
}

@HiltViewModel
class HealthViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val useCases: PetHealthUseCases
) : BaseViewModel<HealthUiState, HealthUiEvent>(HealthUiState()) {
    private val petId: String = checkNotNull(savedStateHandle["petId"])

    init {
        load()
    }

    override fun onEvent(event: HealthUiEvent) {
        load()
    }

    private fun load() = viewModelScope.launch {
        runCatching { useCases.getHealthHistory(petId) }
            .onSuccess { setState { copy(isLoading = false, records = it) } }
            .onFailure { setState { copy(isLoading = false) }; handleError(it) }
    }
}
