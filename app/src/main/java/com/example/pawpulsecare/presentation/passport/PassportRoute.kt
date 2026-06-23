package com.example.pawpulsecare.presentation.passport

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun PassportRoute(onBack: () -> Unit, viewModel: PassportViewModel = hiltViewModel()) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    PassportScreen(state, viewModel.messages, onBack)
}
