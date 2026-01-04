package com.example.campus360.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.campus360.components.RouteStepCard
import com.example.campus360.viewmodel.RouteViewModel
import com.example.campus360.viewmodel.SettingsViewModel
import androidx.compose.ui.res.stringResource
import com.example.campus360.R

@Composable
fun RouteScreen(
    navController: NavController,
    routeId: String?,
    routeVm: RouteViewModel = viewModel(),
    settingsVm: SettingsViewModel = viewModel()
) {
    val context = LocalContext.current

    LaunchedEffect(routeId, settingsVm.preferAccessibleRoutes) {
        routeVm.loadRoute(
            context = context,
            routeId = routeId,
            accessible = settingsVm.preferAccessibleRoutes
        )
    }

    val steps = routeVm.steps
    val currentIndex = routeVm.currentIndex
    val currentStep = routeVm.currentStep()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp)
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { navController.navigateUp() }) {
                Icon(
                    Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back"
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Route: ${routeId ?: ""}",
                style = MaterialTheme.typography.headlineSmall
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        if (steps.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("No route found")
            }
            return@Column
        }

        currentStep?.let {
            RouteStepCard(
                step = it,
                modifier = Modifier.fillMaxWidth()
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        //
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(onClick = { routeVm.prev() }) {
                Text(text = stringResource(R.string.prev))
            }

            Text("${currentIndex + 1} / ${steps.size}")

            Button(onClick = { routeVm.next() }) {
                Text(text = stringResource(R.string.next))
            }
        }


        Spacer(modifier = Modifier.height(12.dp))

        Text(text = stringResource(R.string.all_steps))
        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn {
            itemsIndexed(steps) { idx, step ->
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { routeVm.goto(idx) }
                        .padding(vertical = 6.dp)
                ) {
                    Surface(
                        tonalElevation = if (idx == currentIndex) 4.dp else 0.dp,
                        shape = MaterialTheme.shapes.medium,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "${idx + 1}.",
                                modifier = Modifier.width(30.dp)
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(step.title, style = MaterialTheme.typography.bodyLarge)
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(step.description, style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }
                }
            }
        }
    }
}
