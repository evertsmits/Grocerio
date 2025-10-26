package com.egsdevelopment.template.presentation.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.egsdevelopment.template.presentation.features.splash.ui.SplashScreen

private const val ROUTE_SPLASH_PAGE = "splash_page"

fun NavGraphBuilder.splashGraph(
    onNavToNext: () -> Unit,
    route: String
) {
    navigation(
        route = route,
        startDestination = ROUTE_SPLASH_PAGE
    ) {
        composable(
            route = ROUTE_SPLASH_PAGE
        ) {
            SplashScreen(
                onNavToNext = onNavToNext
            )
        }
    }
}