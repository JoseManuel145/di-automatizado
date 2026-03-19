package com.alilopez.kt_demohilt.core.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.alilopez.kt_demohilt.features.feature01.presentation.HomeScreen
import com.alilopez.demo.features.jsonplaceholder.presentation.screens.PostsScreen
import com.alilopez.kt_demohilt.features.pokemons.presentation.screens.PokemonScreen

@Composable
fun NavigationWrapper() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Home) {
        composable<Home> {
            HomeScreen(navController = navController)
        }

        composable<Post> {
            PostsScreen(navController = navController)
        }

        composable<Pokemon> {
            PokemonScreen(navController = navController)
        }

    }
}