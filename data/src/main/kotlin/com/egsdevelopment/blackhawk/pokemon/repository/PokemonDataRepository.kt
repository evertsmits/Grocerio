package com.egsdevelopment.blackhawk.pokemon.repository

import com.egsdevelopment.blackhawk.pokemon.api.PokemonApi
import com.egsdevelopment.blackhawk.pokemon.mapper.PokemonMapper
import com.egsdevelopment.blackhawk.pokemon.models.Pokemon
import javax.inject.Inject


class PokemonDataRepository @Inject constructor(
    private val api: PokemonApi,
    private val pokemonMapper: PokemonMapper
): PokemonRepository{

    override suspend fun fetchAllPokemons(): Result<List<Pokemon>> {

    }
}