package com.hussaintt55.rickmorty

import com.hussaintt55.rickmorty.data.local.CharacterEntity
import com.hussaintt55.rickmorty.data.remote.dto.EpisodeDto
import com.hussaintt55.rickmorty.data.remote.dto.Location
import com.hussaintt55.rickmorty.data.remote.dto.LocationsResponse
import com.hussaintt55.rickmorty.data.remote.dto.Origin
import com.hussaintt55.rickmorty.data.remote.dto.Result
import com.hussaintt55.rickmorty.domain.model.Character
import com.hussaintt55.rickmorty.domain.model.Episode
import com.hussaintt55.rickmorty.domain.model.Location as DomainLocation

fun resultDto(id: Int = 1) = Result(
    id = id,
    name = "Rick Sanchez",
    status = "Alive",
    species = "Human",
    type = "",
    gender = "Male",
    origin = Origin(name = "Earth (C-137)", url = "https://rickandmortyapi.com/api/location/1"),
    location = Location(name = "Citadel of Ricks", url = "https://rickandmortyapi.com/api/location/3"),
    image = "https://rickandmortyapi.com/api/character/avatar/$id.jpeg",
    episode = listOf(
        "https://rickandmortyapi.com/api/episode/1",
        "https://rickandmortyapi.com/api/episode/2"
    ),
    url = "https://rickandmortyapi.com/api/character/$id",
    created = ""
)

fun episodeDto(id: Int = 1) = EpisodeDto(
    id = id,
    name = "Pilot",
    airDate = "December 2, 2013",
    episode = "S01E01",
    characters = emptyList(),
    url = "https://rickandmortyapi.com/api/episode/$id",
    created = ""
)

fun locationsResponse(id: Int = 3) = LocationsResponse(
    id = id,
    name = "Citadel of Ricks",
    type = "Space station",
    dimension = "unknown",
    residents = emptyList(),
    url = "https://rickandmortyapi.com/api/location/$id",
    created = ""
)

fun domainCharacter(
    id: Int = 1,
    locationId: Int = 3,
    episodeIds: List<Int> = listOf(1, 2)
) = Character(
    id = id,
    image = "image",
    name = "Rick Sanchez",
    status = "Alive",
    species = "Human",
    gender = "Male",
    origin = DomainLocation(id = 1, name = "Earth (C-137)", type = ""),
    current_location = DomainLocation(id = locationId, name = "Citadel of Ricks", type = ""),
    episodeIds = episodeIds
)

fun domainEpisode(id: Int = 1) = Episode(
    id = id,
    name = "Pilot",
    airDate = "December 2, 2013",
    code = "S01E01"
)

fun characterEntity(id: Int, status: String = "Alive") = CharacterEntity(
    id = id,
    name = "Character $id",
    status = status,
    species = "Human",
    gender = "Male",
    image = "image",
    originId = 1,
    originName = "Earth",
    locationId = 3,
    locationName = "Citadel"
)
