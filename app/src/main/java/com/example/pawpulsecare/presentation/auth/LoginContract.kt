package com.example.pawpulsecare.presentation.auth

import com.example.pawpulsecare.core.base.UiEvent
import com.example.pawpulsecare.core.base.UiState

data class LoginUiState(val isBiometricReady: Boolean = true) : UiState
sealed interface LoginUiEvent : UiEvent {
    data object ContinueClicked : LoginUiEvent
    data object BiometricClicked : LoginUiEvent
}
