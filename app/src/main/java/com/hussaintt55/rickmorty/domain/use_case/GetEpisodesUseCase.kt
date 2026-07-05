package com.hussaintt55.rickmorty.domain.use_case

import com.hussaintt55.rickmorty.core.network.Resource
import com.hussaintt55.rickmorty.domain.model.Episode
import com.hussaintt55.rickmorty.domain.repository.MainRepo
import javax.inject.Inject

class GetEpisodesUseCase @Inject constructor(private val repository: MainRepo) {
    suspend operator fun invoke(episodeIds: List<Int>): Resource<List<Episode>> {
        return repository.getEpisodesByIds(episodeIds)
    }
}
