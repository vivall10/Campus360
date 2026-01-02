package com.example.campus360.screens

import android.app.Activity
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.campus360.R
import com.example.campus360.util.restartApp
import com.example.campus360.viewmodel.SettingsViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    navController: NavHostController,
    vm: SettingsViewModel
) {
    val context = LocalContext.current
    val activity = context as Activity

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(stringResource(id = R.string.settings))
                },
                navigationIcon = {
                    IconButton(onClick = {
                        navController.popBackStack()
                    }) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(20.dp)
        ) {

            // ---------- Language ----------
            Text(
                text = stringResource(id = R.string.language),
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Button(onClick = {
                    vm.updateLanguage("en")
                    restartApp(activity)
                }) {
                    Text("English")
                }

                Button(onClick = {
                    vm.updateLanguage("sv")
                    restartApp(activity)
                }) {
                    Text("Svenska")
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // ---------- Accessibility ----------
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(stringResource(id = R.string.accessible_routes))
                Spacer(modifier = Modifier.width(8.dp))
                Switch(
                    checked = vm.preferAccessibleRoutes,
                    onCheckedChange = { vm.toggleAccessibility() }
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // ---------- Dark Mode ----------
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(stringResource(id = R.string.dark_mode))
                Spacer(modifier = Modifier.width(8.dp))
                Switch(
                    checked = vm.darkMode,
                    onCheckedChange = { vm.toggleDarkMode() }
                )
            }
        }
    }
}
