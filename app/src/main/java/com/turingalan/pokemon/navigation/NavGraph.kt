package com.turingalan.pokemon.navigation

import PokemonDetailScreen
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.turingalan.pokemon.ui.SealedClass
import com.turingalan.pokemon.ui.list.PokemonListScreen


@Composable
fun PokemonNavGraph(
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = SealedClass.PokemonList
    ) {
        composable<SealedClass.PokemonList> {
            PokemonListScreen(
                onPokemonClick = {pokemonId ->
                    navController.navigate(SealedClass.PokemonDetail(pokemonId))
                }
            )
        }
        composable<SealedClass.PokemonDetail>
         { backStackEntry ->
             val pokemonDetailRoute = backStackEntry.toRoute<SealedClass.PokemonDetail>()
             PokemonDetailScreen(pokemonId = pokemonDetailRoute.pokemonId)

        }
    }
}