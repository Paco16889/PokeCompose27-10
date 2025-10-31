package com.turingalan.pokemon.ui.list

import com.turingalan.pokemon.data.model.Pokemon

fun Pokemon.asListItemUiState(): ListItemUiState {
    return ListItemUiState(
        id = this.id,
        name = this.name,
        spriteId = this.spriteId
    )
}

fun List<Pokemon>.asListUiState(): ListUiState{
    return ListUiState(this.map(Pokemon::asListItemUiState))
}