package com.example.campus360

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.campus360.data.CampusRepository
import org.junit.Assert.*
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class SearchRoomsTest {

    @Test
    fun searchRooms_returns_matching_results() {
        val context = ApplicationProvider.getApplicationContext<Context>()

        val results = CampusRepository.searchRooms(context, "J16")

        assertTrue(results.isNotEmpty())
        assertTrue(results.any { it.id.contains("J16") })
    }
}
