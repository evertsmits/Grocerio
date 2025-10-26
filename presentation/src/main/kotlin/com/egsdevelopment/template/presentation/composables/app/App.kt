package com.egsdevelopment.template.presentation.composables.app

import androidx.compose.runtime.Composable
import androidx.navigation.NavOptions
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.egsdevelopment.template.presentation.navigation.exampleGraph
import com.egsdevelopment.template.presentation.navigation.splashGraph

private const val ROUTE_SPLASH = "splash"
private const val ROUTE_EXAMPLE = "example"

@Composable
fun App() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = ROUTE_SPLASH) {
        splashGraph(
            onNavToNext = {
                navController.navigate(
                    route = ROUTE_EXAMPLE,
                    navOptions = NavOptions.Builder().setPopUpTo(
                        route = ROUTE_SPLASH,
                        inclusive = true
                    ).build()
                )
            },
            route = ROUTE_SPLASH
        )
        exampleGraph(
            route = ROUTE_EXAMPLE,
        )
    }
}