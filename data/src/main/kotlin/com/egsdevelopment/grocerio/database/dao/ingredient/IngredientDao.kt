package com.egsdevelopment.grocerio.database.dao.ingredient

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.egsdevelopment.grocerio.database.models.ingredient.IngredientDBEntity
import com.egsdevelopment.grocerio.database.models.relations.DishWithIngredientsDBEntity

@Dao
interface IngredientDao {

    @Insert
    suspend fun insertAll(ingredients: List<IngredientDBEntity>)

    @Insert
    suspend fun insert(ingredient: IngredientDBEntity)

    @Query("SELECT * FROM Ingredient")
    suspend fun selectAll(): List<IngredientDBEntity>

    @Query("SELECT * FROM Ingredient WHERE ingredientId IS :ingredientId")
    suspend fun selectForId(ingredientId: Int): IngredientDBEntity

    @Delete
    suspend fun delete(ingredient: IngredientDBEntity)

    @Update
    suspend fun update(ingredient: IngredientDBEntity)

    @Update
    suspend fun updateAll(ingredients: List<IngredientDBEntity>)
}