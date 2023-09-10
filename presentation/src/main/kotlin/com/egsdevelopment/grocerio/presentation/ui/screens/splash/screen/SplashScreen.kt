package com.egsdevelopment.grocerio.presentation.ui.screens.splash.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.egsdevelopment.grocerio.presentation.R
import com.egsdevelopment.grocerio.presentation.ui.composables.screenstate.screen.Screen
import com.egsdevelopment.grocerio.presentation.ui.designsystem.theme.GrocerioTheme
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun SplashScreen(
    onNavToNext: () -> Unit
) {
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
    DisposableEffect(key1 = Unit) {
        scope.launch {
            delay(5000L)
            onNavToNext()
        }
        onDispose {
            scope.cancel()
        }
    }
}