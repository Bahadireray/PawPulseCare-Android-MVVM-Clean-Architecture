package com.example.pawpulsecare.presentation.reminder

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.NotificationsActive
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
import com.example.pawpulsecare.core.ui.components.ReminderCard
import com.example.pawpulsecare.core.ui.components.ScreenScaffold
import kotlinx.coroutines.flow.Flow

@Composable
fun ReminderScreen(
    state: ReminderUiState,
    messages: Flow<UiText>,
    onBack: () -> Unit,
    onToggle: (String, Boolean) -> Unit
) {
    val snackbarHostState = remember { SnackbarHostState() }
    CollectUiMessages(messages, snackbarHostState)
    ScreenScaffold(
        stringResource(R.string.reminders),
        stringResource(R.string.daily_reminders),
        Icons.Outlined.NotificationsActive,
        snackbarHostState
    ) {
        if (state.isLoading) LinearProgressIndicator(Modifier.fillMaxWidth())
        state.reminders.forEach { ReminderCard(it) { enabled -> onToggle(it.id, enabled) } }
        OutlinedButton(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth()
        ) { Text(stringResource(R.string.manual_continue)) }
    }
}
