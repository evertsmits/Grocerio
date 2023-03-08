package com.egsdevelopment.grocerio.database.models.relations

import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.Junction
import androidx.room.Relation
import com.egsdevelopment.grocerio.database.models.crossrefs.DishIngredientCrossRefDBEntity
import com.egsdevelopment.grocerio.database.models.dish.DishDBEntity
import com.egsdevelopment.grocerio.database.models.ingredient.IngredientDBEntity

data class DishWithIngredientsDBEntity(
    @Embedded val dishDBEntity: DishDBEntity,
    @Relation(
        parentColumn = "dishId",
        entityColumn = "ingredientId",
        associateBy = Junction(DishIngredientCrossRefDBEntity::class)
    )
    val ingredients: List<IngredientDBEntity>
)
