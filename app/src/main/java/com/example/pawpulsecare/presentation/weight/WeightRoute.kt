package com.example.pawpulsecare.presentation.weight

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun WeightRoute(onBack: () -> Unit, viewModel: WeightViewModel = hiltViewModel()) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    WeightScreen(
        state,
        viewModel.messages,
        onBack
    ) { viewModel.onEvent(WeightUiEvent.AddMockWeight) }
}
