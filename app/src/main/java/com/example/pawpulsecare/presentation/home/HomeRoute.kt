package com.example.pawpulsecare.presentation.home

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun HomeRoute(
    onProfileClick: (String) -> Unit,
    onVaccinesClick: (String) -> Unit,
    onCalendarClick: () -> Unit,
    onRemindersClick: (String) -> Unit,
    onHealthClick: (String) -> Unit,
    onWeightClick: (String) -> Unit,
    onEmergencyClick: () -> Unit,
    onPassportClick: (String) -> Unit,
    onSyncClick: () -> Unit,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    HomeScreen(
        state = state,
        messages = viewModel.messages,
        onPetSelected = { viewModel.onEvent(HomeUiEvent.PetSelected(it)) },
        onProfileClick = onProfileClick,
        onVaccinesClick = onVaccinesClick,
        onCalendarClick = onCalendarClick,
        onRemindersClick = onRemindersClick,
        onHealthClick = onHealthClick,
        onWeightClick = onWeightClick,
        onEmergencyClick = onEmergencyClick,
        onPassportClick = onPassportClick,
        onSyncClick = onSyncClick
    )
}
