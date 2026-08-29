package com.arogya.queue.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Login : Screen("login")
    object Dashboard : Screen("dashboard")
    object PatientRegistration : Screen("registration")
    object Queue : Screen("queue")
    object Triage : Screen("triage")
    object PatientJourney : Screen("journey")
    object BedManagement : Screen("beds")
    object CityGrid : Screen("city_grid")
    object Pharmacy : Screen("pharmacy")
    object Simulation : Screen("simulation")
}
