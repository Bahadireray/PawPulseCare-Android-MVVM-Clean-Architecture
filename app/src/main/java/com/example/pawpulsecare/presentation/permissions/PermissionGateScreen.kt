package com.example.pawpulsecare.presentation.permissions

import android.Manifest
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CameraAlt
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.NotificationsActive
import androidx.compose.material.icons.outlined.Security
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.pawpulsecare.R
import com.example.pawpulsecare.core.ui.components.ActionCard
import com.example.pawpulsecare.core.ui.components.PawPulseHeader

@Composable
fun PermissionGateScreen(onContinue: () -> Unit) {
    val permissions = buildList {
        add(Manifest.permission.CAMERA)
        add(Manifest.permission.ACCESS_FINE_LOCATION)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) add(Manifest.permission.POST_NOTIFICATIONS)
    }.toTypedArray()
    val launcher =
        rememberLauncherForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { onContinue() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        PawPulseHeader(
            stringResource(R.string.permission_title),
            stringResource(R.string.permission_subtitle),
            Icons.Outlined.Security
        )
        ActionCard(
            stringResource(R.string.permission_notifications),
            stringResource(R.string.permission_notifications_desc),
            Icons.Outlined.NotificationsActive
        ) {}
        ActionCard(
            stringResource(R.string.permission_location),
            stringResource(R.string.permission_location_desc),
            Icons.Outlined.LocationOn
        ) {}
        ActionCard(
            stringResource(R.string.permission_camera),
            stringResource(R.string.permission_camera_desc),
            Icons.Outlined.CameraAlt
        ) {}
        Spacer(Modifier.weight(1f))
        Button(
            onClick = { launcher.launch(permissions) },
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(18.dp)
        ) {
            Text(stringResource(R.string.allow_permissions), fontWeight = FontWeight.Bold)
        }
        OutlinedButton(
            onClick = onContinue,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(18.dp)
        ) {
            Text(stringResource(R.string.continue_without_permissions))
        }
    }
}
