package com.egsdevelopment.grocerio.presentation.ui.composables.chip

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.egsdevelopment.grocerio.presentation.ui.designsystem.theme.GrocerioTheme
import com.egsdevelopment.grocerio.presentation.ui.state.composablestate.chip.ChipEvents
import com.egsdevelopment.grocerio.presentation.ui.state.composablestate.chip.ChipFlowRowModel
import com.egsdevelopment.grocerio.presentation.ui.state.composablestate.chip.ChipModel
import com.egsdevelopment.grocerio.presentation.ui.state.composablestate.chip.ChipState

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ChipFlowRow(
    modifier: Modifier = Modifier,
    model: ChipFlowRowModel
) {
    FlowRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(GrocerioTheme.dimensions.size_8),
        verticalArrangement = Arrangement.spacedBy(GrocerioTheme.dimensions.size_8)
    ) {
        model.list.forEach { chipModel ->
            SelectableChip(model = chipModel)
        }
    }
}

@Preview
@Composable
fun ChipFlowRowPreview() {
    var selected by remember {
        mutableStateOf(false)
    }
    val listOfDishes = listOf(
        "Pasta carbonara",
        "Uiensoep",
        "Kokossoep",
        "Pizza",
        "bbq",
        "Boerenkool",
        "Cheesy kip paprika",
        "Kip tandoori",
        "Spaghetti",
        "Tostis",
        "Kebab",
        "Biefstuk met groentes",
        "Wilde hertenbiefstukjes",
        "Zalmsalade",
        "Broodje carpaccio",
        "Gehaktbal met sperziebonen"
    )
    val chipModelList = listOfDishes.map {
        ChipModel(
            state = ChipState(
                text = it,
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
    }
    val model = ChipFlowRowModel(
        list = chipModelList
    )
    ChipFlowRow(
        model = model
    )
}