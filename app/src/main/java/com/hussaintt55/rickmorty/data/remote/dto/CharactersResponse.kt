package com.hussaintt55.rickmorty.data.remote.dto


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CharactersResponse(
    @SerialName("info")
    val info: Info,
    @SerialName("results")
    val results: List<Result>
)