package com.egsdevelopment.grocerio.presentation.ui.composables.button

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.egsdevelopment.grocerio.presentation.ui.designsystem.theme.GrocerioTheme
import com.egsdevelopment.grocerio.presentation.ui.state.display.button.ButtonDisplayModel

@Composable
fun GrocerioButton(
    modifier: Modifier = Modifier,
    model: ButtonDisplayModel
) {
    Box(
        modifier = modifier
            .width(96.dp)
            .background(
                color = model.backgroundColor,
                shape = CircleShape
            )
            .clip(CircleShape)
            .clickable(
                enabled = model.isEnabled,
                onClick = model.onClick
            )
            .padding(
                vertical = GrocerioTheme.dimensions.size_10,
                horizontal = model.horizontalPadding
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = stringResource(id = model.textRes),
            style = model.textStyle,
            color = GrocerioTheme.colors.textRegular
        )
    }
}