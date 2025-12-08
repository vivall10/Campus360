package com.example.campus360.data

import com.example.campus360.R
import com.example.campus360.model.POI
import com.example.campus360.model.Room
import com.example.campus360.model.RouteStep

object CampusRepository {

    // Rooms
    private val rooms = listOf(
        Room(
            id = "J1620",
            building = "J Block",
            floor = 1,
            name = "J1620",
            description = "Lecture hall J1620. Follow internal corridors in J block.",
            isAccessible = true,
            imageRes = R.drawable.j1620_room
        ),
        Room(
            id = "C101",
            building = "C Block",
            floor = 1,
            name = "C101",
            description = "Example room in C Block.",
            isAccessible = false,
            imageRes = R.drawable.c_block
        )
        // add more rooms as needed
    )

    fun searchRooms(query: String): List<Room> {
        val q = query.trim().lowercase()
        if (q.isEmpty()) return emptyList()
        return rooms.filter {
            it.id.lowercase().contains(q) ||
                    it.name.lowercase().contains(q) ||
                    it.description.lowercase().contains(q) ||
                    it.building.lowercase().contains(q)
        }
    }

    fun getRoomById(id: String): Room? = rooms.find { it.id == id }

    // POIs
    private val pois = listOf(
        POI("cafeteria", "Main Cafeteria", "Cafeteria", "Central student cafeteria", "08:00 - 15:00", "Busy at lunch"),
        POI("library", "Main Library", "Library", "Campus library with study areas", "08:00 - 22:00", "Quiet midday"),
        POI("study_room", "Study Room A", "Meeting Room", "Small group study room", null, "Moderate")
    )

    fun listPOIs(category: String? = null): List<POI> {
        return if (category.isNullOrBlank()) pois else pois.filter { it.category.equals(category, ignoreCase = true) }
    }

    // ROUTES: the three routes you specified (C block -> cafeteria / J1620 / Library)
    fun getRoute(routeId: String, accessible: Boolean = false): List<RouteStep> {
        // Note: accessible parameter can be used to return alternate steps if implemented
        return when(routeId) {
            "cafeteria" -> getRouteToCafeteria()
            "j1620" -> getRouteToJ1620()
            "library" -> getRouteToLibrary()
            else -> emptyList()
        }
    }

    private fun getRouteToCafeteria(): List<RouteStep> = listOf(
        RouteStep("C Block", "Begin from the main C Block entrance.", R.drawable.c_block),
        RouteStep("C Block side street", "Walk along the C Block side street.", R.drawable.c_block_side_street),
        RouteStep("C Block entry point", "Continue to the C Block entry point.", R.drawable.c_block_to_entry_point),
        RouteStep("Enter J Block", "Go inside J Block building.", R.drawable.j_block),
        RouteStep("Cafeteria entrance (inside)", "Move to the cafeteria entrance from inside J Block.", R.drawable.cafeteria_entrance_from_inside),
        RouteStep("Cafeteria", "You have arrived at the cafeteria.", R.drawable.cafeteria)
    )

    private fun getRouteToJ1620(): List<RouteStep> = listOf(
        RouteStep("C Block", "Begin from the main C Block entrance.", R.drawable.c_block),
        RouteStep("C Block side street", "Walk along the C Block side street.", R.drawable.c_block_side_street),
        RouteStep("C Block entry point", "Continue to the C Block entry point.", R.drawable.c_block_to_entry_point),
        RouteStep("Enter J Block", "Go inside J Block building.", R.drawable.j_block),
        RouteStep("J1620 Room", "Locate room J1620 inside J Block.", R.drawable.j1620_room)
    )

    private fun getRouteToLibrary(): List<RouteStep> = listOf(
        RouteStep("C Block", "Begin from the main C Block entrance.", R.drawable.c_block),
        RouteStep("C Block side street", "Walk along the C Block side street.", R.drawable.c_block_side_street),
        RouteStep("C Block entry point", "Continue to the C Block entry point.", R.drawable.c_block_to_entry_point),
        RouteStep("Enter J Block", "Go inside J Block building.", R.drawable.j_block),
        RouteStep("Cafeteria entrance (inside)", "Move toward the cafeteria entrance corridor inside J Block.", R.drawable.cafeteria_entrance_from_inside),
        RouteStep("Stairs to library", "Use the stairs to go up from cafeteria level to library level.", R.drawable.downfloor_to_up_stairs_library),
        RouteStep("Library - first floor", "Walk along the first floor corridor of the library.", R.drawable.library_first_floor),
        RouteStep("Before side way", "Proceed before the library sideway.", R.drawable.library_before_side_way),
        RouteStep("Library entrance 1st floor", "You have reached the library entrance.", R.drawable.library_entrance1st_floor)
    )
}
