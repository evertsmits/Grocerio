package com.egsdevelopment.grocerio.database.dao.dish

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.egsdevelopment.grocerio.database.models.dish.DishDBEntity
import com.egsdevelopment.grocerio.database.models.relations.DishWithIngredientsDBEntity

@Dao
interface DishDao {

    @Insert
    suspend fun insertAll(dishes: List<DishDBEntity>)

    @Query("SELECT * FROM Dish")
    suspend fun selectAll(): List<DishDBEntity>

    @Query("SELECT * FROM Dish WHERE dishId IS :dishId")
    suspend fun selectForId(dishId: Int): DishDBEntity

    @Delete
    suspend fun delete(dish: DishDBEntity)

    @Query("UPDATE Dish SET isSelected = :isSelected WHERE dishId IS :dishId")
    suspend fun updateSelectedById(dishId: Int, isSelected: Int)

    @Update
    suspend fun multiUpdate(dishes: List<DishDBEntity>)
}