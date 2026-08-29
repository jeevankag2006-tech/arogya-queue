package com.arogya.queue.presentation.dashboard

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.arogya.queue.core.ui.components.AQStatCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    onNavigateToRegistration: () -> Unit,
    onNavigateToQueue: () -> Unit,
    onNavigateToBeds: () -> Unit,
    onNavigateToPharmacy: () -> Unit,
    onNavigateToCityGrid: () -> Unit,
    onNavigateToSimulation: () -> Unit,
    onNavigateToJourney: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Arogya Dashboard") },
                actions = {
                    IconButton(onClick = onNavigateToJourney) {
                        Icon(Icons.Default.Route, contentDescription = "Journey")
                    }
                    IconButton(onClick = onNavigateToSimulation) {
                        Icon(Icons.Default.Analytics, contentDescription = "Simulation")
                    }
                    IconButton(onClick = onNavigateToCityGrid) {
                        Icon(Icons.Default.LocationCity, contentDescription = "City Grid")
                    }
                    IconButton(onClick = { }) {
                        Icon(Icons.Default.Notifications, contentDescription = "Notifications")
                    }
                    IconButton(onClick = { }) {
                        Icon(Icons.Default.AccountCircle, contentDescription = "Profile")
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = true,
                    onClick = { },
                    icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                    label = { Text("Home") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = onNavigateToQueue,
                    icon = { Icon(Icons.Default.List, contentDescription = "OPD") },
                    label = { Text("OPD") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = onNavigateToBeds,
                    icon = { Icon(Icons.Default.Bed, contentDescription = "Beds") },
                    label = { Text("Beds") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = onNavigateToPharmacy,
                    icon = { Icon(Icons.Default.MedicalServices, contentDescription = "Pharmacy") },
                    label = { Text("Pharmacy") }
                )
            }
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = onNavigateToRegistration,
                icon = { Icon(Icons.Default.Add, contentDescription = null) },
                text = { Text("Register Patient") }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Text(
                text = "Hospital Status",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(bottom = 16.dp)
            )
            
            val stats = listOf(
                StatItem("2,847", "Patients Today", Icons.Default.People),
                StatItem("426", "Waiting", Icons.Default.Timer),
                StatItem("8", "Emergency", Icons.Default.Warning),
                StatItem("34 min", "Avg Wait", Icons.Default.Schedule)
            )

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.padding(bottom = 24.dp)
            ) {
                items(stats) { item ->
                    AQStatCard(
                        value = item.value,
                        label = item.label,
                        icon = item.icon
                    )
                }
            }

            Text(
                text = "AI Insights",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            com.arogya.queue.core.ui.components.AQAIInsightCard(
                title = "Lab Bottleneck Detected",
                description = "Laboratory is currently the largest contributor to patient waiting time (90 min).",
                confidence = 94
            )
        }
    }
}

data class StatItem(val value: String, val label: String, val icon: ImageVector)
