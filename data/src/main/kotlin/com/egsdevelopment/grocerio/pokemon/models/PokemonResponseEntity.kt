package com.egsdevelopment.grocerio.pokemon.models

data class PokemonResponseEntity(
    val count: Int?,
    val next: String?,
    val previous: String?,
    val results: List<PokemonEntity?>?
)
