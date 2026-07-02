package com.hussaintt55.rickmorty.data.repo

import com.hussaintt55.rickmorty.data.mapper.toDomain
import com.hussaintt55.rickmorty.data.remote.ApiService
import com.hussaintt55.rickmorty.domain.model.Character
import com.hussaintt55.rickmorty.domain.model.Location
import com.hussaintt55.rickmorty.domain.repository.MainRepo

class MainRepoImpl(private val api: ApiService) : MainRepo {

    override suspend fun getCharacters(): List<Character> {
        return try {
            val response = api.getCharacters()
            val characters = response.results.toDomain()
            characters
        } catch (e: Exception) {
            e.printStackTrace()
            throw e
        }
    }

    override suspend fun getLocationById(id: Int): Location {
        return try {
            val locationDetail = api.getLocationById(id)
            val location = locationDetail.toDomain()
            locationDetail.residents.take(5).forEach { residentUrl ->
                val residentId = residentUrl.split("/").last()
                println("   └─ Character ID: $residentId")
            }
            if (locationDetail.residents.size > 5) {
                println("   └─ ... and ${locationDetail.residents.size - 5} more residents")
            }

            location
        } catch (e: Exception) {
            println("Error Type: ${e::class.simpleName}")
            println("Error Message: ${e.message}")
            e.printStackTrace()
            throw e
        }
    }
}
