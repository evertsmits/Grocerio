package com.egsdevelopment.grocerio.errors.database

sealed class DataBaseError(
    override var message: String,
) : Throwable()

data class SelectAllDishesError(
    override var message: String,
) : DataBaseError(message)

data class UpdateForIdDishError(
    override var message: String,
) : DataBaseError(message)

data class SelectForIdDishError(
    override var message: String,
) : DataBaseError(message)

data class InsertAllDishesError(
    override var message: String,
) : DataBaseError(message)

data class SelectAllIngredientsError(
    override var message: String,
) : DataBaseError(message)

data class SelectForIdIngredientError(
    override var message: String,
) : DataBaseError(message)

data class InsertAllIngredientsError(
    override var message: String,
) : DataBaseError(message)

data class SelectAllDishesWithIngredientsError(
    override var message: String,
) : DataBaseError(message)

data class SelectForIdDishWithIngredientsError(
    override var message: String,
) : DataBaseError(message)

data class InsertAllDishesWithIngredientsError(
    override var message: String,
) : DataBaseError(message)
