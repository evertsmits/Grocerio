package com.egsdevelopment.grocerio.database.models.dish

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "Dish")
data class DishDBEntity(
    @PrimaryKey(autoGenerate = true) val dishId: Int = 0,
    @ColumnInfo("name") val name: String,
    @ColumnInfo("description") val description: String?,
    @ColumnInfo("url") val url: String?,
    @ColumnInfo("isSelected") val isSelected: Int?
)
