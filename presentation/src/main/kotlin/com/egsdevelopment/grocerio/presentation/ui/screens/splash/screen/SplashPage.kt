package com.egsdevelopment.grocerio.presentation.ui.screens.splash.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.egsdevelopment.grocerio.presentation.R
import com.egsdevelopment.grocerio.presentation.ui.composables.screenstate.screen.Screen
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    onNavToHome: () -> Unit
) {

    Screen(
        modifier = Modifier.background(Brush.linearGradient(listOf(Color.Blue, Color.Red)))
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                modifier = Modifier.size(72.dp),
                painter = painterResource(R.drawable.ic_launcher_foreground),
                contentDescription = ""
            )
        }
    }
    LaunchedEffect(Unit) {
        delay(5000L)
        onNavToHome()
    }
}