package com.example.campus360.data

import android.content.Context
import com.example.campus360.R
import com.example.campus360.model.POI
import com.example.campus360.model.Room
import com.example.campus360.model.RoomType
import com.example.campus360.model.RouteStep

object CampusRepository {

    // ---------------------- ROOMS ----------------------
    fun getRooms(context: Context): List<Room> {
        val placeholder = R.drawable.placeholder
        val placeholderDesc = "Description not available"

        return listOf(
            // ---------- Lecture Rooms ----------
            Room("J1620", "J Block", 1, "J1620", context.getString(R.string.room_j1620_desc), true, RoomType.LECTURE, R.drawable.j1620_room),
            Room("J1630", "J Block", 1, "J1630", placeholderDesc, true, RoomType.LECTURE, placeholder),
            Room("J1640", "J Block", 1, "J1640", placeholderDesc, true, RoomType.LECTURE, placeholder),
            Room("J1650", "J Block", 1, "J1650", placeholderDesc, true, RoomType.LECTURE, placeholder),
            Room("J1660", "J Block", 1, "J1660", placeholderDesc, true, RoomType.LECTURE, placeholder),

            // ---------- Meeting Rooms ----------
            Room("J1329", "J Block", 1, "J1329", placeholderDesc, false, RoomType.MEETING, placeholder),
            Room("J1372", "J Block", 1, "J1372", placeholderDesc, false, RoomType.MEETING, placeholder),
            Room("J1638", "J Block", 1, "J1638", placeholderDesc, true, RoomType.MEETING, placeholder),

            // ---------- Lab Rooms ----------
            Room("H320", "H Block", 3, "H320", placeholderDesc, true, RoomType.LAB, placeholder),
            Room("H321", "H Block", 3, "H321", placeholderDesc, true, RoomType.LAB, placeholder),
            Room("A230", "A Block", 2, "A230", placeholderDesc, true, RoomType.LAB, placeholder),
            Room("J320", "J Block", 3, "J320", placeholderDesc, true, RoomType.LAB, placeholder),

            // ---------- Existing Room ----------
            Room("C101", "C Block", 1, "C101", context.getString(R.string.room_c101_desc), false, RoomType.MEETING, R.drawable.c_block)
        )
    }

    fun searchRooms(context: Context, query: String, type: RoomType? = null): List<Room> {
        val rooms = getRooms(context)
        val q = query.trim().lowercase()
        if (q.isEmpty()) return emptyList()

        return rooms.filter { room ->
            val matchesQuery =
                room.id.lowercase().contains(q) ||
                        room.name.lowercase().contains(q) ||
                        room.description.lowercase().contains(q) ||
                        room.building.lowercase().contains(q)

            val matchesType = type == null || room.type == type
            matchesQuery && matchesType
        }
    }

    fun getRoomById(context: Context, id: String): Room? {
        return getRooms(context).find { it.id.equals(id, ignoreCase = true) }
    }

    // ---------------------- POIs ----------------------
    fun listPOIs(context: Context, category: String? = null): List<POI> {
        val allPOIs = listOf(
            POI("cafeteria",
                context.getString(R.string.poi_cafeteria_title),
                context.getString(R.string.poi_cafeteria_type),
                context.getString(R.string.poi_cafeteria_description),
                context.getString(R.string.poi_cafeteria_hours),
                context.getString(R.string.poi_cafeteria_notes)
            ),
            POI("library",
                context.getString(R.string.poi_library_title),
                context.getString(R.string.poi_library_type),
                context.getString(R.string.poi_library_description),
                context.getString(R.string.poi_library_hours),
                context.getString(R.string.poi_library_notes)
            ),
            POI("study_room",
                context.getString(R.string.poi_study_room_title),
                context.getString(R.string.poi_study_room_type),
                context.getString(R.string.poi_study_room_description),
                context.getString(R.string.poi_study_room_hours),
                context.getString(R.string.poi_study_room_notes)
            )
        )

        return if (category.isNullOrBlank()) {
            allPOIs
        } else {
            allPOIs.filter { it.category.equals(category, ignoreCase = true) }
        }
    }

