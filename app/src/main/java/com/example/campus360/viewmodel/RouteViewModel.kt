package com.example.campus360.viewmodel

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.campus360.data.CampusRepository
import com.example.campus360.model.RouteStep

class RouteViewModel : ViewModel() {

    var steps: List<RouteStep> by mutableStateOf(emptyList())
        private set

    var currentIndex: Int by mutableStateOf(0)
        private set

    /**
     * Load route using Context (repository unchanged)
     */
    fun loadRoute(
        context: Context,
        routeId: String?,
        accessible: Boolean = false
    ) {
        steps = if (routeId == null) {
            emptyList()
        } else {
            CampusRepository.getRoute(context, routeId, accessible)
        }
        currentIndex = 0
    }

    fun next() {
        if (steps.isNotEmpty() && currentIndex < steps.lastIndex) {
            currentIndex++
        }
    }

    fun prev() {
        if (steps.isNotEmpty() && currentIndex > 0) {
            currentIndex--
        }
    }

    fun goto(index: Int) {
        if (index in steps.indices) {
            currentIndex = index
        }
    }

    fun currentStep(): RouteStep? =
        steps.getOrNull(currentIndex)
}
