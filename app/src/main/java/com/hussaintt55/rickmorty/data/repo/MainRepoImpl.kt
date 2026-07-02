package com.hussaintt55.rickmorty.data.repo

import com.hussaintt55.rickmorty.data.remote.ApiService
import com.hussaintt55.rickmorty.domain.model.Character
import com.hussaintt55.rickmorty.domain.model.Location
import com.hussaintt55.rickmorty.domain.repository.MainRepo

class MainRepoImpl(private val api : ApiService): MainRepo {



    override suspend fun getLocation(): Location {
        return api.getLocation()
    }

    override suspend fun getCharacters(): List<Character> {
        return api.getCharacters()
    }
}