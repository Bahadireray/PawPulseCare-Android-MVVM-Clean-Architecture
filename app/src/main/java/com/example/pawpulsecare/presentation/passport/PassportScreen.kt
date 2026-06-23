package com.example.pawpulsecare.presentation.passport

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.QrCode
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import com.example.pawpulsecare.core.ui.labelRes
import kotlinx.coroutines.flow.Flow

@Composable
fun PassportScreen(state: PassportUiState, messages: Flow<UiText>, onBack: () -> Unit) {
    val snackbarHostState = remember { SnackbarHostState() }
    CollectUiMessages(messages, snackbarHostState)
    val pet = state.pet
    ScreenScaffold(
        stringResource(R.string.pet_passport),
        stringResource(R.string.passport_subtitle),
        Icons.Outlined.QrCode,
        snackbarHostState
    ) {
        if (pet != null) {
            Card(
                Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(28.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primary.copy(alpha = .10f)
                )
            ) {
                Column(Modifier.padding(22.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(
                        stringResource(pet.displayName.labelRes()),
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text("${pet.breed} • ${pet.ageLabel}")
                    FauxQrCode(Modifier.size(160.dp))
                    Text("${stringResource(R.string.microchip)}: ${pet.microchipNumber}")
                    Text("${stringResource(R.string.allergies)}: ${pet.allergies.joinToString()}")
                    Text("${stringResource(R.string.primary_vet)}: ${pet.primaryVetName}")
                    Text(
                        stringResource(R.string.local_first_note),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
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
private fun FauxQrCode(modifier: Modifier) {
    val primary = MaterialTheme.colorScheme.primary
    Canvas(modifier) {
        val cell = size.width / 9f
        for (x in 0..8) for (y in 0..8) {
            if ((x * y + x + y) % 3 == 0 || (x < 3 && y < 3) || (x > 5 && y > 5)) {
                drawRect(
                    primary,
                    topLeft = androidx.compose.ui.geometry.Offset(x * cell, y * cell),
                    size = androidx.compose.ui.geometry.Size(cell * .78f, cell * .78f)
                )
            }
        }
    }
}
