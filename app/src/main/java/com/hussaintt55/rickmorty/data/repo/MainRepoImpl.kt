package com.hussaintt55.rickmorty.data.repo

import androidx.paging.Pager
import androidx.paging.PagingData
import androidx.paging.map
import com.hussaintt55.rickmorty.core.network.Resource
import com.hussaintt55.rickmorty.core.network.safeApiCall
import com.hussaintt55.rickmorty.data.local.CharacterEntity
import com.hussaintt55.rickmorty.data.mapper.toDomain
import com.hussaintt55.rickmorty.data.remote.ApiService
import com.hussaintt55.rickmorty.domain.model.Character
import com.hussaintt55.rickmorty.domain.model.Episode
import com.hussaintt55.rickmorty.domain.model.Location
import com.hussaintt55.rickmorty.domain.repository.MainRepo
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class MainRepoImpl(
    private val api: ApiService,
    private val characterPager: Pager<Int, CharacterEntity>
) : MainRepo {

    override fun getCharacters(): Flow<PagingData<Character>> =
        characterPager.flow.map { pagingData ->
            pagingData.map { it.toDomain() }
        }

    override suspend fun getCharacterById(id: Int): Resource<Character> {
        return safeApiCall { api.getCharacterById(id).toDomain() }
    }

    override suspend fun getLocationById(id: Int): Resource<Location> {
        return safeApiCall { api.getLocationById(id).toDomain() }
    }

    override suspend fun getEpisodesByIds(ids: List<Int>): Resource<List<Episode>> {
        if (ids.isEmpty()) return Resource.Success(emptyList())
        return safeApiCall {
            // one batch request; the API returns a single object for one id and an array for many
            if (ids.size == 1) {
                listOf(api.getEpisodeById(ids.first()).toDomain())
            } else {
                api.getEpisodesByIds(ids.joinToString(",")).map { it.toDomain() }
            }
        }
    }
}
