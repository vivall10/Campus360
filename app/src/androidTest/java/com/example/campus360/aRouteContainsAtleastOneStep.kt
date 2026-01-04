package com.example.campus360

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.campus360.data.CampusRepository
import org.junit.Assert.*
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class RouteStepsTest {

    @Test
    fun route_contains_at_least_one_step() {
        val context = ApplicationProvider.getApplicationContext<Context>()

        val steps = CampusRepository.getRoute(context, "cafeteria")

        assertNotNull(steps)
        assertTrue(steps!!.isNotEmpty())
    }
}
