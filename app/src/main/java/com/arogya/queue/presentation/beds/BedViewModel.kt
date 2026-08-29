package com.arogya.queue.presentation.beds

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.arogya.queue.domain.model.Bed
import com.arogya.queue.domain.repository.BedRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class BedViewModel @Inject constructor(
    private val repository: BedRepository
) : ViewModel() {

    val bedsState: StateFlow<List<Bed>> = repository
        .getAllBeds()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
}
