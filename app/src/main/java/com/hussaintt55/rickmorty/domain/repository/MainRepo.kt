package com.hussaintt55.rickmorty.domain.repository

import androidx.paging.PagingData
import com.hussaintt55.rickmorty.core.network.Resource
import com.hussaintt55.rickmorty.domain.model.Character
import com.hussaintt55.rickmorty.domain.model.Episode
import com.hussaintt55.rickmorty.domain.model.Location
import kotlinx.coroutines.flow.Flow

interface MainRepo {
    fun getCharacters(): Flow<PagingData<Character>>
    suspend fun getCharacterById(id: Int): Resource<Character>
    suspend fun getLocationById(id: Int): Resource<Location>
    suspend fun getEpisodesByIds(ids: List<Int>): Resource<List<Episode>>
}
