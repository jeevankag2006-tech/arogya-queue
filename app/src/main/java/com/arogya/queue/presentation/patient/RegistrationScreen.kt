package com.arogya.queue.presentation.patient

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegistrationScreen(
    viewModel: RegistrationViewModel = hiltViewModel(),
    onFinished: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()

    if (uiState.registrationSuccess) {
        AlertDialog(
            onDismissRequest = onFinished,
            title = { Text("Registration Successful") },
            text = { Text("Patient has been added to the queue.") },
            confirmButton = {
                TextButton(onClick = onFinished) { Text("OK") }
            }
        )
    }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Patient Registration - Step ${uiState.currentStep}") }) }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            LinearProgressIndicator(
                progress = { uiState.currentStep / 3f },
                modifier = Modifier.fillMaxWidth(),
            )
            
            when (uiState.currentStep) {
                1 -> {
                    OutlinedTextField(
                        value = uiState.name,
                        onValueChange = viewModel::onNameChange,
                        label = { Text("Patient Name") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = uiState.age,
                        onValueChange = viewModel::onAgeChange,
                        label = { Text("Age") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
                2 -> {
                    OutlinedTextField(
                        value = uiState.phone,
                        onValueChange = viewModel::onPhoneChange,
                        label = { Text("Phone Number") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
                3 -> {
                    OutlinedTextField(
                        value = uiState.symptoms,
                        onValueChange = viewModel::onSymptomsChange,
                        label = { Text("Symptoms") },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 3
                    )
                }
            }

            Spacer(modifier = Modifier.weight(1f))
            
            Button(
                onClick = viewModel::nextStep,
                modifier = Modifier.fillMaxWidth(),
                enabled = !uiState.isRegistering
            ) {
                if (uiState.isRegistering) {
                    CircularProgressIndicator(color = MaterialTheme.colorScheme.onPrimary)
                } else {
                    Text(if (uiState.currentStep < 3) "Next" else "Register")
                }
            }
        }
    }
}
