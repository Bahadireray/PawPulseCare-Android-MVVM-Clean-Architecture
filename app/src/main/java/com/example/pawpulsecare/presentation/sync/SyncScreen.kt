package com.example.pawpulsecare.presentation.sync

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CloudSync
import androidx.compose.material.icons.outlined.DataObject
import androidx.compose.material.icons.outlined.NotificationsActive
import androidx.compose.material.icons.outlined.Storage
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.pawpulsecare.R
import com.example.pawpulsecare.core.ui.CollectUiMessages
import com.example.pawpulsecare.core.ui.UiText
import com.example.pawpulsecare.core.ui.components.*
import kotlinx.coroutines.flow.Flow

@Composable
fun SyncScreen(
    state: SyncUiState,
    messages: Flow<UiText>,
    onBack: () -> Unit,
    onRetry: (String) -> Unit
) {
    val snackbarHostState = remember { SnackbarHostState() }
    CollectUiMessages(messages, snackbarHostState)
    ScreenScaffold(
        stringResource(R.string.sync_center),
        stringResource(R.string.offline_message),
        Icons.Outlined.CloudSync,
        snackbarHostState
    ) {
        if (state.isLoading) LinearProgressIndicator(Modifier.fillMaxWidth())
        ActionCard(
            stringResource(R.string.room_ready),
            stringResource(R.string.local_first_note),
            Icons.Outlined.Storage
        ) {}
        ActionCard(
            stringResource(R.string.workmanager_ready),
            stringResource(R.string.daily_reminders),
            Icons.Outlined.NotificationsActive
        ) {}
        ActionCard(
            stringResource(R.string.mock_json_ready),
            stringResource(R.string.offline_ready),
            Icons.Outlined.DataObject
        ) {}
        state.items.forEach { item ->
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp)) {
                    Text(item.entityName, fontWeight = FontWeight.Bold)
                    Text(item.description, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Button(onClick = { onRetry(item.id) }) { Text(stringResource(R.string.retry)) }
                }
            }
        }
        OutlinedButton(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth()
        ) { Text(stringResource(R.string.manual_continue)) }
    }
}
