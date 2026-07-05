package com.hussaintt55.rickmorty.presentation.character_details.state

import com.hussaintt55.rickmorty.domain.model.Character
import com.hussaintt55.rickmorty.domain.model.Episode

sealed class CharacterDetailsUiState {
    data object Loading : CharacterDetailsUiState()
    data class Success(
        val characterDetails: Character,
        val episodes: List<Episode> = emptyList(),
        val isEpisodesLoading: Boolean = false,
        val episodesError: String? = null
    ) : CharacterDetailsUiState()

    data class Error(val message: String) : CharacterDetailsUiState()
}