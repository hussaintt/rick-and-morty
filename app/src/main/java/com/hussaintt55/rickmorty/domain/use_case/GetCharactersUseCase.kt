package com.hussaintt55.rickmorty.domain.use_case

import androidx.paging.PagingData
import com.hussaintt55.rickmorty.domain.model.Character
import com.hussaintt55.rickmorty.domain.repository.MainRepo
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetCharactersUseCase @Inject constructor(private val repository: MainRepo) {
    operator fun invoke(): Flow<PagingData<Character>> {
        return repository.getCharacters()
    }
}
