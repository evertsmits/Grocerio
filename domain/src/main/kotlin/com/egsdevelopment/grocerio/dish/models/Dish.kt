package com.egsdevelopment.grocerio.dish.models

data class Dish(
    val id: Int,
    val name: String,
    val description: String?,
    val url: String?,
    val isSelected: Boolean,
    val isLocked: Boolean,
)
