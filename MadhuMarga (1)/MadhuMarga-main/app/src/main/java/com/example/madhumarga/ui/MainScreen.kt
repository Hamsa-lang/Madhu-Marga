package com.example.madhumarga.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.madhumarga.data.Hive
import com.example.madhumarga.viewmodel.HiveViewModel
import com.example.madhumarga.utils.getHiveAlert
import com.example.madhumarga.ui.theme.HoneyYellow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(viewModel: HiveViewModel, onAddHiveClick: () -> Unit) {

    val hiveList by viewModel.hives.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "🐝 Madhu Marga",
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = HoneyYellow,
                    titleContentColor = Color.Black
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onAddHiveClick,
                containerColor = HoneyYellow
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add Hive", tint = Color.Black)
            }
        }
    ) { padding ->

        if (hiveList.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Text("No hives added yet. Tap + to start!")
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(hiveList) { hive ->
                    HiveCard(
                        hive = hive,
                        onDelete = { viewModel.deleteHive(hive) }
                    )
                }


            }
        }
    }
}

@Composable
fun HiveCard(hive: Hive, onDelete: () -> Unit) {

    val alert = getHiveAlert(hive.activityLevel, hive.queenPresent)

    val cardColor = when (hive.activityLevel) {
        "Low" -> Color(0xFFFFEBEE)   // red
        "High" -> Color(0xFFE8F5E9)  // green
        else -> Color.White
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = cardColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Hive ID: ${hive.hiveId}",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "📍 ${hive.location}",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )

                IconButton(onClick = onDelete) {
                    Icon(Icons.Default.Delete, contentDescription = "Delete", tint = Color.Red)
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("🍯 Honey: ${hive.honeyCollected} kg")
                Text("Activity: ${hive.activityLevel}")
            }

            Text("Queen: ${if (hive.queenPresent) "Present 👑" else "Missing ❌"}")

            Spacer(modifier = Modifier.height(8.dp))

            // 📊 Progress Bar
            LinearProgressIndicator(
                progress = (hive.honeyCollected / 50f).coerceIn(0f, 1f),
                color = HoneyYellow
            )
            Text("Honey Flow Progress")

            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

            // 🚨 Smart Alert
            Text(
                text = alert,
                color = Color.Red,
                fontWeight = FontWeight.Bold
            )

            // 🔥 Status
            Text(
                text = if (hive.activityLevel == "Low") "⚠️ Risk Detected" else "✅ Healthy",
                fontWeight = FontWeight.Medium
            )
        }
    }
}