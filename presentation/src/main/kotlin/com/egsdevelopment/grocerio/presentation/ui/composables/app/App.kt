package com.egsdevelopment.grocerio.presentation.ui.composables.app

import androidx.compose.runtime.Composable
import androidx.navigation.NavOptions
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.egsdevelopment.grocerio.presentation.ui.navigation.homeGraph
import com.egsdevelopment.grocerio.presentation.ui.navigation.manageGraph
import com.egsdevelopment.grocerio.presentation.ui.navigation.onboardingGraph
import com.egsdevelopment.grocerio.presentation.ui.navigation.recipeGraph
import com.egsdevelopment.grocerio.presentation.ui.navigation.splashGraph

private const val ROUTE_SPLASH = "splash"
private const val ROUTE_HOME = "home"
private const val ROUTE_MANAGE = "manage"
private const val ROUTE_ONBOARDING = "onboarding"
private const val ROUTE_RANDOM_RECIPE = "random_recipe"

@Composable
fun App() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = ROUTE_SPLASH) {
        splashGraph(
            onNavToNext = { hasCompletedOnboarding ->
                navController.navigate(
                    route = if (hasCompletedOnboarding) ROUTE_HOME else ROUTE_ONBOARDING,
                    navOptions = NavOptions.Builder().setPopUpTo(
                        route = ROUTE_SPLASH,
                        inclusive = true
                    ).build()
                )
            },
            route = ROUTE_SPLASH
        )
        onboardingGraph(
            onNavToNext = {
                navController.navigate(
                    route = ROUTE_HOME,
                    navOptions = NavOptions.Builder().setPopUpTo(
                        route = ROUTE_ONBOARDING,
                        inclusive = true
                    ).build()
                )
            },
            onNavToManage = { navController.navigate(route = ROUTE_MANAGE) },
            route = ROUTE_ONBOARDING
        )
        homeGraph(
            route = ROUTE_HOME,
            onNavToRandomRecipe = { navController.navigate(route = ROUTE_RANDOM_RECIPE) },
            onNavToManageDishes = { navController.navigate(route = ROUTE_MANAGE) }
        )
        manageGraph(
            route = ROUTE_MANAGE
        )
        recipeGraph(
            route = ROUTE_RANDOM_RECIPE
        )
    }
}