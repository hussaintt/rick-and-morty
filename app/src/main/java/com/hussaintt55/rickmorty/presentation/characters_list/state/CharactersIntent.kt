package com.hussaintt55.rickmorty.presentation.characters_list.state

sealed class CharactersIntent {
    data object Load : CharactersIntent()
    data object Retry: CharactersIntent()
}