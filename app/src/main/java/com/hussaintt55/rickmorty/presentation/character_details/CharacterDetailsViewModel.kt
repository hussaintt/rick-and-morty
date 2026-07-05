package com.hussaintt55.rickmorty.presentation.character_details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hussaintt55.rickmorty.core.network.Resource
import com.hussaintt55.rickmorty.domain.use_case.GetCharacterByIdUseCase
import com.hussaintt55.rickmorty.domain.use_case.GetEpisodesUseCase
import com.hussaintt55.rickmorty.domain.use_case.GetLocationUseCase
import com.hussaintt55.rickmorty.presentation.character_details.state.CharacterDetailsIntent
import com.hussaintt55.rickmorty.presentation.character_details.state.CharacterDetailsUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CharacterDetailsViewModel @Inject constructor(
    private val getCharacterByIdUseCase: GetCharacterByIdUseCase,
    private val getLocationUseCase: GetLocationUseCase,
    private val getEpisodesUseCase: GetEpisodesUseCase
) : ViewModel() {

    private val _state = MutableStateFlow<CharacterDetailsUiState>(CharacterDetailsUiState.Loading)
    val state: StateFlow<CharacterDetailsUiState> = _state.asStateFlow()

    fun onIntent(intent: CharacterDetailsIntent) {
        when (intent) {
            is CharacterDetailsIntent.Load -> fetchDetails(intent.characterId)
            is CharacterDetailsIntent.Retry -> fetchDetails(intent.characterId)
        }
    }

    private fun fetchDetails(characterId: Int) {
        viewModelScope.launch {
            _state.value = CharacterDetailsUiState.Loading

            when (val result = getCharacterByIdUseCase(characterId)) {
                is Resource.Success -> {
                    var character = result.data
                    _state.value = CharacterDetailsUiState.Success(
                        characterDetails = character,
                        isEpisodesLoading = character.episodeIds.isNotEmpty()
                    )

                    val locationId = character.current_location.id
                    if (locationId > 0) {
                        when (val locationResult = getLocationUseCase(locationId)) {
                            is Resource.Success -> {
                                character = character.copy(current_location = locationResult.data)
                                updateSuccess { it.copy(characterDetails = character) }
                            }
                            is Resource.Error -> {}
                            is Resource.Loading -> {}
                        }
                    }

                    if (character.episodeIds.isNotEmpty()) {
                        when (val episodesResult = getEpisodesUseCase(character.episodeIds)) {
                            is Resource.Success -> updateSuccess {
                                it.copy(episodes = episodesResult.data, isEpisodesLoading = false)
                            }
                            is Resource.Error -> updateSuccess {
                                it.copy(isEpisodesLoading = false, episodesError = episodesResult.message)
                            }
                            is Resource.Loading -> {}
                        }
                    }
                }
                is Resource.Error -> {
                    _state.value = CharacterDetailsUiState.Error(result.message)
                }
                is Resource.Loading -> {}
            }
        }
    }

    private fun updateSuccess(
        transform: (CharacterDetailsUiState.Success) -> CharacterDetailsUiState.Success
    ) {
        val current = _state.value
        if (current is CharacterDetailsUiState.Success) {
            _state.value = transform(current)
        }
    }
}
