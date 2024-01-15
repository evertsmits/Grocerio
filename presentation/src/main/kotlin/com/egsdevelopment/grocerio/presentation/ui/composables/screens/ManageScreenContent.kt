package com.egsdevelopment.grocerio.presentation.ui.composables.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.egsdevelopment.grocerio.presentation.ui.composables.chip.ChipFlowRow
import com.egsdevelopment.grocerio.presentation.ui.composables.screenstate.screen.ScreenWithState
import com.egsdevelopment.grocerio.presentation.ui.designsystem.theme.GrocerioTheme
import com.egsdevelopment.grocerio.presentation.ui.state.composables.chip.ChipEvents
import com.egsdevelopment.grocerio.presentation.ui.state.composables.chip.ChipFlowRowModel
import com.egsdevelopment.grocerio.presentation.ui.state.composables.chip.ChipModel
import com.egsdevelopment.grocerio.presentation.ui.state.composables.chip.ChipState
import com.egsdevelopment.grocerio.presentation.ui.state.viewmodel.manage.ManageViewModel

@Composable
fun ManageScreenContent(
    viewModel: ManageViewModel = hiltViewModel()
) {
    val state by viewModel.screenState.collectAsStateWithLifecycle()
    val scrollState = rememberScrollState()
    ScreenWithState(modifier = Modifier.background(GrocerioTheme.colors.background), state = state) { model ->
        Column(
            modifier = Modifier
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .padding(horizontal = GrocerioTheme.dimensions.size_16)
                .verticalScroll(scrollState)
        ) {
            ChipFlowRow(
                model = ChipFlowRowModel(
                    list = model.dishes.map { dishDisplayModel ->
                        ChipModel(
                            state = ChipState(
                                text = dishDisplayModel.dishName,
                                textStyle = GrocerioTheme.typography.chip,
                                backgroundColor = if (dishDisplayModel.isSelected) GrocerioTheme.colors.dishBackgroundSelected else GrocerioTheme.colors.dishBackgroundUnselected,
                                horizontalPadding = GrocerioTheme.dimensions.size_8,
                                verticalPadding = GrocerioTheme.dimensions.size_8
                            ),
                            events = ChipEvents(
                                onClick = {
                                    viewModel.setDishSelected(
                                        dishDisplayModel, !dishDisplayModel.isSelected
                                    )
                                }
                            )
                        )
                    }
                )
            )
        }
    }
}