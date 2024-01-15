package com.egsdevelopment.grocerio.presentation.ui.composables.chip

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.egsdevelopment.grocerio.presentation.ui.designsystem.theme.GrocerioTheme
import com.egsdevelopment.grocerio.presentation.ui.state.composables.chip.ChipEvents
import com.egsdevelopment.grocerio.presentation.ui.state.composables.chip.ChipModel
import com.egsdevelopment.grocerio.presentation.ui.state.composables.chip.ChipState
import com.google.android.material.chip.Chip

@Composable
fun SelectableChip(
    modifier: Modifier = Modifier,
    model: ChipModel,
) {
    Box(
        modifier = modifier
            .background(
                color = model.state.backgroundColor,
                shape = CircleShape
            )
            .clip(CircleShape)
            .clickable(
                interactionSource = MutableInteractionSource(),
                indication = null,
                onClick = model.events.onClick
            )
            .padding(
                vertical = model.state.verticalPadding,
                horizontal = model.state.horizontalPadding
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = model.state.text,
            style = model.state.textStyle,
            color = GrocerioTheme.colors.textRegular
        )
    }
}

@Preview()
@Composable
fun previewChip() {
    var selected by remember {
        mutableStateOf(false)
    }
    val model = ChipModel(
        state = ChipState(
            text = "Pasta carbonara",
            textStyle = GrocerioTheme.typography.chip,
            backgroundColor = if (selected) GrocerioTheme.colors.dishBackground else GrocerioTheme.colors.manageDishesButton,
            horizontalPadding = GrocerioTheme.dimensions.size_12,
            verticalPadding = GrocerioTheme.dimensions.size_4
        ), events = ChipEvents(
            onClick = {
                selected = !selected
            }
        )
    )
    SelectableChip(
        model = model
    )
}