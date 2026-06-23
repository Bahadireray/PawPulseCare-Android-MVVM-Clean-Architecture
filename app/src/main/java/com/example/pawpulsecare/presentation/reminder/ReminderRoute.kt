package com.example.pawpulsecare.presentation.reminder

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun ReminderRoute(onBack: () -> Unit, viewModel: ReminderViewModel = hiltViewModel()) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    ReminderScreen(state, viewModel.messages, onBack) { id, enabled ->
        viewModel.onEvent(
            ReminderUiEvent.Toggle(id, enabled)
        )
    }
}
