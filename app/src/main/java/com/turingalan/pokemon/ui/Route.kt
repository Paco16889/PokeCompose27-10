package com.turingalan.pokemon.ui

import kotlinx.serialization.Serializable

@Serializable
    sealed interface SealedClass {
        @Serializable
        data object PokemonList : SealedClass

        @Serializable
        data class PokemonDetail(val pokemonId: Long) : SealedClass
    }