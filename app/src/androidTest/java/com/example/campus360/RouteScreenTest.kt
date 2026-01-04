package com.example.campus360

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.navigation.compose.rememberNavController
import com.example.campus360.screens.RouteScreen
import org.junit.Rule
import org.junit.Test

class RouteScreenTest {

    @get:Rule
    val composeRule = createComposeRule()


    @Test
    fun clicking_next_shows_next_step() {
        composeRule.setContent {
            val navController = rememberNavController()
            RouteScreen(navController, "cafeteria")
        }


        composeRule.onNode(hasText("Next")).performClick()


        composeRule.onNode(hasText("2 /", substring = true)).assertExists()
    }


    @Test
    fun clicking_prev_shows_previous_step() {
        composeRule.setContent {
            val navController = rememberNavController()
            RouteScreen(navController, "cafeteria")
        }


        composeRule.onNode(hasText("Next")).performClick()


        composeRule.onNode(hasText("Prev")).performClick()


        composeRule.onNode(hasText("1 /", substring = true)).assertExists()
    }


    @Test
    fun all_steps_title_visible() {
        composeRule.setContent {
            val navController = rememberNavController()
            RouteScreen(navController, "cafeteria")
        }

        composeRule.onNode(hasText("All steps")).assertExists()
    }


    @Test
    fun clicking_step_jumps_to_that_step() {
        composeRule.setContent {
            val navController = rememberNavController()
            RouteScreen(navController, "cafeteria")
        }


        composeRule.onNode(hasText("2.")).performClick()


        composeRule.onNode(hasText("2 /", substring = true)).assertExists()
    }


    @Test
    fun clicking_next_multiple_times_reaches_last_step() {
        composeRule.setContent {
            val navController = rememberNavController()
            RouteScreen(navController, "cafeteria")
        }


        repeat(4) { composeRule.onNode(hasText("Next")).performClick() }


        composeRule.onNode(hasText("5 /", substring = true)).assertExists()
    }
}
