package com.egsdevelopment.grocerio.recipe.module

import com.egsdevelopment.grocerio.recipe.repository.RecipesDataRepository
import com.egsdevelopment.grocerio.recipes.respository.RecipesRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent

@Module
@InstallIn(ViewModelComponent::class)
class RecipeModule {

    @Provides
    fun provideRepository(recipesDataRepository: RecipesDataRepository): RecipesRepository = recipesDataRepository
}