package com.example.madhumarga.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.madhumarga.data.Hive
import com.example.madhumarga.viewmodel.HiveViewModel
import com.example.madhumarga.ui.theme.HoneyYellow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddHiveScreen(viewModel: HiveViewModel, onBack: () -> Unit) {

    var location by remember { mutableStateOf("") }
    var honey by remember { mutableStateOf("") }
    var queenPresent by remember { mutableStateOf(false) }
    var activityLevel by remember { mutableStateOf("Normal") }
    var errorText by remember { mutableStateOf("") }
    var hiveId by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Add New Hive") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = HoneyYellow
                )
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = hiveId,
                onValueChange = { hiveId = it },
                label = { Text("Hive ID") },
                modifier = Modifier.fillMaxWidth()
            )

            // 📍 LOCATION
            OutlinedTextField(
                value = location,
                onValueChange = {
                    location = it
                    errorText = ""
                },
                label = { Text("Location") },
                modifier = Modifier.fillMaxWidth()
            )

            // 🍯 HONEY INPUT
            OutlinedTextField(
                value = honey,
                onValueChange = {
                    honey = it.filter { ch -> ch.isDigit() } // allow only numbers
                },
                label = { Text("Honey Collected (kg)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            // 👑 QUEEN CHECK
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                    checked = queenPresent,
                    onCheckedChange = { queenPresent = it }
                )
                Text("Queen Present")
            }

            // 📊 ACTIVITY LEVEL
            Text("Activity Level", style = MaterialTheme.typography.labelLarge)

            val activities = listOf("Low", "Normal", "High")

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                activities.forEach { level ->
                    FilterChip(
                        selected = activityLevel == level,
                        onClick = { activityLevel = level },
                        label = { Text(level) }
                    )
                }
            }

            // ❗ ERROR MESSAGE
            if (errorText.isNotEmpty()) {
                Text(text = errorText, color = MaterialTheme.colorScheme.error)
            }

            Spacer(modifier = Modifier.weight(1f))

            // 🔘 SAVE BUTTON
            Button(
                onClick = {

                    // 🔒 VALIDATION
                    if (location.isBlank()) {
                        errorText = "Please enter location"
                        return@Button
                    }

                    val honeyValue = honey.toIntOrNull() ?: 0

                    val newHive = Hive(
                        hiveId = hiveId,
                        location = location,
                        queenPresent = queenPresent,
                        activityLevel = activityLevel,
                        honeyCollected = honeyValue
                    )

                    viewModel.addHive(newHive)
                    // ✅ ADD THIS (for history)

                    // ✅ Go back safely
                    onBack()
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = HoneyYellow
                ),
                enabled = location.isNotBlank()
            ) {
                Text("Save Hive", color = MaterialTheme.colorScheme.onPrimary)
            }
        }
    }
}