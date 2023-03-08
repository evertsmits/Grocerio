package com.egsdevelopment.grocerio.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.egsdevelopment.grocerio.database.dao.dish.DishDao
import com.egsdevelopment.grocerio.database.dao.dishingredient.DishIngredientDao
import com.egsdevelopment.grocerio.database.dao.ingredient.IngredientDao
import com.egsdevelopment.grocerio.database.models.crossrefs.DishIngredientCrossRefDBEntity
import com.egsdevelopment.grocerio.database.models.dish.DishDBEntity
import com.egsdevelopment.grocerio.database.models.ingredient.IngredientDBEntity
import javax.inject.Inject

@Database(entities = [IngredientDBEntity::class, DishDBEntity::class, DishIngredientCrossRefDBEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun ingredientDao(): IngredientDao

    abstract fun dishDao(): DishDao

    abstract fun dishIngredientDao(): DishIngredientDao
}