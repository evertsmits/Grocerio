package com.egsdevelopment.grocerio.presentation.ui.home.model

data class HomePageDisplayModel(
    val list: List<DishWithIngredientsDisplayModel>,
    val generateDishesForAmountOfDays: (Int) -> Unit,
    val copyDishes: () -> Unit
)
