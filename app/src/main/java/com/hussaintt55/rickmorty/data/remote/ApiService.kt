package com.hussaintt55.rickmorty.data.remote

import com.hussaintt55.rickmorty.data.remote.dto.CharactersResponse
import com.hussaintt55.rickmorty.data.remote.dto.LocationsResponse
import com.hussaintt55.rickmorty.data.remote.dto.Result
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {

    @GET("character")
    suspend fun getCharacters(@Query("page") page: Int = 1): CharactersResponse

    @GET("character/{id}")
    suspend fun getCharacterById(@Path("id") id: Int): Result

    @GET("location/{id}")
    suspend fun getLocationById(@Path("id") id: Int): LocationsResponse
}
