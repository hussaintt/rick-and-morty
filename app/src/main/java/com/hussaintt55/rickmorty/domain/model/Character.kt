package com.hussaintt55.rickmorty.domain.model

data class Character(
    val id: Int,
    val image: String,
    val name: String,
    val status: String,
    val species: String,
    val gender: String,
    val origin: Location,
    val current_location: Location,
    val episodeIds: List<Int> = emptyList()
)
