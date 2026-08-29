package com.arogya.queue.core.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.arogya.queue.domain.model.Hospital
import com.arogya.queue.domain.model.HospitalStatus
import com.arogya.queue.core.ui.theme.SuccessGreen
import com.arogya.queue.core.ui.theme.WarningAmber
import com.arogya.queue.core.ui.theme.CriticalRed

@Composable
fun AQHospitalCard(hospital: Hospital) {
    val statusColor = when (hospital.status) {
        HospitalStatus.GREEN -> SuccessGreen
        HospitalStatus.YELLOW -> WarningAmber
        HospitalStatus.RED -> CriticalRed
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = hospital.name,
                    style = MaterialTheme.typography.titleLarge
                )
                Surface(
                    color = statusColor,
                    shape = MaterialTheme.shapes.small
                ) {
                    Text(
                        text = hospital.status.name,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                StatItem("OPD Wait", "${hospital.opdWaitTime} min")
                StatItem("Beds", hospital.availableBeds.toString())
                StatItem("ICU", "${hospital.icuOccupancy}%")
            }
        }
    }
}

@Composable
private fun StatItem(label: String, value: String) {
    Column {
        Text(text = label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.outline)
        Text(text = value, style = MaterialTheme.typography.titleMedium)
    }
}
