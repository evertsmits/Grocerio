package com.egsdevelopment.grocerio.database.module

import android.content.Context
import androidx.room.Room
import com.egsdevelopment.grocerio.database.AppDatabase
import com.egsdevelopment.grocerio.database.manager.dish.DishDatabaseManager
import com.egsdevelopment.grocerio.database.manager.dishwithingredients.DishWithIngredientsDatabaseManager
import com.egsdevelopment.grocerio.database.manager.ingredient.IngredientsDatabaseManager
import com.egsdevelopment.grocerio.database.managers.DatabaseManager
import com.egsdevelopment.grocerio.dish.models.Dish
import com.egsdevelopment.grocerio.dishwithingredients.models.DishWithIngredients
import com.egsdevelopment.grocerio.ingredient.models.Ingredient
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * @author e.smits
 * @version 1
 * @since 01-03-2023
 */
@Module
@InstallIn(SingletonComponent::class)
class RoomDatabaseModule {

    @Provides
    fun provideDishDatabaseManager(manager: DishDatabaseManager): DatabaseManager<Dish> = manager

    @Provides
    fun provideIngredientDataBaseManager(manager: IngredientsDatabaseManager): DatabaseManager<Ingredient> = manager

    @Provides
    fun provideDishWithIngredientsDataBaseManager(manager: DishWithIngredientsDatabaseManager): DatabaseManager<DishWithIngredients> = manager

    @Provides
    fun provideRoomDatabase(@ApplicationContext context: Context): AppDatabase = Room.databaseBuilder(
        context,
        AppDatabase::class.java,
        "dishes.db")
            .createFromAsset("dishes.db")
            .build()
}