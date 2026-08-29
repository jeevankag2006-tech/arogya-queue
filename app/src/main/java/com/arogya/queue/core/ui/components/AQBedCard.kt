package com.arogya.queue.core.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.arogya.queue.domain.model.Bed
import com.arogya.queue.domain.model.BedStatus

@Composable
fun AQBedCard(bed: Bed) {
    val statusColor = when (bed.status) {
        BedStatus.AVAILABLE, BedStatus.READY -> MaterialTheme.colorScheme.tertiary
        BedStatus.OCCUPIED -> MaterialTheme.colorScheme.error
        BedStatus.CLEANING -> MaterialTheme.colorScheme.secondary
        else -> MaterialTheme.colorScheme.outline
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = statusColor.copy(alpha = 0.1f)
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = bed.id,
                style = MaterialTheme.typography.titleMedium,
                color = statusColor
            )
            Text(
                text = bed.category.name,
                style = MaterialTheme.typography.bodySmall
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = bed.status.name,
                style = MaterialTheme.typography.labelMedium,
                color = statusColor
            )
            if (bed.hasVentilator) {
                Text(
                    text = "Ventilator Available",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}
