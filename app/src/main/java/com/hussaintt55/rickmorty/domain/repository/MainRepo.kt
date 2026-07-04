package com.hussaintt55.rickmorty.domain.repository

import com.hussaintt55.rickmorty.core.network.Resource
import com.hussaintt55.rickmorty.domain.model.Character
import com.hussaintt55.rickmorty.domain.model.Location

interface MainRepo {
    suspend fun getCharacters(): Resource<List<Character>>
    suspend fun getCharacterById(id: Int): Resource<Character>
    suspend fun getLocationById(id: Int): Resource<Location>
}
