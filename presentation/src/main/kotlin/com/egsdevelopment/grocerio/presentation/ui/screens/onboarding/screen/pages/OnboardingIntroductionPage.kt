package com.egsdevelopment.grocerio.presentation.ui.screens.onboarding.screen.pages

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import com.egsdevelopment.grocerio.presentation.R
import com.egsdevelopment.grocerio.presentation.ui.composables.button.GrocerioButton
import com.egsdevelopment.grocerio.presentation.ui.designsystem.theme.GrocerioTheme

@Composable
fun OnboardingIntroductionPage(
    onButtonClick: () -> Unit
) {

    Column(
        modifier = Modifier
            .windowInsetsPadding(WindowInsets.safeDrawing)
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {
            Image(
                modifier = Modifier
                    .width(GrocerioTheme.dimensions.size_82)
                    .height(GrocerioTheme.dimensions.size_110),
                painter = painterResource(id = R.drawable.ic_brand_icon),
                contentDescription = "",
            )
        }
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "GROCERIO",
                style = GrocerioTheme.typography.h1,
                color = GrocerioTheme.colors.textRegular
            )
            Spacer(modifier = Modifier.height(GrocerioTheme.dimensions.size_48))
            Text(
                textAlign = TextAlign.Center,
                text = "Welkom bij GROCERIO\n" +
                    "\n" +
                    "Heb je geen inspiratie voor het maken van je boodschappenlijst.\n" +
                    "\n" +
                    "Met deze app kun je een gerechtenlijst genereren voor zoveel dagen als je wilt! ",
                style = GrocerioTheme.typography.regular,
                color = GrocerioTheme.colors.textRegular
            )
        }
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Bottom
        ) {
            GrocerioButton(
                onClick = onButtonClick
            )
        }
    }
}