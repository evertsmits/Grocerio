package com.egsdevelopment.grocerio.database.models.crossrefs

import androidx.room.Entity

@Entity(primaryKeys = ["dishId", "ingredientId"], tableName = "DishIngredientCrossRef")
data class DishIngredientCrossRefDBEntity(
    val dishId: Int,
    val ingredientId: Int,
)
