package com.example.campus360.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.campus360.viewmodel.POIViewModel

@Composable
fun POIScreen(navController: NavController, category: String?, vm: POIViewModel = viewModel()) {
    LaunchedEffect(category) { vm.load(category) }

    Column(modifier = Modifier.fillMaxSize().padding(12.dp)) {
        Text(text = category ?: "Points of Interest", style = androidx.compose.material3.MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(12.dp))
        LazyColumn {
            items(vm.pois) { poi ->
                ListItem(
                    headlineContent = { Text(poi.title) },
                    supportingContent = {
                        val extra = if (!poi.openingHours.isNullOrBlank()) {
                            " • ${poi.openingHours}"
                        } else ""
                        Text("${poi.description}$extra")
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            navController.navigate("poiDetail/${poi.id}")
                        }
                )
                HorizontalDivider()
            }
        }
    }
}
