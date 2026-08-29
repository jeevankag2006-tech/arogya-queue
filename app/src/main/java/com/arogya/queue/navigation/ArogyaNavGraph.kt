package com.arogya.queue.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.arogya.queue.presentation.auth.LoginScreen
import com.arogya.queue.presentation.beds.BedScreen
import com.arogya.queue.presentation.city.CityGridScreen
import com.arogya.queue.presentation.dashboard.DashboardScreen
import com.arogya.queue.presentation.opd.QueueScreen
import com.arogya.queue.presentation.patient.PatientJourneyScreen
import com.arogya.queue.presentation.patient.RegistrationScreen
import com.arogya.queue.presentation.pharmacy.PharmacyScreen
import com.arogya.queue.presentation.simulation.SimulationScreen

@Composable
fun ArogyaNavGraph() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = Screen.Login.route
    ) {
        composable(Screen.Login.route) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Screen.Dashboard.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }
        composable(Screen.Dashboard.route) {
            DashboardScreen(
                onNavigateToRegistration = { navController.navigate(Screen.PatientRegistration.route) },
                onNavigateToQueue = { navController.navigate(Screen.Queue.route) },
                onNavigateToBeds = { navController.navigate(Screen.BedManagement.route) },
                onNavigateToPharmacy = { navController.navigate(Screen.Pharmacy.route) },
                onNavigateToCityGrid = { navController.navigate(Screen.CityGrid.route) },
                onNavigateToSimulation = { navController.navigate(Screen.Simulation.route) },
                onNavigateToJourney = { navController.navigate(Screen.PatientJourney.route) }
            )
        }
        composable(Screen.PatientRegistration.route) {
            RegistrationScreen(
                onFinished = { navController.popBackStack() }
            )
        }
        composable(Screen.Queue.route) {
            QueueScreen()
        }
        composable(Screen.BedManagement.route) {
            BedScreen()
        }
        composable(Screen.Pharmacy.route) {
            PharmacyScreen()
        }
        composable(Screen.CityGrid.route) {
            CityGridScreen()
        }
        composable(Screen.Simulation.route) {
            SimulationScreen()
        }
        composable(Screen.PatientJourney.route) {
            PatientJourneyScreen()
        }
    }
}
