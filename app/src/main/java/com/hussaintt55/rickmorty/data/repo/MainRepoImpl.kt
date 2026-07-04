package com.hussaintt55.rickmorty.data.repo

import com.hussaintt55.rickmorty.core.network.Resource
import com.hussaintt55.rickmorty.core.network.safeApiCall
import com.hussaintt55.rickmorty.data.mapper.toDomain
import com.hussaintt55.rickmorty.data.remote.ApiService
import com.hussaintt55.rickmorty.domain.model.Character
import com.hussaintt55.rickmorty.domain.model.Location
import com.hussaintt55.rickmorty.domain.repository.MainRepo

class MainRepoImpl(private val api: ApiService) : MainRepo {

    private var cachedCharacters: List<Character> = emptyList()

    override suspend fun getCharacters(): Resource<List<Character>> {
        return safeApiCall {
            val characters = api.getCharacters().results.toDomain()
            cachedCharacters = characters
            characters
        }
    }

    override suspend fun getCharacterById(id: Int): Resource<Character> {
        val cached = cachedCharacters.find { it.id == id }
        if (cached != null) return Resource.Success(cached)
        return safeApiCall { api.getCharacterById(id).toDomain() }
    }

    override suspend fun getLocationById(id: Int): Resource<Location> {
        return safeApiCall { api.getLocationById(id).toDomain() }
    }
}
