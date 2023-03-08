package com.egsdevelopment.grocerio.database.models.ingredient

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "Ingredient")
data class IngredientDBEntity(
    @PrimaryKey(autoGenerate = true) val ingredientId: Int = 0,
    @ColumnInfo("name") val name: String
)