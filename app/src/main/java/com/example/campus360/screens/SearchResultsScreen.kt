package com.example.campus360.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.campus360.data.CampusRepository

@Composable
fun SearchResultsScreen(navController: NavController, query: String) {
    val context = LocalContext.current
    val results = CampusRepository.searchRooms(context, query) // Pass context

    Column(modifier = Modifier.fillMaxSize().padding(12.dp)) {
        if (results.isEmpty()) {
            Text(
                "No matches for \"$query\". Try J1620 or J block.",
                modifier = Modifier.padding(12.dp)
            )
            return@Column
        }

        LazyColumn {
            items(results) { room ->
                ListItem(
                    headlineContent = { Text(room.name) },
                    supportingContent = { Text("${room.building} • Floor ${room.floor}") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .clickable { navController.navigate("room/${room.id}") }
                )
                HorizontalDivider()
            }
        }
    }
}
