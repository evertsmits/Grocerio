package com.egsdevelopment.blackhawk.pokemon.repository

import com.egsdevelopment.blackhawk.net.response.ResponseMapper
import com.egsdevelopment.blackhawk.pokemon.api.PokemonApi
import com.egsdevelopment.blackhawk.pokemon.mapper.PokemonMapper
import com.egsdevelopment.blackhawk.pokemon.models.Pokemon
import javax.inject.Inject


class PokemonDataRepository @Inject constructor(
    private val api: PokemonApi,
    private val pokemonMapper: PokemonMapper,
    private val responseMapper: ResponseMapper
): PokemonRepository {

    override suspend fun fetchAllPokemons(): Result<List<Pokemon>> {
        val response = api.fetchAllPokemon()
        val entity = responseMapper.map(response).getOrElse { error -> return Result.failure(error) }
        val domain = pokemonMapper.mapResponse(entity).getOrElse { error -> return Result.failure(error) }
        return Result.success(domain)
    }
}