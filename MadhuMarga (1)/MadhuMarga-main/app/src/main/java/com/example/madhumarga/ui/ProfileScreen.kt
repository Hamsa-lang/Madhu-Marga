package com.example.madhumarga.ui

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.madhumarga.viewmodel.HiveViewModel
import com.example.madhumarga.ui.theme.HoneyYellow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    name: String,
    email: String,
    viewModel: HiveViewModel
) {

    val hiveList by viewModel.hives.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Profile") },
                actions = {
                    IconButton(onClick = { /* future edit */ }) {
                        Icon(Icons.Default.Edit, contentDescription = "Edit Profile")
                    }
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // 👤 PROFILE ICON
            Box(
                modifier = Modifier
                    .size(120.dp)
                    .clip(CircleShape)
                    .border(2.dp, HoneyYellow, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    Icons.Default.Person,
                    contentDescription = null,
                    modifier = Modifier.size(80.dp),
                    tint = HoneyYellow
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // 👤 NAME
            Text(
                text = name.ifBlank { "Beekeeper Name" },
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "🐝 Beekeeper Profile",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(32.dp))

            // 📦 INFO CARD
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(6.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {

                    ProfileInfoRow("Email", email.ifBlank { "Not provided" })

                    HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

                    HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

                    ProfileInfoRow("Total Hives", "${hiveList.size}")

                    HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

                    ProfileInfoRow(
                        "Total Honey",
                        "${hiveList.sumOf { it.honeyCollected }} kg"
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // 🚪 LOGOUT BUTTON
            Button(
                onClick = { /* TODO: handle logout */ },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Logout", color = Color.White)
            }
        }
    }
}

@Composable
fun ProfileInfoRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, style = MaterialTheme.typography.labelLarge)
        Text(value, style = MaterialTheme.typography.bodyLarge)
    }
}