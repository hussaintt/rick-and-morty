package com.hussaintt55.rickmorty.domain.use_case

import com.hussaintt55.rickmorty.domain.model.Character
import com.hussaintt55.rickmorty.domain.repository.MainRepo
import javax.inject.Inject

class GetCharactersUseCase @Inject constructor(private val repository: MainRepo) {
    suspend operator fun invoke(): List<Character> {
        return repository.getCharacters()
    }
}