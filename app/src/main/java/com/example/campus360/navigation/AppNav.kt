package com.example.campus360.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.campus360.data.CampusRepository
import com.example.campus360.screens.*
import com.example.campus360.viewmodel.SettingsViewModel
import androidx.compose.ui.res.stringResource

@Composable
fun AppNav() {
    val navController = rememberNavController()
    NavGraph(navController)
}

@Composable
fun NavGraph(navController: NavHostController) {

    NavHost(
        navController = navController,
        startDestination = "splash"
    ) {

        // ---------------- SPLASH ----------------
        composable("splash") {
            SplashScreen(navController)
        }

        // ---------------- HOME ----------------
        composable("home") {
            HomeScreen(navController)
        }

        // ---------------- SETTINGS ----------------
        composable("settings") {
            val settingsVM: SettingsViewModel = viewModel()
            SettingsScreen(navController, settingsVM)
        }

        // ---------------- SAVED ----------------
        composable("saved") {
            SavedRoomsScreen(navController)
        }

        // ---------------- POI ----------------
        composable(
            route = "poi/{category}",
            arguments = listOf(navArgument("category") { type = NavType.StringType })
        ) { backStackEntry ->
            val category = backStackEntry.arguments?.getString("category")
            POIScreen(category)
        }

        // ---------------- SEARCH ----------------
        composable(
            route = "search/{query}",
            arguments = listOf(navArgument("query") { type = NavType.StringType })
        ) { backStackEntry ->
            val query = backStackEntry.arguments?.getString("query") ?: ""
            SearchResultsScreen(navController, query)
        }

        // ---------------- ROOM DETAIL ----------------
        composable(
            route = "room/{roomId}",
            arguments = listOf(navArgument("roomId") { type = NavType.StringType })
        ) { backStackEntry ->
            val roomId = backStackEntry.arguments?.getString("roomId")
            RoomDetailScreen(navController, roomId)
        }

        // ---------------- EXISTING ROUTE (UNCHANGED) ----------------
        composable(
            route = "route/{routeId}",
            arguments = listOf(navArgument("routeId") { type = NavType.StringType })
        ) { backStackEntry ->
            val routeId = backStackEntry.arguments?.getString("routeId")
            RouteScreen(navController, routeId)
        }



        }
    }