    // ---------------------- ROUTES ----------------------
    fun getRoute(context: Context, routeId: String, accessible: Boolean = false): List<RouteStep> =
        when (routeId.lowercase()) {
            "cafeteria" -> getRouteToCafeteria(context)
            "j1620" -> getRouteToJ1620(context)
            "library" -> getRouteToLibrary(context)
            "j1630" -> getRouteToRoom(context, "J1630")
            "j1640" -> getRouteToRoom(context, "J1640")
            "j1650" -> getRouteToRoom(context, "J1650")
            "j1660" -> getRouteToRoom(context, "J1660")
            "j1329" -> getRouteToRoom(context, "J1329")
            "j1372" -> getRouteToRoom(context, "J1372")
            "j1638" -> getRouteToRoom(context, "J1638")
            "h320" -> getRouteToRoom(context, "H320")
            "h321" -> getRouteToRoom(context, "H321")
            "a230" -> getRouteToRoom(context, "A230")
            "j320" -> getRouteToRoom(context, "J320")
            else -> emptyList()
        }

    // Generic fake route for new rooms
    private fun getRouteToRoom(context: Context, roomId: String): List<RouteStep> {
        val room = getRoomById(context, roomId) ?: return emptyList()
        return listOf(
            RouteStep("Start at C Block", "Walk along corridor", R.drawable.c_block),
            RouteStep("Turn left into hallway", "Continue straight", R.drawable.placeholder),
            RouteStep("Go up stairs if needed", "Reach your floor", R.drawable.placeholder),
            RouteStep("Enter ${room.name}", "You have arrived at ${room.name}", R.drawable.placeholder)
        )
    }

    // Existing routes
    private fun getRouteToCafeteria(context: Context) = listOf(
        RouteStep("C Block", "Start from C Block", R.drawable.c_block),
        RouteStep("C Block Side Street", "Walk through side street", R.drawable.c_block_side_street),
        RouteStep("C Block Entry Point", "Move to entry point", R.drawable.c_block_to_entry_point),
        RouteStep("J Block", "Enter J Block", R.drawable.j_block),
        RouteStep("Cafeteria Entrance (Inside)", "Enter from inside", R.drawable.cafeteria_entrance_from_inside),
        RouteStep("Cafeteria", "You have arrived", R.drawable.cafeteria)
    )


    private fun getRouteToJ1620(context: Context) = listOf(
        RouteStep("C Block", "Start from C Block", R.drawable.c_block),
        RouteStep("C Block Side Street", "Walk through side street", R.drawable.c_block_side_street),
        RouteStep("C Block Entry Point", "Move to entry point", R.drawable.c_block_to_entry_point),
        RouteStep("J Block", "Enter J Block", R.drawable.j_block),
        RouteStep("J1620 Room", "You have arrived", R.drawable.j1620_room)
    )

    private fun getRouteToLibrary(context: Context) = listOf(
        RouteStep("C Block", "Start from C Block", R.drawable.c_block),
        RouteStep("C Block Side Street", "Walk through side street", R.drawable.c_block_side_street),
        RouteStep("C Block Entry Point", "Move to entry point", R.drawable.c_block_to_entry_point),
        RouteStep("J Block", "Enter J Block", R.drawable.j_block),
        RouteStep("Cafeteria Entrance (Inside)", "Go through cafeteria", R.drawable.cafeteria_entrance_from_inside),
        RouteStep("Library Stairs", "Down floor then up stairs", R.drawable.downfloor_to_up_stairs_library),
        RouteStep("Library First Floor", "Reach first floor", R.drawable.library_first_floor),
        RouteStep("Library Side Way", "Before side way", R.drawable.library_before_side_way),
        RouteStep("Library Entrance (1st Floor)", "You have arrived", R.drawable.library_entrance1st_floor)
    )

}
