package com.example.pawpulsecare.core.ui

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import kotlinx.coroutines.flow.Flow

@Composable
fun CollectUiMessages(messages: Flow<UiText>, snackbarHostState: SnackbarHostState) {
    val context = LocalContext.current
    LaunchedEffect(messages, snackbarHostState) {
        messages.collect { snackbarHostState.showSnackbar(it.asString(context)) }
    }
}
