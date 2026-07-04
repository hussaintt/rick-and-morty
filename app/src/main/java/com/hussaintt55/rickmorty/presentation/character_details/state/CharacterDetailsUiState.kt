package com.hussaintt55.rickmorty.presentation.character_details.state

import com.hussaintt55.rickmorty.domain.model.Character

sealed class CharacterDetailsUiState {
    data object Loading : CharacterDetailsUiState()
    data class Success(val characterDetails: Character) : CharacterDetailsUiState()
    data class Error(val message: String) : CharacterDetailsUiState()
}