package com.hussaintt55.rickmorty.domain.use_case

import com.hussaintt55.rickmorty.core.network.Resource
import com.hussaintt55.rickmorty.domain.model.Character
import com.hussaintt55.rickmorty.domain.repository.MainRepo
import javax.inject.Inject

class GetCharacterByIdUseCase @Inject constructor(private val repository: MainRepo) {
    suspend operator fun invoke(id: Int): Resource<Character> {
        return repository.getCharacterById(id)
    }
}
