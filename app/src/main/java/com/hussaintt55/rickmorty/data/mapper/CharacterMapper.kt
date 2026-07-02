package com.hussaintt55.rickmorty.data.mapper

import com.hussaintt55.rickmorty.data.remote.dto.Location
import com.hussaintt55.rickmorty.data.remote.dto.LocationsResponse
import com.hussaintt55.rickmorty.data.remote.dto.Origin
import com.hussaintt55.rickmorty.data.remote.dto.Result
import com.hussaintt55.rickmorty.domain.model.Character
import com.hussaintt55.rickmorty.domain.model.Location as DomainLocation

fun Result.toDomain(): Character = Character(
    id = id,
    name = name,
    status = status,
    species = species,
    gender = gender,
    image = image,
    origin = origin.toDomain(),
    current_location = location.toDomain()
)

fun Location.toDomain(): DomainLocation = DomainLocation(
    id = url.split("/").lastOrNull()?.toIntOrNull() ?: 0,
    name = name,
    type = ""
)

fun Origin.toDomain(): DomainLocation = DomainLocation(
    id = url.split("/").lastOrNull()?.toIntOrNull() ?: 0,
    name = name,
    type = ""
)

fun LocationsResponse.toDomain(): DomainLocation = DomainLocation(
    id = id,
    name = name,
    type = type
)

fun List<Result>.toDomain(): List<Character> = map { it.toDomain() }
