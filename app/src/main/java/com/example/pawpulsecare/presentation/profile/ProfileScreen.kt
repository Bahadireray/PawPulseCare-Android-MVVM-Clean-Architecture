package com.example.pawpulsecare.presentation.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Badge
import androidx.compose.material.icons.outlined.QrCode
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
import com.example.pawpulsecare.core.ui.components.PetAvatar
import com.example.pawpulsecare.core.ui.components.ScreenScaffold
import com.example.pawpulsecare.core.ui.labelRes
import kotlinx.coroutines.flow.Flow

@Composable
fun ProfileScreen(
    state: ProfileUiState,
    messages: Flow<UiText>,
    onBack: () -> Unit,
    onPassport: (String) -> Unit
) {
    val snackbarHostState = remember { SnackbarHostState() }
    CollectUiMessages(messages, snackbarHostState)
    val pet = state.pet
    ScreenScaffold(
        stringResource(R.string.pet_profile),
        stringResource(R.string.edit_profile),
        Icons.Outlined.Badge,
        snackbarHostState
    ) {
        if (state.isLoading) LinearProgressIndicator(Modifier.fillMaxWidth())
        if (pet != null) {
            PetAvatar(stringResource(pet.displayName.labelRes()), Modifier.size(96.dp))
            Text(
                stringResource(pet.displayName.labelRes()),
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
            InfoRow(stringResource(R.string.breed), pet.breed)
            InfoRow(stringResource(R.string.age), pet.ageLabel)
            InfoRow(stringResource(R.string.weight), "${pet.weight} ${stringResource(R.string.kg)}")
            InfoRow(stringResource(R.string.microchip), pet.microchipNumber)
            InfoRow(stringResource(R.string.allergies), pet.allergies.joinToString())
            InfoRow(stringResource(R.string.owner), pet.ownerName)
            InfoRow(stringResource(R.string.primary_vet), pet.primaryVetName)
            Button(onClick = { onPassport(pet.id) }, modifier = Modifier.fillMaxWidth()) {
                Icon(Icons.Outlined.QrCode, null)
                Spacer(Modifier.width(8.dp))
                Text(stringResource(R.string.pet_passport))
            }
            OutlinedButton(onClick = onBack, modifier = Modifier.fillMaxWidth()) {
                Text(
                    stringResource(R.string.manual_continue)
                )
            }
        }
    }
}

@Composable
private fun InfoRow(label: String, value: String) {
    Card(Modifier.fillMaxWidth()) {
        Row(Modifier.padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(label, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(value, fontWeight = FontWeight.Bold)
        }
    }
}
