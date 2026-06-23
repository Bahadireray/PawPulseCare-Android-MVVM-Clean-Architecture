package com.example.pawpulsecare.presentation.calendar

import androidx.lifecycle.viewModelScope
import com.example.pawpulsecare.core.base.BaseViewModel
import com.example.pawpulsecare.core.base.UiEvent
import com.example.pawpulsecare.core.base.UiState
import com.example.pawpulsecare.domain.model.CalendarEvent
import com.example.pawpulsecare.domain.usecase.PetHealthUseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

data class CalendarUiState(
    val isLoading: Boolean = true,
    val events: List<CalendarEvent> = emptyList()
) : UiState

sealed interface CalendarUiEvent : UiEvent {
    data object Refresh : CalendarUiEvent
}

@HiltViewModel
class CalendarViewModel @Inject constructor(private val useCases: PetHealthUseCases) :
    BaseViewModel<CalendarUiState, CalendarUiEvent>(CalendarUiState()) {
    init {
        load()
    }

    override fun onEvent(event: CalendarUiEvent) {
        load()
    }

    private fun load() = viewModelScope.launch {
        runCatching { useCases.getCalendarEvents() }
            .onSuccess { setState { copy(isLoading = false, events = it) } }
            .onFailure { setState { copy(isLoading = false) }; handleError(it) }
    }
}
