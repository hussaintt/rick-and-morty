package com.hussaintt55.rickmorty.presentation.characters_list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hussaintt55.rickmorty.domain.model.Character
import com.hussaintt55.rickmorty.domain.use_case.GetCharactersUseCase
import com.hussaintt55.rickmorty.presentation.characters_list.state.CharactersIntent
import com.hussaintt55.rickmorty.presentation.characters_list.state.CharactersUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CharactersViewModel @Inject constructor(
    private val getCharactersUseCase: GetCharactersUseCase
) : ViewModel() {


    private val _state = MutableStateFlow<CharactersUiState>(CharactersUiState.Loading)
    val state: StateFlow<CharactersUiState> = _state.asStateFlow()



    init {
        onIntent(CharactersIntent.Load)
    }

    private fun fetchCharacters() {
        viewModelScope.launch {
            _state.value = CharactersUiState.Loading
            try {
                val characters = getCharactersUseCase()
                _state.value = CharactersUiState.Success(characters)
            } catch (e: Exception) {
                _state.value = CharactersUiState.Error(e.message ?: "Something went wrong")
            }
        }
    }

    fun onIntent(intent: CharactersIntent) {
        when (intent) {
            CharactersIntent.Load,
            CharactersIntent.Retry -> fetchCharacters()
        }
    }
}
