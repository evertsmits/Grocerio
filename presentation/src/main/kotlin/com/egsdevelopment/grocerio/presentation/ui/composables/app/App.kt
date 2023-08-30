package com.egsdevelopment.grocerio.presentation.ui.composables.app

import androidx.compose.runtime.Composable
import androidx.navigation.NavOptionsBuilder
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.egsdevelopment.grocerio.presentation.ui.designsystem.animation.scaleIntoContainer
import com.egsdevelopment.grocerio.presentation.ui.navigation.homeGraph
import com.egsdevelopment.grocerio.presentation.ui.navigation.splashGraph

private const val ROUTE_SPLASH = "splash"
private const val ROUTE_HOME = "home"

@Composable
fun App() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = ROUTE_SPLASH) {
        splashGraph(
            onNavToHome = { navController.navigate(route = ROUTE_HOME) },
            route = ROUTE_SPLASH
        )
        homeGraph(navController = navController, route = ROUTE_HOME)
    }
}