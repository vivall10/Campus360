package com.example.campus360.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.navigation.NavHostController
import com.example.campus360.screens.*

@Composable
fun AppNav() {
    val navController =  rememberNavController()
    NavGraph(navController)
}

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(navController  = navController, startDestination = "splash") {
        composable("splash") { SplashScreen(navController) }
        composable("home") { HomeScreen(navController) }
        composable("settings") { SettingsScreen(navController) }
        composable( "saved") { SavedRoomsScreen(navController) }
        composable("poi/{category}", arguments = listOf(navArgument("category"){ type = NavType.StringType })) { back ->
            val cat = back.arguments?.getString("category")
            POIScreen(navController, cat)
        }
        composable("search/{query}", arguments = listOf(navArgument("query"){ type = NavType.StringType })) { back ->
            val q =  back.arguments?.getString("query") ?: ""
            SearchResultsScreen(navController, q)
        }
        composable("room/{roomId}", arguments = listOf(navArgument("roomId"){ type = NavType.StringType })) { back ->
            val id =  back.arguments?.getString("roomId")
            RoomDetailScreen(navController, id)
        }
        composable("route/{routeId}", arguments = listOf(navArgument("routeId"){ type = NavType.StringType })) { back ->
            val routeId = back.arguments?.getString("routeId")
            RouteScreen(navController, routeId)
        }
    }
}
