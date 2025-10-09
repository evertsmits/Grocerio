package com.egsdevelopment.grocerio.presentation.ui.screens.recipe.screen

import androidx.compose.foundation.background
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.egsdevelopment.grocerio.presentation.ui.composables.recipe.Recipe
import com.egsdevelopment.grocerio.presentation.ui.composables.screens.ScreenWithState
import com.egsdevelopment.grocerio.presentation.ui.designsystem.theme.GrocerioTheme
import com.egsdevelopment.grocerio.presentation.ui.state.viewmodel.recipe.RecipeViewModel

@Composable
fun RecipeScreen(
    viewModel: RecipeViewModel = hiltViewModel()
) {
    val state by viewModel.screenState.collectAsStateWithLifecycle()
    ScreenWithState(
        modifier = Modifier.background(GrocerioTheme.colors.background),
        state = state
    ) { model ->
        Recipe(
            display = model.recipe
        )
    }
}