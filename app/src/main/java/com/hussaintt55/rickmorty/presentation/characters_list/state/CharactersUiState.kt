package com.hussaintt55.rickmorty.presentation.characters_list.state

import com.hussaintt55.rickmorty.domain.model.Character

sealed class CharactersUiState {
    data object Loading : CharactersUiState()
    data class Success(val characters: List<Character>) : CharactersUiState()
    data class Error(val message:String): CharactersUiState()
}