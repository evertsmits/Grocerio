package com.egsdevelopment.grocerio.pokemon.repository

import com.egsdevelopment.grocerio.pokemon.models.Pokemon

interface PokemonRepository {

    suspend fun fetchAllPokemons(): Result<List<Pokemon>>
}