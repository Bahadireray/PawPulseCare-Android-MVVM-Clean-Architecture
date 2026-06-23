package com.example.pawpulsecare.app.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.pawpulsecare.presentation.auth.LoginRoute
import com.example.pawpulsecare.presentation.permissions.PermissionGateRoute
import com.example.pawpulsecare.presentation.home.HomeRoute
import com.example.pawpulsecare.presentation.profile.ProfileRoute
import com.example.pawpulsecare.presentation.vaccine.VaccineRoute
import com.example.pawpulsecare.presentation.calendar.CalendarRoute
import com.example.pawpulsecare.presentation.reminder.ReminderRoute
import com.example.pawpulsecare.presentation.health.HealthRoute
import com.example.pawpulsecare.presentation.weight.WeightRoute
import com.example.pawpulsecare.presentation.emergency.EmergencyRoute
import com.example.pawpulsecare.presentation.passport.PassportRoute
import com.example.pawpulsecare.presentation.sync.SyncRoute

@Composable
fun PawPulseNavGraph() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Routes.LOGIN) {
        composable(Routes.LOGIN) { LoginRoute(onContinue = { navController.navigate(Routes.PERMISSIONS) }) }
        composable(Routes.PERMISSIONS) {
            PermissionGateRoute(onContinue = {
                navController.navigate(
                    Routes.HOME
                ) { popUpTo(Routes.LOGIN) { inclusive = true } }
            })
        }
        composable(Routes.HOME) {
            HomeRoute(
                onProfileClick = { navController.navigate(Routes.profile(it)) },
                onVaccinesClick = { navController.navigate(Routes.vaccines(it)) },
                onCalendarClick = { navController.navigate(Routes.CALENDAR) },
                onRemindersClick = { navController.navigate(Routes.reminders(it)) },
                onHealthClick = { navController.navigate(Routes.health(it)) },
                onWeightClick = { navController.navigate(Routes.weight(it)) },
                onEmergencyClick = { navController.navigate(Routes.EMERGENCY) },
                onPassportClick = { navController.navigate(Routes.passport(it)) },
                onSyncClick = { navController.navigate(Routes.SYNC) }
            )
        }
        petArgComposable(Routes.PROFILE) {
            ProfileRoute(
                onBack = { navController.popBackStack() },
                onPassport = { navController.navigate(Routes.passport(it)) })
        }
        petArgComposable(Routes.VACCINES) { VaccineRoute(onBack = { navController.popBackStack() }) }
        composable(Routes.CALENDAR) { CalendarRoute(onBack = { navController.popBackStack() }) }
        petArgComposable(Routes.REMINDERS) { ReminderRoute(onBack = { navController.popBackStack() }) }
        petArgComposable(Routes.HEALTH) { HealthRoute(onBack = { navController.popBackStack() }) }
        petArgComposable(Routes.WEIGHT) { WeightRoute(onBack = { navController.popBackStack() }) }
        composable(Routes.EMERGENCY) { EmergencyRoute(onBack = { navController.popBackStack() }) }
        petArgComposable(Routes.PASSPORT) { PassportRoute(onBack = { navController.popBackStack() }) }
        composable(Routes.SYNC) { SyncRoute(onBack = { navController.popBackStack() }) }
    }
}

private fun androidx.navigation.NavGraphBuilder.petArgComposable(
    route: String,
    content: @Composable () -> Unit
) {
    composable(
        route = route,
        arguments = listOf(navArgument("petId") { type = NavType.StringType })
    ) { content() }
}
