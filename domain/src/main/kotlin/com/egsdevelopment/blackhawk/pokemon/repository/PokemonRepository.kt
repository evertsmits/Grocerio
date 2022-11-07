package com.egsdevelopment.blackhawk.pokemon.repository

import com.egsdevelopment.blackhawk.pokemon.models.Pokemon

interface PokemonRepository {

    suspend fun fetchAllPokemons(): Result<List<Pokemon>>
}