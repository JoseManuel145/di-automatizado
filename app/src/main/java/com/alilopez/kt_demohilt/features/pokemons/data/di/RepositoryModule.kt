package com.alilopez.kt_demohilt.features.pokemons.data.di

import com.alilopez.kt_demohilt.features.pokemons.data.repositories.PokemonRepositoryImpl
import com.alilopez.kt_demohilt.features.pokemons.domain.repositories.PokemonsRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    abstract fun bindPokemonsRepository(
        impl: PokemonRepositoryImpl
    ): PokemonsRepository
}