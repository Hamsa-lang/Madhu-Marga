package com.example.madhumarga.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun FloraScreen() {

    val floraList = listOf(
        "January – Mustard 🌼",
        "February – Sunflower 🌻",
        "March – Neem 🌿",
        "April – Mango 🌳",
        "May – Coconut 🌴",
        "June – Eucalyptus 🌱",
        "July – Tulsi 🌿",
        "August – Banana 🌴",
        "September – Guava 🌳",
        "October – Cotton 🌾",
        "November – Sesame 🌱",
        "December – Wildflowers 🌸"
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                text = "🌼 Flora Calendar",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
        }

        items(floraList) { item ->
            Card {
                Text(
                    text = item,
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
    }
}