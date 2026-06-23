package com.example.pawpulsecare.presentation.vaccine

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun VaccineRoute(onBack: () -> Unit, viewModel: VaccineViewModel = hiltViewModel()) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    VaccineScreen(
        state,
        viewModel.messages,
        onBack,
        onMarkCompleted = { viewModel.onEvent(VaccineUiEvent.MarkCompleted(it)) })
}
