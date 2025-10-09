package com.egsdevelopment.grocerio.presentation.ui.screens.splash.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.egsdevelopment.grocerio.presentation.R
import com.egsdevelopment.grocerio.presentation.ui.composables.screens.Screen
import com.egsdevelopment.grocerio.presentation.ui.designsystem.theme.GrocerioTheme
import com.egsdevelopment.grocerio.presentation.ui.state.viewmodel.splash.SplashViewModel
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun SplashScreen(
    onNavToNext: (Boolean) -> Unit,
    viewModel: SplashViewModel = hiltViewModel()
) {
    val artificialSplashDelay = 1000L
    val hasCompletedOnboardingState =
        viewModel.hasCompletedOnboardingState.collectAsStateWithLifecycle().value
    val scope = rememberCoroutineScope()
    Screen(
        modifier = Modifier.background(GrocerioTheme.colors.splashBackground)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                modifier = Modifier.size(GrocerioTheme.dimensions.size_164),
                painter = painterResource(R.drawable.ic_launcher_foreground),
                contentDescription = stringResource(id = R.string.cd_splash_icon)
            )
        }
    }
    if (hasCompletedOnboardingState != null) {
        DisposableEffect(key1 = Unit) {
            scope.launch {
                delay(artificialSplashDelay)
                onNavToNext(hasCompletedOnboardingState)
            }
            onDispose {
                scope.cancel()
            }
        }
    }
}