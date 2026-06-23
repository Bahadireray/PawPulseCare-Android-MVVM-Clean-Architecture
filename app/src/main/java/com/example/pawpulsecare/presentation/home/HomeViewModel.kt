package com.example.pawpulsecare.presentation.home

import androidx.lifecycle.viewModelScope
import com.example.pawpulsecare.core.base.BaseViewModel
import com.example.pawpulsecare.core.security.SecureSessionStorage
import com.example.pawpulsecare.domain.usecase.PetHealthUseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val useCases: PetHealthUseCases,
    private val secureSessionStorage: SecureSessionStorage
) : BaseViewModel<HomeUiState, HomeUiEvent>(HomeUiState()) {
    init {
        load(secureSessionStorage.getSelectedPetId())
    }

    override fun onEvent(event: HomeUiEvent) {
        when (event) {
            is HomeUiEvent.PetSelected -> {
                secureSessionStorage.saveSelectedPetId(event.petId)
                load(event.petId)
            }

            HomeUiEvent.Refresh -> load(uiState.value.selectedPet?.id)
        }
    }

    private fun load(petId: String?) {
        viewModelScope.launch {
            setState { copy(isLoading = true) }
            runCatching { useCases.getDashboard(petId) }
                .onSuccess { dashboard ->
                    setState {
                        copy(
                            isLoading = false,
                            selectedPet = dashboard.selectedPet,
                            pets = dashboard.pets,
                            vaccines = dashboard.upcomingVaccines,
                            appointments = dashboard.appointments,
                            reminders = dashboard.reminders,
                            weightRecords = dashboard.weightRecords,
                            syncCount = dashboard.syncCount,
                            insight = dashboard.insight
                        )
                    }
                }
                .onFailure { setState { copy(isLoading = false) }; handleError(it) }
        }
    }
}
