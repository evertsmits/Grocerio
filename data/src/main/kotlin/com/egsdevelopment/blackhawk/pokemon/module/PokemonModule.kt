package com.egsdevelopment.blackhawk.pokemon.module

import com.egsdevelopment.blackhawk.net.DataConfig
import com.egsdevelopment.blackhawk.net.factories.ApiFactory
import com.egsdevelopment.blackhawk.pokemon.api.PokemonApi
import com.egsdevelopment.blackhawk.pokemon.repository.PokemonDataRepository
import com.egsdevelopment.blackhawk.pokemon.repository.PokemonRepository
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