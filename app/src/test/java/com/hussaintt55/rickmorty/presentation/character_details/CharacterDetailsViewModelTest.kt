package com.hussaintt55.rickmorty.presentation.character_details

import com.hussaintt55.rickmorty.MainDispatcherRule
import com.hussaintt55.rickmorty.core.network.Resource
import com.hussaintt55.rickmorty.domain.model.Location
import com.hussaintt55.rickmorty.domain.use_case.GetCharacterByIdUseCase
import com.hussaintt55.rickmorty.domain.use_case.GetEpisodesUseCase
import com.hussaintt55.rickmorty.domain.use_case.GetLocationUseCase
import com.hussaintt55.rickmorty.domainCharacter
import com.hussaintt55.rickmorty.domainEpisode
import com.hussaintt55.rickmorty.presentation.character_details.state.CharacterDetailsIntent
import com.hussaintt55.rickmorty.presentation.character_details.state.CharacterDetailsUiState
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class CharacterDetailsViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private lateinit var getCharacterByIdUseCase: GetCharacterByIdUseCase
    private lateinit var getLocationUseCase: GetLocationUseCase
    private lateinit var getEpisodesUseCase: GetEpisodesUseCase
    private lateinit var viewModel: CharacterDetailsViewModel

    @Before
    fun setUp() {
        getCharacterByIdUseCase = mockk()
        getLocationUseCase = mockk()
        getEpisodesUseCase = mockk()
        viewModel = CharacterDetailsViewModel(
            getCharacterByIdUseCase,
            getLocationUseCase,
            getEpisodesUseCase
        )
    }

    @Test
    fun `load shows character details on success`() = runTest {
        val character = domainCharacter(locationId = 0, episodeIds = emptyList())
        coEvery { getCharacterByIdUseCase(1) } returns Resource.Success(character)

        viewModel.onIntent(CharacterDetailsIntent.Load(1))

        val state = viewModel.state.value
        assertTrue(state is CharacterDetailsUiState.Success)
        assertEquals(character, (state as CharacterDetailsUiState.Success).characterDetails)
        assertFalse(state.isEpisodesLoading)
        coVerify(exactly = 0) { getEpisodesUseCase(any()) }
        coVerify(exactly = 0) { getLocationUseCase(any()) }
    }

    @Test
    fun `load shows error state when character fetch fails`() = runTest {
        coEvery { getCharacterByIdUseCase(1) } returns Resource.Error("No internet connection")

        viewModel.onIntent(CharacterDetailsIntent.Load(1))

        val state = viewModel.state.value
        assertTrue(state is CharacterDetailsUiState.Error)
        assertEquals("No internet connection", (state as CharacterDetailsUiState.Error).message)
    }

    @Test
    fun `location result merges into character`() = runTest {
        val character = domainCharacter(locationId = 3, episodeIds = emptyList())
        val fullLocation = Location(id = 3, name = "Citadel of Ricks", type = "Space station")
        coEvery { getCharacterByIdUseCase(1) } returns Resource.Success(character)
        coEvery { getLocationUseCase(3) } returns Resource.Success(fullLocation)

        viewModel.onIntent(CharacterDetailsIntent.Load(1))

        val state = viewModel.state.value as CharacterDetailsUiState.Success
        assertEquals(fullLocation, state.characterDetails.current_location)
    }

    @Test
    fun `episodes success populates episodes`() = runTest {
        val character = domainCharacter(locationId = 0, episodeIds = listOf(1, 2))
        val episodes = listOf(domainEpisode(1), domainEpisode(2))
        coEvery { getCharacterByIdUseCase(1) } returns Resource.Success(character)
        coEvery { getEpisodesUseCase(listOf(1, 2)) } returns Resource.Success(episodes)

        viewModel.onIntent(CharacterDetailsIntent.Load(1))

        val state = viewModel.state.value as CharacterDetailsUiState.Success
        assertEquals(episodes, state.episodes)
        assertFalse(state.isEpisodesLoading)
        assertEquals(null, state.episodesError)
    }

    @Test
    fun `episodes error keeps character and sets episodesError`() = runTest {
        val character = domainCharacter(locationId = 0, episodeIds = listOf(1, 2))
        coEvery { getCharacterByIdUseCase(1) } returns Resource.Success(character)
        coEvery { getEpisodesUseCase(listOf(1, 2)) } returns Resource.Error("No internet connection")

        viewModel.onIntent(CharacterDetailsIntent.Load(1))

        val state = viewModel.state.value as CharacterDetailsUiState.Success
        assertEquals(character, state.characterDetails)
        assertNotNull(state.episodesError)
        assertFalse(state.isEpisodesLoading)
        assertTrue(state.episodes.isEmpty())
    }

    @Test
    fun `location merge is not lost when episodes load after it`() = runTest {
        val character = domainCharacter(locationId = 3, episodeIds = listOf(1))
        val fullLocation = Location(id = 3, name = "Citadel of Ricks", type = "Space station")
        val episodes = listOf(domainEpisode(1))
        coEvery { getCharacterByIdUseCase(1) } returns Resource.Success(character)
        coEvery { getLocationUseCase(3) } returns Resource.Success(fullLocation)
        coEvery { getEpisodesUseCase(listOf(1)) } returns Resource.Success(episodes)

        viewModel.onIntent(CharacterDetailsIntent.Load(1))

        val state = viewModel.state.value as CharacterDetailsUiState.Success
        assertEquals(fullLocation, state.characterDetails.current_location)
        assertEquals(episodes, state.episodes)
    }

    @Test
    fun `retry refetches after error`() = runTest {
        val character = domainCharacter(locationId = 0, episodeIds = emptyList())
        coEvery { getCharacterByIdUseCase(1) } returns Resource.Error("timeout")
        viewModel.onIntent(CharacterDetailsIntent.Load(1))
        assertTrue(viewModel.state.value is CharacterDetailsUiState.Error)

        coEvery { getCharacterByIdUseCase(1) } returns Resource.Success(character)
        viewModel.onIntent(CharacterDetailsIntent.Retry(1))

        assertTrue(viewModel.state.value is CharacterDetailsUiState.Success)
    }
}
