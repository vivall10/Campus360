package com.example.campus360.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.campus360.components.SearchBar
import com.example.campus360.viewmodel.HomeViewModel

@Composable
fun HomeScreen(navController: NavController, vm: HomeViewModel = viewModel()) {
    Column(
        modifier = Modifier
            .padding(20.dp)
            .fillMaxSize()
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Campus360", style = MaterialTheme.typography.headlineSmall)
            IconButton(onClick = { navController.navigate("settings") }) {
                Icon(Icons.Default.Settings, contentDescription = "Settings")
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        SearchBar(
            query = vm.query,
            onQueryChange = { vm.updateQuery(it) },
            onClear = { vm.clearQuery() }
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text("Quick Routes", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(12.dp))

        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(
                onClick = { navController.navigate("route/cafeteria") },
                modifier = Modifier.fillMaxWidth()
            ) { Text("To Cafeteria") }

            Button(
                onClick = { navController.navigate("route/j1620") },
                modifier = Modifier.fillMaxWidth()
            ) { Text("To J1620") }

            Button(
                onClick = { navController.navigate("route/library") },
                modifier = Modifier.fillMaxWidth()
            ) { Text("To Library") }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Search results
        if (vm.results.isNotEmpty()) {
            Text("Search Results", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))

            Column {
                vm.results.forEach { room ->
                    ListItem(
                        headlineContent = { Text(room.name) },
                        supportingContent = { Text("${room.building} • Floor ${room.floor}") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { navController.navigate("room/${room.id}") }
                    )
                    HorizontalDivider()
                }
            }
        }
    }
}
