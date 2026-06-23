package com.example.pawpulsecare.presentation.auth

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun LoginRoute(onContinue: () -> Unit, viewModel: LoginViewModel = hiltViewModel()) {
    LoginScreen(
        onContinue = {
            viewModel.onEvent(LoginUiEvent.ContinueClicked)
            onContinue()
        },
        onBiometric = { viewModel.onEvent(LoginUiEvent.BiometricClicked) }
    )
}
