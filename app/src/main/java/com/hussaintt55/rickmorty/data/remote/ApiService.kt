package com.hussaintt55.rickmorty.data.remote

import com.hussaintt55.rickmorty.domain.model.Character
import com.hussaintt55.rickmorty.domain.model.Location
import retrofit2.http.GET

interface ApiService {

    @GET("character")
    suspend fun getCharacters(): List<Character>

    @GET("location")
    suspend fun getLocation(): Location
}