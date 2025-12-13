package com.example.campus360.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.material3.IconButton
import androidx.compose.material3.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.campus360.viewmodel.RoomViewModel

@Composable
fun SavedRoomsScreen(navController: NavController, vm: RoomViewModel = viewModel()) {
    val saved  =  vm.getSavedRooms()
    Column(modifier   =  Modifier.fillMaxSize().padding(12.dp)) {
        Row(modifier  =  Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Start) {
            IconButton(onClick = { navController.navigateUp() }) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
            }
            Text( "Saved Rooms", style = androidx.compose.material3.MaterialTheme.typography.headlineSmall)
        }
        Spacer(modifier  =   Modifier.height(12.dp))
        if (saved.isEmpty()) {
            Text( "No saved rooms yet.")
            return@Column
        }
        LazyColumn {
            items(saved) { room ->
                ListItem(
                    headlineContent =   {    Text(room.name) },
                    supportingContent   = {   Text("${room.building} • Floor ${room.floor}") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical   =   4.dp)
                        .clickable { navController.navigate("room/${room.id}") }
                )
                HorizontalDivider()
            }
        }
    }
}
