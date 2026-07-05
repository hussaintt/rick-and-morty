package com.hussaintt55.rickmorty.data.mapper

import com.hussaintt55.rickmorty.data.local.CharacterEntity
import com.hussaintt55.rickmorty.data.remote.dto.EpisodeDto
import com.hussaintt55.rickmorty.data.remote.dto.Location
import com.hussaintt55.rickmorty.data.remote.dto.LocationsResponse
import com.hussaintt55.rickmorty.data.remote.dto.Origin
import com.hussaintt55.rickmorty.data.remote.dto.Result
import com.hussaintt55.rickmorty.domain.model.Character
import com.hussaintt55.rickmorty.domain.model.Episode
import com.hussaintt55.rickmorty.domain.model.Location as DomainLocation

fun Result.toDomain(): Character = Character(
    id = id,
    name = name,
    status = status,
    species = species,
    gender = gender,
    image = image,
    origin = origin.toDomain(),
    current_location = location.toDomain(),
    episodeIds = episode.mapNotNull { it.split("/").lastOrNull()?.toIntOrNull() }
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

fun EpisodeDto.toDomain(): Episode = Episode(
    id = id,
    name = name,
    airDate = airDate,
    code = episode
)

fun List<Result>.toDomain(): List<Character> = map { it.toDomain() }

fun Result.toEntity(): CharacterEntity = CharacterEntity(
    id = id,
    name = name,
    status = status,
    species = species,
    gender = gender,
    image = image,
    originId = origin.url.split("/").lastOrNull()?.toIntOrNull() ?: 0,
    originName = origin.name,
    locationId = location.url.split("/").lastOrNull()?.toIntOrNull() ?: 0,
    locationName = location.name
)

fun CharacterEntity.toDomain(): Character = Character(
    id = id,
    name = name,
    status = status,
    species = species,
    gender = gender,
    image = image,
    origin = DomainLocation(id = originId, name = originName, type = ""),
    current_location = DomainLocation(id = locationId, name = locationName, type = "")
)
