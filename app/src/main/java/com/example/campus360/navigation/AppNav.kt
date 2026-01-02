package com.example.campus360.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.navigation.NavHostController
import com.example.campus360.screens.*
import com.example.campus360.viewmodel.SettingsViewModel

@Composable
fun AppNav() {
    val navController = rememberNavController()
    NavGraph(navController)
}

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(navController = navController, startDestination = "splash") {

        composable("splash") { SplashScreen(navController) }

        composable("home") { HomeScreen(navController) }

        composable("settings") {
            val settingsVM: SettingsViewModel = viewModel()
            SettingsScreen(navController, settingsVM)
        }

        composable("saved") { SavedRoomsScreen(navController) }

        // POI Screen with category argument
        composable(
            "poi/{category}",
            arguments = listOf(navArgument("category") { type = NavType.StringType })
        ) { backStackEntry ->
            val cat = backStackEntry.arguments?.getString("category")
            POIScreen(cat) // navController removed from POIScreen
        }

        composable(
            "search/{query}",
            arguments = listOf(navArgument("query") { type = NavType.StringType })
        ) { backStackEntry ->
            val q = backStackEntry.arguments?.getString("query") ?: ""
            SearchResultsScreen(navController, q)
        }

        composable(
            "room/{roomId}",
            arguments = listOf(navArgument("roomId") { type = NavType.StringType })
        ) { backStackEntry ->
            val roomId = backStackEntry.arguments?.getString("roomId")
            RoomDetailScreen(navController, roomId)
        }

        composable(
            "route/{routeId}",
            arguments = listOf(navArgument("routeId") { type = NavType.StringType })
        ) { backStackEntry ->
            val routeId = backStackEntry.arguments?.getString("routeId")
            RouteScreen(navController, routeId)
        }
    }
}
