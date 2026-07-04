package com.hussaintt55.rickmorty.presentation.character_details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hussaintt55.rickmorty.domain.use_case.GetCharacterByIdUseCase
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
    private val getLocationUseCase: GetLocationUseCase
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
            try {
                val character = getCharacterByIdUseCase(characterId)
                _state.value = CharacterDetailsUiState.Success(character)

                val locationId = character.current_location.id
                if (locationId > 0) {
                    val location = getLocationUseCase(locationId)
                    _state.value = CharacterDetailsUiState.Success(
                        character.copy(current_location = location)
                    )
                }
            } catch (e: Exception) {
                _state.value = CharacterDetailsUiState.Error(e.message ?: "Failed to load details")
            }
        }
    }
}
