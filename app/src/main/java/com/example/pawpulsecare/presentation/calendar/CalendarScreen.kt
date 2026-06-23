package com.example.pawpulsecare.presentation.calendar

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.pawpulsecare.R
import com.example.pawpulsecare.core.ui.CollectUiMessages
import com.example.pawpulsecare.core.ui.UiText
import com.example.pawpulsecare.core.ui.components.EmptyState
import com.example.pawpulsecare.core.ui.components.ScreenScaffold
import kotlinx.coroutines.flow.Flow

@Composable
fun CalendarScreen(state: CalendarUiState, messages: Flow<UiText>, onBack: () -> Unit) {
    val snackbarHostState = remember { SnackbarHostState() }
    CollectUiMessages(messages, snackbarHostState)
    ScreenScaffold(
        stringResource(R.string.appointment_calendar),
        stringResource(R.string.month_may_2026),
        Icons.Outlined.CalendarMonth,
        snackbarHostState
    ) {
        CalendarGrid()
        if (state.events.isEmpty() && !state.isLoading) EmptyState(
            stringResource(R.string.empty_calendar_title),
            stringResource(R.string.empty_calendar_body),
            stringResource(R.string.add_record),
            {})
        state.events.forEach { event ->
            Card(Modifier.fillMaxWidth()) {
                Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        Modifier
                            .size(12.dp)
                            .background(MaterialTheme.colorScheme.primary, CircleShape)
                    )
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text(
                            event.title,
                            fontWeight = FontWeight.Bold
                        ); Text(
                        "${event.date} • ${event.time}",
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    }
                    Text(event.type, style = MaterialTheme.typography.labelSmall)
                }
            }
        }
        OutlinedButton(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth()
        ) { Text(stringResource(R.string.manual_continue)) }
    }
}

@Composable
private fun CalendarGrid() {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            repeat(5) { week ->
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    repeat(7) { day ->
                        val value = week * 7 + day + 1
                        Surface(
                            shape = CircleShape,
                            color = if (value == 22) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                            modifier = Modifier.size(36.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    value.toString(),
                                    color = if (value == 22) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
