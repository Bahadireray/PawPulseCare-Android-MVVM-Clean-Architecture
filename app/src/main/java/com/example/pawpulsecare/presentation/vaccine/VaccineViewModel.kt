package com.example.pawpulsecare.presentation.vaccine

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import com.example.pawpulsecare.R
import com.example.pawpulsecare.core.base.BaseViewModel
import com.example.pawpulsecare.core.ui.UiText
import com.example.pawpulsecare.domain.usecase.PetHealthUseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class VaccineViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val useCases: PetHealthUseCases
) : BaseViewModel<VaccineUiState, VaccineUiEvent>(VaccineUiState()) {
    private val petId: String = checkNotNull(savedStateHandle["petId"])

    init {
        load()
    }

    override fun onEvent(event: VaccineUiEvent) {
        when (event) {
            is VaccineUiEvent.MarkCompleted -> viewModelScope.launch {
                useCases.markVaccineCompleted(
                    event.vaccineId
                ); showMessage(UiText.Resource(R.string.snackbar_completed))
            }

            VaccineUiEvent.Refresh -> load()
        }
    }

    private fun load() = viewModelScope.launch {
        runCatching { useCases.getVaccines(petId) }
            .onSuccess { setState { copy(isLoading = false, vaccines = it) } }
            .onFailure { setState { copy(isLoading = false) }; handleError(it) }
    }
}
