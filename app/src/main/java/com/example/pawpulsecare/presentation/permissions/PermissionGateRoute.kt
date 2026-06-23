package com.example.pawpulsecare.presentation.permissions

import androidx.compose.runtime.Composable

@Composable
fun PermissionGateRoute(onContinue: () -> Unit) {
    PermissionGateScreen(onContinue = onContinue)
}
