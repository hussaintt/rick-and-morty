package com.hussaintt55.rickmorty.data.repo

import com.hussaintt55.rickmorty.data.mapper.toDomain
import com.hussaintt55.rickmorty.data.remote.ApiService
import com.hussaintt55.rickmorty.domain.model.Character
import com.hussaintt55.rickmorty.domain.model.Location
import com.hussaintt55.rickmorty.domain.repository.MainRepo

class MainRepoImpl(private val api: ApiService) : MainRepo {

    private var cachedCharacters: List<Character> = emptyList()

    override suspend fun getCharacters(): List<Character> {
        val characters = api.getCharacters().results.toDomain()
        cachedCharacters = characters
        return characters
    }

    override suspend fun getCharacterById(id: Int): Character {
        return cachedCharacters.find { it.id == id } ?: api.getCharacterById(id).toDomain()
    }

    override suspend fun getLocationById(id: Int): Location {
        return api.getLocationById(id).toDomain()
    }
}
