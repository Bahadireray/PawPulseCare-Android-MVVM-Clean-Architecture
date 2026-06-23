package com.example.pawpulsecare.presentation.weight

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.MonitorWeight
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.pawpulsecare.R
import com.example.pawpulsecare.core.ui.CollectUiMessages
import com.example.pawpulsecare.core.ui.UiText
import com.example.pawpulsecare.core.ui.components.ScreenScaffold
import com.example.pawpulsecare.core.ui.components.WeightChart
import kotlinx.coroutines.flow.Flow

@Composable
fun WeightScreen(
    state: WeightUiState,
    messages: Flow<UiText>,
    onBack: () -> Unit,
    onAdd: () -> Unit
) {
    val snackbarHostState = remember { SnackbarHostState() }
    CollectUiMessages(messages, snackbarHostState)
    ScreenScaffold(
        stringResource(R.string.weight_tracking),
        stringResource(R.string.current_weight),
        Icons.Outlined.MonitorWeight,
        snackbarHostState
    ) {
        if (state.isLoading) LinearProgressIndicator(Modifier.fillMaxWidth())
        val last = state.records.lastOrNull()
        Card(Modifier.fillMaxWidth()) {
            Row(Modifier.padding(18.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                Column {
                    Text(
                        stringResource(R.string.current_weight),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    ); Text(
                    "${last?.weight ?: 0.0} ${stringResource(R.string.kg)}",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
                }
                Column {
                    Text(
                        stringResource(R.string.target_weight),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    ); Text(
                    "24.0 ${stringResource(R.string.kg)}",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
                }
            }
        }
        WeightChart(state.records)
        state.records.reversed().forEach { record ->
            Card(Modifier.fillMaxWidth()) {
                Row(
                    Modifier.padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(record.date); Text(
                    "${record.weight} ${stringResource(R.string.kg)}",
                    fontWeight = FontWeight.Bold
                )
                }
            }
        }
        Button(
            onClick = onAdd,
            modifier = Modifier.fillMaxWidth()
        ) { Text(stringResource(R.string.add_record)) }
        OutlinedButton(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth()
        ) { Text(stringResource(R.string.manual_continue)) }
    }
}
