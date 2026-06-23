package com.example.pawpulsecare.presentation.weight

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import com.example.pawpulsecare.R
import com.example.pawpulsecare.core.base.BaseViewModel
import com.example.pawpulsecare.core.base.UiEvent
import com.example.pawpulsecare.core.base.UiState
import com.example.pawpulsecare.core.ui.UiText
import com.example.pawpulsecare.domain.model.WeightRecord
import com.example.pawpulsecare.domain.usecase.PetHealthUseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

data class WeightUiState(
    val isLoading: Boolean = true,
    val records: List<WeightRecord> = emptyList()
) : UiState

sealed interface WeightUiEvent : UiEvent {
    data object AddMockWeight : WeightUiEvent
}

@HiltViewModel
class WeightViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val useCases: PetHealthUseCases
) : BaseViewModel<WeightUiState, WeightUiEvent>(WeightUiState()) {
    private val petId: String = checkNotNull(savedStateHandle["petId"])

    init {
        load()
    }

    override fun onEvent(event: WeightUiEvent) {
        viewModelScope.launch {
            useCases.addWeightRecord(
                petId,
                26.5,
                "Quick case entry"
            ); showMessage(UiText.Resource(R.string.snackbar_saved))
        }
    }

    private fun load() = viewModelScope.launch {
        runCatching { useCases.getWeightRecords(petId) }
            .onSuccess { setState { copy(isLoading = false, records = it) } }
            .onFailure { setState { copy(isLoading = false) }; handleError(it) }
    }
}
