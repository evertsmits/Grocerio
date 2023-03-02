package com.egsdevelopment.grocerio.pokemon.module

import com.egsdevelopment.grocerio.net.DataConfig
import com.egsdevelopment.grocerio.net.factories.ApiFactory
import com.egsdevelopment.grocerio.pokemon.api.PokemonApi
import com.egsdevelopment.grocerio.pokemon.repository.PokemonDataRepository
import com.egsdevelopment.grocerio.pokemon.repository.PokemonRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module(includes = [PokemonModule.ApiModule::class])
@InstallIn(SingletonComponent::class)
abstract class PokemonModule {

    @Binds
    abstract fun bindPokemonRepository(repository: PokemonDataRepository): PokemonRepository

    @Module
    @InstallIn(SingletonComponent::class)
    object ApiModule {
        @Singleton
        @Provides
        fun provideApi(apiFactory: ApiFactory): PokemonApi = apiFactory.createApi(DataConfig.POKEMON_API_URL, PokemonApi::class)
    }
}