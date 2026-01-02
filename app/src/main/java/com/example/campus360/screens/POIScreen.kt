package com.example.campus360.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.campus360.viewmodel.POIViewModel

@Composable
fun POIScreen(
    category: String?,
    vm: POIViewModel = viewModel()
) {
    // Load POIs for the category
    LaunchedEffect(category) { vm.load(category ?: "All") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp)
    ) {
        // Screen title
        Text(
            text = category ?: "Points of Interest",
            style = androidx.compose.material3.MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(12.dp))

        LazyColumn {
            items(vm.pois) { poi ->
                ListItem(
                    headlineContent = { Text(poi.title) },
                    supportingContent = {
                        val extra = if (!poi.openingHours.isNullOrBlank()) " • ${poi.openingHours}" else ""
                        Text("${poi.description}$extra")
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            // Optional: navigate to POI detail screen in future
                        }
                )
                HorizontalDivider()
            }
        }
    }
}
