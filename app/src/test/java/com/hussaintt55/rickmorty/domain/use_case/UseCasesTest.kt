package com.hussaintt55.rickmorty.domain.use_case

import androidx.paging.PagingData
import com.hussaintt55.rickmorty.core.network.Resource
import com.hussaintt55.rickmorty.domain.model.Location
import com.hussaintt55.rickmorty.domain.repository.MainRepo
import com.hussaintt55.rickmorty.domainCharacter
import com.hussaintt55.rickmorty.domainEpisode
import io.mockk.coEvery
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class UseCasesTest {

    private val repo: MainRepo = mockk()

    @Test
    fun `GetCharactersUseCase delegates to repository`() {
        val expected = flowOf(PagingData.from(listOf(domainCharacter(1))))
        every { repo.getCharacters() } returns expected

        assertEquals(expected, GetCharactersUseCase(repo)())
    }

    @Test
    fun `GetCharacterByIdUseCase delegates to repository`() = runTest {
        val expected = Resource.Success(domainCharacter(id = 1))
        coEvery { repo.getCharacterById(1) } returns expected

        assertEquals(expected, GetCharacterByIdUseCase(repo)(1))
    }

    @Test
    fun `GetLocationUseCase delegates to repository`() = runTest {
        val expected = Resource.Success(Location(id = 3, name = "Citadel of Ricks", type = "Space station"))
        coEvery { repo.getLocationById(3) } returns expected

        assertEquals(expected, GetLocationUseCase(repo)(3))
    }

    @Test
    fun `GetEpisodesUseCase delegates to repository`() = runTest {
        val expected = Resource.Success(listOf(domainEpisode(1), domainEpisode(2)))
        coEvery { repo.getEpisodesByIds(listOf(1, 2)) } returns expected

        assertEquals(expected, GetEpisodesUseCase(repo)(listOf(1, 2)))
    }
}
