package com.alilopez.kt_demohilt.features.pokemons.data.di

import com.alilopez.kt_demohilt.core.di.PokemonRetrofit
import com.alilopez.kt_demohilt.features.pokemons.data.datasources.remote.api.PokemonApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object PokemonNetworkModule {
    @Provides
    @Singleton
    fun providePokemonApi(@PokemonRetrofit retrofit: Retrofit): PokemonApi {
        return retrofit.create(PokemonApi::class.java)
    }
}