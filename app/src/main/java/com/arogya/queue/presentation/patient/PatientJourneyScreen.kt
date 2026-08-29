package com.arogya.queue.presentation.patient

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.arogya.queue.core.ui.components.AQTimelineItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PatientJourneyScreen() {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Patient Journey") }) }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(24.dp)
        ) {
            AQTimelineItem("Registration", "Completed", isDone = true, isCurrent = false, isLast = false)
            AQTimelineItem("Triage", "Completed", isDone = true, isCurrent = false, isLast = false)
            AQTimelineItem("Doctor Consultation", "In Progress", isDone = false, isCurrent = true, isLast = false)
            AQTimelineItem("Laboratory", "Upcoming", isDone = false, isCurrent = false, isLast = false)
            AQTimelineItem("Pharmacy", "Upcoming", isDone = false, isCurrent = false, isLast = false)
            AQTimelineItem("Discharge", "Upcoming", isDone = false, isCurrent = false, isLast = true)
        }
    }
}
