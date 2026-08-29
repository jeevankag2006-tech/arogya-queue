package com.arogya.queue.presentation.opd

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.arogya.queue.domain.model.QueueToken
import com.arogya.queue.domain.repository.QueueRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class QueueViewModel @Inject constructor(
    private val repository: QueueRepository
) : ViewModel() {

    val queueState: StateFlow<List<QueueToken>> = repository
        .getQueueForDepartment("General Medicine")
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
}
