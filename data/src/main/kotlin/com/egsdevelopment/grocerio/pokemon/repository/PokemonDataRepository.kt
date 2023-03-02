package com.egsdevelopment.grocerio.pokemon.repository

import com.egsdevelopment.grocerio.net.response.ResponseMapper
import com.egsdevelopment.grocerio.pokemon.api.PokemonApi
import com.egsdevelopment.grocerio.pokemon.mapper.PokemonMapper
import com.egsdevelopment.grocerio.pokemon.models.Pokemon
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