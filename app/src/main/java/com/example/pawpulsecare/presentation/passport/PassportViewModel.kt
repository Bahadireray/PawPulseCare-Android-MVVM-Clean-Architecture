package com.example.pawpulsecare.presentation.passport

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import com.example.pawpulsecare.core.base.BaseViewModel
import com.example.pawpulsecare.core.base.UiEvent
import com.example.pawpulsecare.core.base.UiState
import com.example.pawpulsecare.domain.model.Pet
import com.example.pawpulsecare.domain.usecase.PetHealthUseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

data class PassportUiState(val isLoading: Boolean = true, val pet: Pet? = null) : UiState
sealed interface PassportUiEvent : UiEvent {
    data object Refresh : PassportUiEvent
}

@HiltViewModel
class PassportViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val useCases: PetHealthUseCases
) : BaseViewModel<PassportUiState, PassportUiEvent>(PassportUiState()) {
    private val petId: String = checkNotNull(savedStateHandle["petId"])

    init {
        load()
    }

    override fun onEvent(event: PassportUiEvent) {
        load()
    }

    private fun load() = viewModelScope.launch {
        runCatching { useCases.getPet(petId) }
            .onSuccess { setState { copy(isLoading = false, pet = it) } }
            .onFailure { setState { copy(isLoading = false) }; handleError(it) }
    }
}
