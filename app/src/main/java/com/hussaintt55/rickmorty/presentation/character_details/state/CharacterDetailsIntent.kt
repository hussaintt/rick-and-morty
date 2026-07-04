package com.hussaintt55.rickmorty.presentation.character_details.state

sealed class CharacterDetailsIntent {
    data class Load(val characterId: Int) : CharacterDetailsIntent()
    data class Retry(val characterId: Int) : CharacterDetailsIntent()
}
