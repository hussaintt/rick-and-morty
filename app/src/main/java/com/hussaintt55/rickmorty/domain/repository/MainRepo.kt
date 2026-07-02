package com.hussaintt55.rickmorty.domain.repository

import com.hussaintt55.rickmorty.domain.model.Character
import com.hussaintt55.rickmorty.domain.model.Location

interface MainRepo {
    suspend fun getLocation(): Location
    suspend fun getCharacters (): List<Character>
}