package com.example.campus360.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.campus360.R
import com.example.campus360.components.SearchBar
import com.example.campus360.model.RoomType
import com.example.campus360.viewmodel.HomeViewModel

@Composable
fun HomeScreen(
    navController: NavController,
    vm: HomeViewModel = viewModel()
) {
    Column(
        modifier = Modifier
            .padding(20.dp)
            .fillMaxSize()
    ) {

        // ---------- HEADER ----------
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(stringResource(R.string.app_name), style = MaterialTheme.typography.headlineSmall)

            Row {
                IconButton(onClick = { navController.navigate("settings") }) {
                    Icon(
                        imageVector = Icons.Default.Settings,
                        contentDescription = stringResource(R.string.settings)
                    )
                }

                // SMALL BTH ICON
                Image(
                    painter = painterResource(id = R.drawable.bth),
                    contentDescription = stringResource(R.string.bth_building),
                    modifier = Modifier
                        .size(33.dp)
                        .clickable {
                            // Optional navigation for BTH building
                            navController.navigate("route/bth")
                        },
                    contentScale = ContentScale.Crop
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // ---------- SEARCH ----------
        SearchBar(
            query = vm.query,
            onQueryChange = { vm.updateQuery(it) },
            onClear = { vm.clearQuery() }
        )

        Spacer(modifier = Modifier.height(20.dp))

        // ---------- FILTERS ----------
        Text(stringResource(R.string.filter_room_type), style = MaterialTheme.typography.titleSmall)
        Spacer(modifier = Modifier.height(8.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip(stringResource(R.string.filter_all), vm.selectedType == null) {
                vm.updateFilter(null)
            }
            FilterChip(stringResource(R.string.filter_lecture), vm.selectedType == RoomType.LECTURE) {
                vm.updateFilter(RoomType.LECTURE)
            }
            FilterChip(stringResource(R.string.filter_meeting), vm.selectedType == RoomType.MEETING) {
                vm.updateFilter(RoomType.MEETING)
            }
            FilterChip(stringResource(R.string.filter_lab), vm.selectedType == RoomType.LAB) {
                vm.updateFilter(RoomType.LAB)
            }
        }

        Spacer(modifier = Modifier.height(20.dp))
        when {
            vm.results.isNotEmpty() -> {
                Text(
                    stringResource(R.string.search_results),
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(modifier = Modifier.height(8.dp))

                Column {
                    vm.results.forEach { room ->
                        ListItem(
                            headlineContent = { Text(room.name) },
                            supportingContent = {
                                Text("${room.building} • Floor ${room.floor} • ${room.type}")
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    navController.navigate("room/${room.id}")
                                }
                        )
                        HorizontalDivider()
                    }
                }
            }

            vm.hasSearched -> {
                Text(
                    text = "No room found. Please check the room number.",
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }


        Spacer(modifier = Modifier.height(24.dp))

        // ---------- ROUTE PLANNER ----------
        Text("Enter start and end points:", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(8.dp))

        var start by remember { mutableStateOf("") }
        var destination by remember { mutableStateOf("") }

        OutlinedTextField(
            value = start,
            onValueChange = { start = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Starting point (optional)") },
            singleLine = true
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = destination,
            onValueChange = { destination = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Destination") },
            singleLine = true
        )

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            modifier = Modifier.fillMaxWidth(),
            enabled = destination.isNotBlank(),
            onClick = {
                navController.navigate("route/${destination.trim()}")
            }
        ) {
            Text("Get directions")
        }

        Spacer(modifier = Modifier.height(12.dp))

        // ---------- QUICK ROUTES ----------
        Text(stringResource(R.string.quick_routes), style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(12.dp))

        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = { navController.navigate("route/cafeteria") }
            ) {
                Text(stringResource(R.string.to_cafeteria))
            }

            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = { navController.navigate("route/j1620") }
            ) {
                Text(stringResource(R.string.to_j1620))
            }

            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = { navController.navigate("route/library") }
            ) {
                Text(stringResource(R.string.to_library))
            }
        }

        // ---------- POI BUTTONS ----------
        Spacer(modifier = Modifier.height(24.dp))
        Text("Points of Interest", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(10.dp))

        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = { navController.navigate("poi/") } // All POIs
            ) {
                Text("View All POIs")
            }

            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = { navController.navigate("poi/Cafeteria") }
            ) {
                Text("Cafeterias")
            }

            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = { navController.navigate("poi/Library") }
            ) {
                Text("Libraries")
            }
        }
    }
}

@Composable
fun FilterChip(
    text: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    AssistChip(
        onClick = onClick,
        label = { Text(text) },
        colors = AssistChipDefaults.assistChipColors(
            containerColor =
                if (selected) MaterialTheme.colorScheme.primary
                else MaterialTheme.colorScheme.surface,
            labelColor =
                if (selected) MaterialTheme.colorScheme.onPrimary
                else MaterialTheme.colorScheme.onSurface
        )
    )
}
