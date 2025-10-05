package com.egsdevelopment.grocerio.recipe.model

import android.annotation.SuppressLint
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@SuppressLint("UnsafeOptInUsageError")
@Serializable
data class RecipeEntity(
    @SerialName("idMeal")
    val id: String? = null,
    @SerialName("strMeal")
    val name: String? = null,
    @SerialName("strMealAlternate")
    val alternateName: String? = null,
    @SerialName("strCategory")
    val category: String? = null,
    @SerialName("strArea")
    val country: String? = null,
    @SerialName("strInstructions")
    val instructions: String? = null,
    @SerialName("strMealThumb")
    val thumbUrl: String? = null,
    @SerialName("strTags")
    val tags: String? = null,
    @SerialName("strYoutube")
    val youtubeUrl: String? = null,
)
