package com.example.pawpulsecare.presentation.vaccine

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Vaccines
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
import com.example.pawpulsecare.core.ui.components.EmptyState
import com.example.pawpulsecare.core.ui.components.ScreenScaffold
import com.example.pawpulsecare.core.ui.components.VaccineCard
import kotlinx.coroutines.flow.Flow

@Composable
fun VaccineScreen(
    state: VaccineUiState,
    messages: Flow<UiText>,
    onBack: () -> Unit,
    onMarkCompleted: (String) -> Unit
) {
    val snackbarHostState = remember { SnackbarHostState() }
    CollectUiMessages(messages, snackbarHostState)
    ScreenScaffold(
        stringResource(R.string.vaccine_schedule),
        stringResource(R.string.upcoming_vaccines),
        Icons.Outlined.Vaccines,
        snackbarHostState
    ) {
        if (state.isLoading) LinearProgressIndicator(Modifier.fillMaxWidth())
        if (state.vaccines.isEmpty() && !state.isLoading) EmptyState(
            stringResource(R.string.empty_vaccine_title),
            stringResource(R.string.empty_vaccine_body),
            stringResource(R.string.add_vaccine),
            {})
        state.vaccines.forEach { vaccine ->
            VaccineCard(vaccine) { onMarkCompleted(vaccine.id) }
        }
        OutlinedButton(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth()
        ) { Text(stringResource(R.string.manual_continue)) }
    }
}
