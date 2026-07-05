package com.hussaintt55.rickmorty.data.repo

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingSource
import androidx.paging.PagingState
import androidx.paging.testing.asSnapshot
import com.hussaintt55.rickmorty.characterEntity
import com.hussaintt55.rickmorty.core.network.Resource
import com.hussaintt55.rickmorty.data.local.CharacterEntity
import com.hussaintt55.rickmorty.data.remote.ApiService
import com.hussaintt55.rickmorty.episodeDto
import com.hussaintt55.rickmorty.locationsResponse
import com.hussaintt55.rickmorty.resultDto
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import okhttp3.ResponseBody.Companion.toResponseBody
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import retrofit2.HttpException
import retrofit2.Response
import java.io.IOException

private class FakeEntityPagingSource(
    private val items: List<CharacterEntity>
) : PagingSource<Int, CharacterEntity>() {

    override fun getRefreshKey(state: PagingState<Int, CharacterEntity>): Int? = null

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, CharacterEntity> =
        LoadResult.Page(data = items, prevKey = null, nextKey = null)
}

class MainRepoImplTest {

    private lateinit var api: ApiService
    private lateinit var repo: MainRepoImpl

    private val cachedEntities = listOf(
        characterEntity(1),
        characterEntity(2, status = "Dead")
    )

    @Before
    fun setUp() {
        api = mockk()
        repo = MainRepoImpl(
            api = api,
            characterPager = Pager(PagingConfig(pageSize = 20)) {
                FakeEntityPagingSource(cachedEntities)
            }
        )
    }

    @Test
    fun `getCharacters maps cached entities to domain characters`() = runTest {
        val snapshot = repo.getCharacters().asSnapshot()

        assertEquals(listOf(1, 2), snapshot.map { it.id })
        assertEquals("Character 1", snapshot.first().name)
        assertEquals("Dead", snapshot.last().status)
    }

    @Test
    fun `getCharacterById maps dto to domain`() = runTest {
        coEvery { api.getCharacterById(1) } returns resultDto(id = 1)

        val result = repo.getCharacterById(1)

        assertTrue(result is Resource.Success)
        val character = (result as Resource.Success).data
        assertEquals(1, character.id)
        assertEquals("Rick Sanchez", character.name)
        assertEquals(3, character.current_location.id)
        assertEquals(listOf(1, 2), character.episodeIds)
    }

    @Test
    fun `getCharacterById returns error on no internet`() = runTest {
        coEvery { api.getCharacterById(1) } throws IOException()

        val result = repo.getCharacterById(1)

        assertTrue(result is Resource.Error)
        assertEquals("No internet connection", (result as Resource.Error).message)
    }

    @Test
    fun `getCharacterById returns error with code on http exception`() = runTest {
        coEvery { api.getCharacterById(1) } throws
            HttpException(Response.error<Any>(404, "".toResponseBody()))

        val result = repo.getCharacterById(1)

        assertTrue(result is Resource.Error)
        assertEquals(404, (result as Resource.Error).code)
    }

    @Test
    fun `getLocationById maps dto to domain`() = runTest {
        coEvery { api.getLocationById(3) } returns locationsResponse(id = 3)

        val result = repo.getLocationById(3)

        assertTrue(result is Resource.Success)
        val location = (result as Resource.Success).data
        assertEquals(3, location.id)
        assertEquals("Citadel of Ricks", location.name)
        assertEquals("Space station", location.type)
    }

    @Test
    fun `getEpisodesByIds returns empty list without calling api`() = runTest {
        val result = repo.getEpisodesByIds(emptyList())

        assertTrue(result is Resource.Success)
        assertTrue((result as Resource.Success).data.isEmpty())
        coVerify(exactly = 0) { api.getEpisodeById(any()) }
        coVerify(exactly = 0) { api.getEpisodesByIds(any()) }
    }

    @Test
    fun `getEpisodesByIds uses single endpoint for one id`() = runTest {
        coEvery { api.getEpisodeById(1) } returns episodeDto(id = 1)

        val result = repo.getEpisodesByIds(listOf(1))

        assertTrue(result is Resource.Success)
        assertEquals(listOf(1), (result as Resource.Success).data.map { it.id })
        coVerify(exactly = 0) { api.getEpisodesByIds(any()) }
    }

    @Test
    fun `getEpisodesByIds batches multiple ids into one request`() = runTest {
        coEvery { api.getEpisodesByIds("1,2,3") } returns
            listOf(episodeDto(1), episodeDto(2), episodeDto(3))

        val result = repo.getEpisodesByIds(listOf(1, 2, 3))

        assertTrue(result is Resource.Success)
        assertEquals(listOf(1, 2, 3), (result as Resource.Success).data.map { it.id })
        coVerify(exactly = 1) { api.getEpisodesByIds("1,2,3") }
        coVerify(exactly = 0) { api.getEpisodeById(any()) }
    }

    @Test
    fun `getEpisodesByIds returns error on parsing failure`() = runTest {
        coEvery { api.getEpisodesByIds("1,2") } throws
            kotlinx.serialization.SerializationException("boom")

        val result = repo.getEpisodesByIds(listOf(1, 2))

        assertTrue(result is Resource.Error)
        assertEquals("Failed to parse server response", (result as Resource.Error).message)
    }
}
