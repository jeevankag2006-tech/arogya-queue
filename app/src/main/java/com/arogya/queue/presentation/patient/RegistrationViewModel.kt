package com.arogya.queue.presentation.patient

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.arogya.queue.domain.model.Patient
import com.arogya.queue.domain.repository.PatientRepository
import com.arogya.queue.domain.repository.QueueRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class RegistrationUiState(
    val currentStep: Int = 1,
    val name: String = "",
    val age: String = "",
    val gender: String = "",
    val phone: String = "",
    val symptoms: String = "",
    val isRegistering: Boolean = false,
    val registrationSuccess: Boolean = false
)

@HiltViewModel
class RegistrationViewModel @Inject constructor(
    private val queueRepository: QueueRepository,
    private val patientRepository: PatientRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(RegistrationUiState())
    val uiState: StateFlow<RegistrationUiState> = _uiState.asStateFlow()

    fun onNameChange(name: String) { _uiState.value = _uiState.value.copy(name = name) }
    fun onAgeChange(age: String) { _uiState.value = _uiState.value.copy(age = age) }
    fun onGenderChange(gender: String) { _uiState.value = _uiState.value.copy(gender = gender) }
    fun onPhoneChange(phone: String) { _uiState.value = _uiState.value.copy(phone = phone) }
    fun onSymptomsChange(symptoms: String) { _uiState.value = _uiState.value.copy(symptoms = symptoms) }

    fun nextStep() {
        if (_uiState.value.currentStep < 3) {
            _uiState.value = _uiState.value.copy(currentStep = _uiState.value.currentStep + 1)
        } else {
            registerPatient()
        }
    }

    private fun registerPatient() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isRegistering = true)
            
            val patient = Patient(
                id = "",
                name = _uiState.value.name,
                age = _uiState.value.age.toIntOrNull() ?: 0,
                gender = _uiState.value.gender,
                phone = _uiState.value.phone,
                symptoms = listOf(_uiState.value.symptoms)
            )

            // Save to MongoDB via Backend
            val success = patientRepository.registerPatient(patient)
            
            if (success) {
                // Also add to local queue for demo
                queueRepository.generateToken("P123", "General Medicine")
                _uiState.value = _uiState.value.copy(registrationSuccess = true)
            }
            _uiState.value = _uiState.value.copy(isRegistering = false)
        }
    }
}
