package com.arogya.queue.presentation.beds

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.arogya.queue.core.ui.components.AQBedCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BedScreen(
    viewModel: BedViewModel = hiltViewModel()
) {
    val beds by viewModel.bedsState.collectAsState()

    Scaffold(
        topBar = { TopAppBar(title = { Text("Bed Management") }) }
    ) { padding ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.padding(padding).fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(beds) { bed ->
                AQBedCard(bed = bed)
            }
        }
    }
}
