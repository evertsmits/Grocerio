package com.egsdevelopment.grocerio.presentation.ui.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.egsdevelopment.grocerio.presentation.ui.designsystem.animation.ScaleTransitionDirection
import com.egsdevelopment.grocerio.presentation.ui.designsystem.animation.scaleIntoContainer
import com.egsdevelopment.grocerio.presentation.ui.designsystem.animation.scaleOutOfContainer
import com.egsdevelopment.grocerio.presentation.ui.screens.splash.screen.SplashScreen

private const val ROUTE_SPLASH_PAGE = "splash_page"

fun NavGraphBuilder.splashGraph(
    onNavToHome: () -> Unit,
    route: String
) {
    navigation(
        route = route,
        startDestination = ROUTE_SPLASH_PAGE
    ) {
        composable(
            route = ROUTE_SPLASH_PAGE,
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
            SplashScreen(
                onNavToHome = onNavToHome
            )
        }
    }
}