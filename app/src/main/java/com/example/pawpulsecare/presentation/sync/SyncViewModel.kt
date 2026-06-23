package com.example.pawpulsecare.presentation.sync

import androidx.lifecycle.viewModelScope
import com.example.pawpulsecare.R
import com.example.pawpulsecare.core.base.BaseViewModel
import com.example.pawpulsecare.core.base.UiEvent
import com.example.pawpulsecare.core.base.UiState
import com.example.pawpulsecare.core.ui.UiText
import com.example.pawpulsecare.domain.model.SyncItem
import com.example.pawpulsecare.domain.usecase.PetHealthUseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SyncUiState(val isLoading: Boolean = true, val items: List<SyncItem> = emptyList()) :
    UiState

sealed interface SyncUiEvent : UiEvent {
    data class Retry(val id: String) : SyncUiEvent
}

@HiltViewModel
class SyncViewModel @Inject constructor(private val useCases: PetHealthUseCases) :
    BaseViewModel<SyncUiState, SyncUiEvent>(SyncUiState()) {
    init {
        load()
    }

    override fun onEvent(event: SyncUiEvent) {
        viewModelScope.launch { useCases.retrySync(""); showMessage(UiText.Resource(R.string.sync_success)) }
    }

    private fun load() = viewModelScope.launch {
        runCatching { useCases.getSyncItems() }
            .onSuccess { setState { copy(isLoading = false, items = it) } }
            .onFailure { setState { copy(isLoading = false) }; handleError(it) }
    }
}
