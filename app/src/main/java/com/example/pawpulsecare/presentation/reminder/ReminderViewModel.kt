package com.example.pawpulsecare.presentation.reminder

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import com.example.pawpulsecare.R
import com.example.pawpulsecare.core.base.BaseViewModel
import com.example.pawpulsecare.core.base.UiEvent
import com.example.pawpulsecare.core.base.UiState
import com.example.pawpulsecare.core.ui.UiText
import com.example.pawpulsecare.domain.model.Reminder
import com.example.pawpulsecare.domain.usecase.PetHealthUseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ReminderUiState(
    val isLoading: Boolean = true,
    val reminders: List<Reminder> = emptyList()
) : UiState

sealed interface ReminderUiEvent : UiEvent {
    data class Toggle(val id: String, val enabled: Boolean) : ReminderUiEvent
}

@HiltViewModel
class ReminderViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val useCases: PetHealthUseCases
) : BaseViewModel<ReminderUiState, ReminderUiEvent>(ReminderUiState()) {
    private val petId: String = checkNotNull(savedStateHandle["petId"])

    init {
        load()
    }

    override fun onEvent(event: ReminderUiEvent) {
        viewModelScope.launch {
            useCases.toggleReminder(
                "",
                true
            ); showMessage(UiText.Resource(R.string.snackbar_saved))
        }
    }

    private fun load() = viewModelScope.launch {
        runCatching { useCases.getReminders(petId) }
            .onSuccess { setState { copy(isLoading = false, reminders = it) } }
            .onFailure { setState { copy(isLoading = false) }; handleError(it) }
    }
}
