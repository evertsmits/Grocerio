package com.egsdevelopment.grocerio.presentation.ui.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.egsdevelopment.grocerio.presentation.ui.designsystem.animation.ScaleTransitionDirection
import com.egsdevelopment.grocerio.presentation.ui.designsystem.animation.scaleIntoContainer
import com.egsdevelopment.grocerio.presentation.ui.designsystem.animation.scaleOutOfContainer
import com.egsdevelopment.grocerio.presentation.ui.screens.home.screen.HomeScreen

private const val ROUTE_HOME_PAGE = "home_page"

fun NavGraphBuilder.homeGraph(
    route: String,
    onNavToManageDishes: () -> Unit
) {
    navigation(
        route = route,
        startDestination = ROUTE_HOME_PAGE
    ) {
        composable(
            route = ROUTE_HOME_PAGE,
            enterTransition = {
                scaleIntoContainer()
            },
            exitTransition = {
                scaleOutOfContainer(direction = ScaleTransitionDirection.INWARDS)
            },
            popEnterTransition = {
                scaleIntoContainer(direction = ScaleTransitionDirection.OUTWARDS)
            },
            popExitTransition = {
                scaleOutOfContainer()
            }
        ) {
            HomeScreen(
                onNavToManageDishes = onNavToManageDishes
            )
        }
    }
}