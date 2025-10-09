package com.egsdevelopment.grocerio.presentation.ui.screens.manage.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.egsdevelopment.grocerio.presentation.R
import com.egsdevelopment.grocerio.presentation.ui.composables.chip.ChipFlowRow
import com.egsdevelopment.grocerio.presentation.ui.composables.info.IconTitleSubtitleCombinedOnLight
import com.egsdevelopment.grocerio.presentation.ui.composables.screens.ScreenWithState
import com.egsdevelopment.grocerio.presentation.ui.composables.searchbar.Searchbar
import com.egsdevelopment.grocerio.presentation.ui.designsystem.theme.GrocerioTheme
import com.egsdevelopment.grocerio.presentation.ui.state.composablestate.chip.ChipEvents
import com.egsdevelopment.grocerio.presentation.ui.state.composablestate.chip.ChipFlowRowModel
import com.egsdevelopment.grocerio.presentation.ui.state.composablestate.chip.ChipModel
import com.egsdevelopment.grocerio.presentation.ui.state.composablestate.chip.ChipState
import com.egsdevelopment.grocerio.presentation.ui.state.composablestate.searchbar.SearchbarEvents
import com.egsdevelopment.grocerio.presentation.ui.state.composablestate.searchbar.SearchbarModel
import com.egsdevelopment.grocerio.presentation.ui.state.composablestate.searchbar.SearchbarState
import com.egsdevelopment.grocerio.presentation.ui.state.viewmodel.manage.ManageViewModel

@Composable
fun ManageScreen(
    viewModel: ManageViewModel = hiltViewModel()
) {
    val state by viewModel.screenState.collectAsStateWithLifecycle()
    var isSearchBarFocussed by remember {
        mutableStateOf(false)
    }
    val scrollState = rememberScrollState()
    val interactionSource = remember { MutableInteractionSource() }
    if (scrollState.isScrollInProgress) {
        isSearchBarFocussed = false
    }
    ScreenWithState(
        modifier = Modifier.background(GrocerioTheme.colors.background),
        state = state
    ) { model ->
        Column(
            modifier = Modifier
                .clickable(
                    interactionSource = interactionSource,
                    indication = null,
                    onClick = {
                        isSearchBarFocussed = false
                    }
                )
                .padding(horizontal = GrocerioTheme.dimensions.size_16)
                .verticalScroll(scrollState)
        ) {
            Searchbar(
                modifier = Modifier
                    .statusBarsPadding()
                    .padding(top = GrocerioTheme.dimensions.size_16),
                isFocussed = isSearchBarFocussed,
                model = SearchbarModel(
                    state = SearchbarState(
                        query = model.query,
                        backgroundColor = if (isSearchBarFocussed) GrocerioTheme.colors.searchBarBackgroundFocussed else GrocerioTheme.colors.searchBarBackgroundUnfocussed,
                        textStyle = GrocerioTheme.typography.h1,
                        textColor = GrocerioTheme.colors.searchbarInput
                    ),
                    events = SearchbarEvents(
                        onSearch = { newQuery ->
                            viewModel.updateQuery(newQuery = newQuery)
                        },
                        onFocus = { focusState ->
                            isSearchBarFocussed = focusState
                        }
                    )
                )
            )
            Spacer(modifier = Modifier.height(GrocerioTheme.dimensions.size_24))
            if (model.dishes.dishes.isEmpty()) {
                IconTitleSubtitleCombinedOnLight(
                    title = R.string.manage_screen_empty_state_title,
                    subTitle = R.string.manage_screen_empty_state_description
                )
            } else {
                ChipFlowRow(
                    modifier = Modifier
                        .navigationBarsPadding()
                        .padding(bottom = GrocerioTheme.dimensions.size_16),
                    model = ChipFlowRowModel(
                        list = model.dishes.dishes.map { dishDisplayModel ->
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
                                        isSearchBarFocussed = false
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
}