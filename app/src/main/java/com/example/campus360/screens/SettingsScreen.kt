package com.example.campus360.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.Button
import androidx.compose.material3.IconButton
import androidx.compose.material3.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.campus360.viewmodel.SettingsViewModel

@Composable
fun SettingsScreen(navController: NavController, vm: SettingsViewModel = viewModel()) {
    Column(modifier = Modifier.fillMaxSize().padding(12.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Start) {
            IconButton(onClick = { navController.navigateUp() }) {
                Icon( Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
            }
            Text("Settings", style = MaterialTheme.typography.headlineSmall)
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text("Language", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier   =   Modifier.height(8.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick  =  { vm.updateLanguage("en") }) { Text("English ${if (vm.language == "en") "✓" else ""}") }
            Button(onClick  =  { vm.updateLanguage("sv") }) { Text("Swedish ${if (vm.language == "sv") "✓" else ""}") }
        }

        Spacer(modifier =   Modifier.height(16.dp))

        Row(modifier   = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
            Text("Prefer accessible routes")
            Switch(checked = vm.preferAccessibleRoutes, onCheckedChange = { vm.toggleAccessibility() })
        }

        Spacer(modifier    = Modifier.height(16.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
            Text("Dark mode")
            Switch(checked = vm.darkMode, onCheckedChange = { vm.toggleDarkMode() })
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text("About", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier   =    Modifier.height(8.dp))
        Text("Campus360 version 1.0 \nDeveloper: You")
    }
}
