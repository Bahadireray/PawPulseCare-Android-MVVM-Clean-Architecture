package com.example.pawpulsecare.presentation.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Badge
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.Event
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.LocalHospital
import androidx.compose.material.icons.outlined.MedicalServices
import androidx.compose.material.icons.outlined.MonitorWeight
import androidx.compose.material.icons.outlined.Pets
import androidx.compose.material.icons.outlined.QrCode
import androidx.compose.material.icons.outlined.Vaccines
import androidx.compose.material.icons.outlined.WarningAmber
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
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
import com.example.pawpulsecare.core.ui.components.ActionCard
import com.example.pawpulsecare.core.ui.components.AppointmentCard
import com.example.pawpulsecare.core.ui.components.EmptyState
import com.example.pawpulsecare.core.ui.components.PawPulseHeader
import com.example.pawpulsecare.core.ui.components.PetSwitchRow
import com.example.pawpulsecare.core.ui.components.ReminderCard
import com.example.pawpulsecare.core.ui.components.StatusChip
import com.example.pawpulsecare.core.ui.components.VaccineCard
import com.example.pawpulsecare.core.ui.components.WeightChart
import kotlinx.coroutines.flow.Flow

@Composable
fun HomeScreen(
    state: HomeUiState,
    messages: Flow<UiText>,
    onPetSelected: (String) -> Unit,
    onProfileClick: (String) -> Unit,
    onVaccinesClick: (String) -> Unit,
    onCalendarClick: () -> Unit,
    onRemindersClick: (String) -> Unit,
    onHealthClick: (String) -> Unit,
    onWeightClick: (String) -> Unit,
    onEmergencyClick: () -> Unit,
    onPassportClick: (String) -> Unit,
    onSyncClick: () -> Unit
) {
    val snackbarHostState = remember { SnackbarHostState() }
    CollectUiMessages(messages, snackbarHostState)
    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = true,
                    onClick = {},
                    icon = { Icon(Icons.Outlined.Home, null) },
                    label = { Text(stringResource(R.string.bottom_home)) })
                NavigationBarItem(
                    selected = false,
                    onClick = onCalendarClick,
                    icon = { Icon(Icons.Outlined.CalendarMonth, null) },
                    label = { Text(stringResource(R.string.bottom_calendar)) })
                NavigationBarItem(
                    selected = false,
                    onClick = { state.selectedPet?.id?.let(onHealthClick) },
                    icon = { Icon(Icons.Outlined.MedicalServices, null) },
                    label = { Text(stringResource(R.string.bottom_health)) })
                NavigationBarItem(
                    selected = false,
                    onClick = onEmergencyClick,
                    icon = { Icon(Icons.Outlined.WarningAmber, null) },
                    label = { Text(stringResource(R.string.bottom_emergency)) })
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                PawPulseHeader(
                    stringResource(R.string.dashboard_title),
                    stringResource(R.string.dashboard_subtitle),
                    Icons.Outlined.Pets
                )
            }
            if (state.isLoading) {
                item { LinearProgressIndicator(Modifier.fillMaxWidth()) }
            } else if (state.selectedPet == null) {
                item {
                    EmptyState(
                        stringResource(R.string.empty_pet_title),
                        stringResource(R.string.empty_pet_body),
                        stringResource(R.string.add_record),
                        {})
                }
            } else {
                val pet = state.selectedPet
                item { PetSwitchRow(state.pets, pet.id, onPetSelected) }
                item {
                    Row(
                        Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        ActionCard(
                            stringResource(R.string.pet_profile),
                            pet.breed,
                            Icons.Outlined.Badge,
                            Modifier.weight(1f)
                        ) { onProfileClick(pet.id) }
                        ActionCard(
                            stringResource(R.string.pet_passport),
                            stringResource(R.string.offline_ready),
                            Icons.Outlined.QrCode,
                            Modifier.weight(1f)
                        ) { onPassportClick(pet.id) }
                    }
                }
                item {
                    SectionTitle(stringResource(R.string.quick_actions))
                    Row(
                        Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        ActionCard(
                            stringResource(R.string.add_vaccine),
                            stringResource(R.string.vaccine_schedule),
                            Icons.Outlined.Vaccines,
                            Modifier.weight(1f)
                        ) { onVaccinesClick(pet.id) }
                        ActionCard(
                            stringResource(R.string.add_appointment),
                            stringResource(R.string.appointment_calendar),
                            Icons.Outlined.Event,
                            Modifier.weight(1f)
                        ) { onCalendarClick() }
                    }
                }
                item {
                    Row(
                        Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        ActionCard(
                            stringResource(R.string.add_weight),
                            stringResource(R.string.weight_tracking),
                            Icons.Outlined.MonitorWeight,
                            Modifier.weight(1f)
                        ) { onWeightClick(pet.id) }
                        ActionCard(
                            stringResource(R.string.emergency_vet),
                            stringResource(R.string.emergency_subtitle),
                            Icons.Outlined.LocalHospital,
                            Modifier.weight(1f)
                        ) { onEmergencyClick() }
                    }
                }
                item {
                    SectionTitle(stringResource(R.string.upcoming_vaccines))
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        state.vaccines.take(3)
                            .forEach { VaccineCard(it) { onVaccinesClick(pet.id) } }
                    }
                }
                item {
                    SectionTitle(stringResource(R.string.upcoming_appointments))
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        state.appointments.take(
                            2
                        ).forEach { AppointmentCard(it) }
                    }
                }
                item {
                    SectionTitle(stringResource(R.string.daily_reminders))
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        state.reminders.take(
                            2
                        ).forEach { ReminderCard(it) {} }
                    }
                }
                item {
                    WeightChart(state.weightRecords)
                }
                item {
                    Card(
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.10f)
                        )
                    ) {
                        Column(Modifier.padding(18.dp)) {
                            Text(
                                stringResource(R.string.care_insights),
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                stringResource(R.string.insight_body),
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
                item {
                    Card(
                        Modifier
                            .fillMaxWidth()
                            .clickable(onClick = onSyncClick),
                        shape = RoundedCornerShape(20.dp)
                    ) {
                        Row(
                            Modifier.padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                stringResource(R.string.sync_waiting),
                                fontWeight = FontWeight.Bold
                            )
                            StatusChip(
                                state.syncCount.toString(),
                                MaterialTheme.colorScheme.secondary
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SectionTitle(title: String) {
    Text(
        title,
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(bottom = 8.dp)
    )
}
