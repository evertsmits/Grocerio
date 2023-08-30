package com.egsdevelopment.grocerio.presentation.ui.screens.home.model

data class HomePageDisplayModel(
    val list: List<DishWithIngredientsDisplayModel>,
    val generateDishesForAmountOfDays: (Int) -> Unit,
    val copyDishes: () -> Unit
)
