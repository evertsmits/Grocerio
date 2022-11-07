package com.egsdevelopment.blackhawk.presentation.ui.app

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.egsdevelopment.blackhawk.presentation.ui.navigation.homeGraph

private const val ROUTE_HOME = "home"

@Composable
fun App() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = ROUTE_HOME) {
        homeGraph(navController = navController, route = ROUTE_HOME)
    }
}