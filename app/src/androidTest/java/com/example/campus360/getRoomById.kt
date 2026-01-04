package com.example.campus360

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.campus360.data.CampusRepository
import org.junit.Assert.*
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class GetRoomByIdTest {

    @Test
    fun room_is_found_by_id() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val room = CampusRepository.getRoomById(context, "J1620")

        assertNotNull(room)
        assertEquals("J1620", room?.id)
    }
}
