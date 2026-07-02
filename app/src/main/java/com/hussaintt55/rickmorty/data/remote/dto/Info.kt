package com.hussaintt55.rickmorty.data.remote.dto


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Info(
    @SerialName("count")
    val count: Int,
    @SerialName("next")
    val next: String? = null,
    @SerialName("pages")
    val pages: Int,
    @SerialName("prev")
    val prev: String? = null
)