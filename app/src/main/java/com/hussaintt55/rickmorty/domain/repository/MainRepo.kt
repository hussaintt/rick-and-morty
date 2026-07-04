package com.hussaintt55.rickmorty.domain.repository

import com.hussaintt55.rickmorty.domain.model.Character
import com.hussaintt55.rickmorty.domain.model.Location

interface MainRepo {
    suspend fun getCharacters(): List<Character>
    suspend fun getCharacterById(id: Int): Character
    suspend fun getLocationById(id: Int): Location
}
