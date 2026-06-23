package com.example.pawpulsecare.presentation.emergency

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.LocalHospital
import androidx.compose.material.icons.outlined.Phone
import androidx.compose.material.icons.outlined.Route
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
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
import com.example.pawpulsecare.core.ui.components.StatusChip
import kotlinx.coroutines.flow.Flow

@Composable
fun EmergencyScreen(state: EmergencyUiState, messages: Flow<UiText>, onBack: () -> Unit) {
    val snackbarHostState = remember { SnackbarHostState() }
    CollectUiMessages(messages, snackbarHostState)
    ScreenScaffold(
        stringResource(R.string.emergency_title),
        stringResource(R.string.emergency_subtitle),
        Icons.Outlined.LocalHospital,
        snackbarHostState
    ) {
        if (state.isLoading) LinearProgressIndicator(Modifier.fillMaxWidth())
        state.vets.forEach { vet ->
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        vet.clinicName,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                    StatusChip(
                        if (vet.isOpen) stringResource(R.string.clinic_open) else stringResource(
                            R.string.disabled
                        ), MaterialTheme.colorScheme.primary
                    )
                    Text(vet.address, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text(stringResource(R.string.distance_km, vet.distanceKm.toString()))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Button(onClick = {}) {
                            Icon(
                                Icons.Outlined.Phone,
                                null
                            ); Spacer(Modifier.width(6.dp)); Text(stringResource(R.string.call))
                        }
                        OutlinedButton(onClick = {}) {
                            Icon(Icons.Outlined.Route, null); Spacer(
                            Modifier.width(6.dp)
                        ); Text(stringResource(R.string.route))
                        }
                    }
                }
            }
        }
        OutlinedButton(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth()
        ) { Text(stringResource(R.string.manual_continue)) }
    }
}
