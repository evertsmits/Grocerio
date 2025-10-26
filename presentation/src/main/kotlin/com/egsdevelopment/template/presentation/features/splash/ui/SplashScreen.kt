package com.egsdevelopment.template.presentation.features.splash.ui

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
import com.egsdevelopment.template.presentation.R
import com.egsdevelopment.template.presentation.composables.screen.Screen
import com.egsdevelopment.template.presentation.designsystem.theme.TemplateTheme
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun SplashScreen(
    onNavToNext: () -> Unit,
) {
    val artificialSplashDelay = 1000L
    val scope = rememberCoroutineScope()
    Screen(
        modifier = Modifier.background(TemplateTheme.colors.splashBackground)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                modifier = Modifier.size(TemplateTheme.dimensions.size_164),
                painter = painterResource(R.drawable.ic_launcher_foreground),
                contentDescription = stringResource(id = R.string.cd_splash_icon)
            )
        }
    }
    DisposableEffect(key1 = Unit) {
        scope.launch {
            delay(artificialSplashDelay)
            onNavToNext()
        }
        onDispose {
            scope.cancel()
        }
    }
}