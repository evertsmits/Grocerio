package com.egsdevelopment.grocerio.presentation.ui.composables.button

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import com.egsdevelopment.grocerio.presentation.ui.designsystem.theme.GrocerioTheme

@Composable
fun GrocerioButton(
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .background(
                color = GrocerioTheme.colors.onboardingNextButton,
                shape = CircleShape
            )
            .clip(CircleShape)
            .clickable {
                onClick()
            }
            .padding(
                vertical = GrocerioTheme.dimensions.size_10,
                horizontal = GrocerioTheme.dimensions.size_48
            )
    ) {
        Text(
            text = "VOLGENDE",
            style = GrocerioTheme.typography.button,
            color = GrocerioTheme.colors.textRegular
        )
    }
}