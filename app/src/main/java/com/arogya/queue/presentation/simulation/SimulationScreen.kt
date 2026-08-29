package com.arogya.queue.presentation.simulation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.arogya.queue.core.ui.components.AQAIInsightCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SimulationScreen() {
    var opdIncrease by remember { mutableStateOf(0f) }
    var feverCases by remember { mutableStateOf(0f) }

    Scaffold(
        topBar = { TopAppBar(title = { Text("What-If Simulator") }) }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            Text(text = "Simulation Inputs", style = MaterialTheme.typography.titleLarge)
            
            Column {
                Text(text = "OPD Increase: ${opdIncrease.toInt()}%")
                Slider(
                    value = opdIncrease,
                    onValueChange = { opdIncrease = it },
                    valueRange = 0f..100f
                )
            }

            Column {
                Text(text = "Fever Cases: ${feverCases.toInt()}%")
                Slider(
                    value = feverCases,
                    onValueChange = { feverCases = it },
                    valueRange = 0f..100f
                )
            }

            Divider()

            Text(text = "Simulated Impact", style = MaterialTheme.typography.titleLarge)
            
            if (opdIncrease > 30f || feverCases > 50f) {
                AQAIInsightCard(
                    title = "Predicted Shortage",
                    description = "Paracetamol shortage predicted in 3 days due to surge in fever cases.",
                    confidence = 89
                )
            } else {
                Text(text = "Current capacity can handle the simulated load.", color = MaterialTheme.colorScheme.tertiary)
            }
        }
    }
}
