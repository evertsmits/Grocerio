package com.egsdevelopment.grocerio.database.dao.dishingredient

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import com.egsdevelopment.grocerio.database.models.relations.DishWithIngredientsDBEntity
import com.egsdevelopment.grocerio.dishwithingredients.models.DishWithIngredients

@Dao
interface DishIngredientDao {

    @Transaction
    @Query("SELECT * FROM Dish WHERE dishId IS :dishId")
    suspend fun getDishWithIngredientsForDishId(dishId: Int): DishWithIngredientsDBEntity

    @Transaction
    @Query("SELECT * FROM Dish")
    suspend fun getDishesWithIngredients(): List<DishWithIngredientsDBEntity>
}