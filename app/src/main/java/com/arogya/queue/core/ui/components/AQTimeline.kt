package com.arogya.queue.core.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AQTimelineItem(
    title: String,
    status: String,
    isDone: Boolean,
    isCurrent: Boolean,
    isLast: Boolean
) {
    Row(modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min)) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                modifier = Modifier
                    .size(16.dp)
                    .background(
                        color = if (isDone) MaterialTheme.colorScheme.tertiary 
                               else if (isCurrent) MaterialTheme.colorScheme.primary 
                               else MaterialTheme.colorScheme.outline,
                        shape = CircleShape
                    )
            )
            if (!isLast) {
                Box(
                    modifier = Modifier
                        .width(2.dp)
                        .weight(1f)
                        .background(MaterialTheme.colorScheme.outline.copy(alpha = 0.5f))
                )
            }
        }
        Spacer(modifier = Modifier.width(16.dp))
        Column(modifier = Modifier.padding(bottom = 24.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = if (isDone || isCurrent) MaterialTheme.colorScheme.onSurface 
                        else MaterialTheme.colorScheme.outline
            )
            Text(
                text = status,
                style = MaterialTheme.typography.bodySmall,
                color = if (isDone) MaterialTheme.colorScheme.tertiary 
                        else if (isCurrent) MaterialTheme.colorScheme.primary 
                        else MaterialTheme.colorScheme.outline
            )
        }
    }
}
