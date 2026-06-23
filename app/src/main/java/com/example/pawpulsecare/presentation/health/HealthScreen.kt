package com.example.pawpulsecare.presentation.health

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.MedicalServices
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.pawpulsecare.R
import com.example.pawpulsecare.core.ui.CollectUiMessages
import com.example.pawpulsecare.core.ui.UiText
import com.example.pawpulsecare.core.ui.components.HealthTimelineItem
import com.example.pawpulsecare.core.ui.components.ScreenScaffold
import kotlinx.coroutines.flow.Flow

@Composable
fun HealthScreen(state: HealthUiState, messages: Flow<UiText>, onBack: () -> Unit) {
    val snackbarHostState = remember { SnackbarHostState() }
    CollectUiMessages(messages, snackbarHostState)
    ScreenScaffold(
        stringResource(R.string.health_history),
        stringResource(R.string.add_note),
        Icons.Outlined.MedicalServices,
        snackbarHostState
    ) {
        if (state.isLoading) LinearProgressIndicator(Modifier.fillMaxWidth())
        state.records.forEach { HealthTimelineItem(it) }
        OutlinedButton(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth()
        ) { Text(stringResource(R.string.manual_continue)) }
    }
}
