package com.example.campus360.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.campus360.viewmodel.RoomViewModel

@Composable
fun RoomDetailScreen(
    navController: NavController,
    roomId: String?,
    vm: RoomViewModel = viewModel()
) {

    val context = LocalContext.current

    LaunchedEffect(roomId) {
        vm.loadRoom(context, roomId)
    }

    val room = vm.room
    val isSaved = vm.isSaved

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp)
    ) {

        // Top bar
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            IconButton(onClick = { navController.navigateUp() }) {
                Icon(
                    Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back"
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = room?.name ?: "Room",
                style = MaterialTheme.typography.headlineSmall
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        if (room == null) {
            Text("Room not found")
            return@Column
        }

        // Room image
        if (room.imageRes != 0) {
            Image(
                painter = painterResource(room.imageRes),
                contentDescription = room.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
        }

        Text(room.description)
        Spacer(modifier = Modifier.height(12.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {

            Button(
                onClick = {
                    // ✅ ID passed directly (no hard coding)
                    navController.navigate("route/${room.id}")
                }
            ) {
                Text("Show route")
            }

            OutlinedButton(onClick = { vm.toggleSave() }) {
                Text(if (isSaved) "Unsave" else "Save")
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            "Accessibility: ${
                if (room.isAccessible) "Accessible"
                else "May contain stairs"
            }"
        )
    }
}
