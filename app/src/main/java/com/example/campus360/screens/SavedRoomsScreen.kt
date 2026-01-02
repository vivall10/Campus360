package com.example.campus360.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.campus360.viewmodel.RoomViewModel

@Composable
fun SavedRoomsScreen(
    navController: NavController,
    vm: RoomViewModel = viewModel()
) {
    // ✅ Get Android context
    val context = LocalContext.current

    // ✅ Pass context to ViewModel
    val saved = vm.getSavedRooms(context)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp)
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Start
        ) {
            IconButton(onClick = { navController.navigateUp() }) {
                Icon(
                    Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back"
                )
            }
            Text(
                text = "Saved Rooms",
                style = MaterialTheme.typography.headlineSmall
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        if (saved.isEmpty()) {
            Text("No saved rooms yet.")
            return@Column
        }

        LazyColumn {
            items(saved) { room ->
                ListItem(
                    headlineContent = { Text(room.name) },
                    supportingContent = {
                        Text("${room.building} • Floor ${room.floor}")
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .clickable {
                            navController.navigate("room/${room.id}")
                        }
                )
                HorizontalDivider()
            }
        }
    }
}
