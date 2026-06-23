package com.example.pawpulsecare.presentation.sync

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun SyncRoute(onBack: () -> Unit, viewModel: SyncViewModel = hiltViewModel()) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    SyncScreen(state, viewModel.messages, onBack) { viewModel.onEvent(SyncUiEvent.Retry(it)) }
}
