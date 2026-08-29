package com.arogya.queue.core.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.arogya.queue.domain.model.InventoryStatus
import com.arogya.queue.domain.model.Medicine

@Composable
fun AQMedicineCard(medicine: Medicine) {
    val statusColor = when (medicine.status) {
        InventoryStatus.NORMAL -> MaterialTheme.colorScheme.tertiary
        InventoryStatus.LOW -> MaterialTheme.colorScheme.secondary
        InventoryStatus.CRITICAL, InventoryStatus.OUT_OF_STOCK -> MaterialTheme.colorScheme.error
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium
    ) {
        Row(
            modifier = Modifier.padding(16.dp).fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = medicine.name,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = medicine.genericName,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.outline
                )
            }
            Column(horizontalAlignment = androidx.compose.ui.Alignment.End) {
                Text(
                    text = "${medicine.stock} ${medicine.unit}",
                    style = MaterialTheme.typography.titleSmall,
                    color = statusColor
                )
                Text(
                    text = medicine.status.name,
                    style = MaterialTheme.typography.labelSmall,
                    color = statusColor
                )
            }
        }
    }
}
