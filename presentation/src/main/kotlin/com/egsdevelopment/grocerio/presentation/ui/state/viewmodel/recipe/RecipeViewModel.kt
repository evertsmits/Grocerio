package com.egsdevelopment.grocerio.presentation.ui.state.viewmodel.recipe

import com.egsdevelopment.grocerio.presentation.ui.state.composables.screens.RecipeScreenState
import com.egsdevelopment.grocerio.presentation.ui.state.mapper.recipe.RecipeDisplayModelMapper
import com.egsdevelopment.grocerio.presentation.ui.state.viewmodel.base.BaseViewModel
import com.egsdevelopment.grocerio.recipes.usecase.GetRandomRecipe
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class RecipeViewModel @Inject constructor(
    private val getRandomRecipe: GetRandomRecipe,
    private val recipeDisplayModelMapper: RecipeDisplayModelMapper
) : BaseViewModel<RecipeScreenState.Model, RecipeScreenState.Event>() {

    init {
        fetchRandomRecipe()
    }

    private fun fetchRandomRecipe() {
        updateScreenState(ScreenState.Loading)
        runSuspended {
            getRandomRecipe()
                .onSuccess { recipe ->
                    updateScreenState(
                        ScreenState.Success(
                                RecipeScreenState.Model(
                                    recipeDisplayModelMapper.mapDomain(
                                        recipe
                                    )
                                )
                        )
                    )
                }
                .onFailure {
                    updateScreenState(ScreenState.Error(it))
                }
        }
    }
}