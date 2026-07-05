package com.hussaintt55.rickmorty.presentation.characters_list

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingSource
import androidx.paging.PagingState
import androidx.paging.testing.asSnapshot
import com.hussaintt55.rickmorty.MainDispatcherRule
import com.hussaintt55.rickmorty.domain.model.Character
import com.hussaintt55.rickmorty.domain.repository.MainRepo
import com.hussaintt55.rickmorty.domain.use_case.GetCharactersUseCase
import com.hussaintt55.rickmorty.domainCharacter
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

private class FakeCharacterPagingSource(
    private val items: List<Character>
) : PagingSource<Int, Character>() {

    override fun getRefreshKey(state: PagingState<Int, Character>): Int? = null

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Character> =
        LoadResult.Page(data = items, prevKey = null, nextKey = null)
}

class CharactersViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val characters = listOf(
        domainCharacter(1),
        domainCharacter(2).copy(status = "Dead"),
        domainCharacter(3).copy(status = "unknown")
    )

    private fun buildViewModel(): CharactersViewModel {
        val repo = mockk<MainRepo>()
        every { repo.getCharacters() } returns
            Pager(PagingConfig(pageSize = 20)) { FakeCharacterPagingSource(characters) }.flow
        return CharactersViewModel(GetCharactersUseCase(repo))
    }

    @Test
    fun `paging flow exposes domain characters from the use case`() = runTest {
        val viewModel = buildViewModel()

        val snapshot = viewModel.charactersPagingFlow.asSnapshot()

        assertEquals(listOf(1, 2, 3), snapshot.map { it.id })
        assertEquals("Rick Sanchez", snapshot.first().name)
        assertEquals("Alive", snapshot.first().status)
    }

    @Test
    fun `alive filter keeps only alive characters`() = runTest {
        val viewModel = buildViewModel()
        viewModel.setFilter(StatusFilter.Alive)

        val snapshot = viewModel.charactersPagingFlow.asSnapshot()

        assertEquals(listOf(1), snapshot.map { it.id })
    }

    @Test
    fun `unknown filter matches case-insensitively`() = runTest {
        val viewModel = buildViewModel()
        viewModel.setFilter(StatusFilter.Unknown)

        val snapshot = viewModel.charactersPagingFlow.asSnapshot()

        assertEquals(listOf(3), snapshot.map { it.id })
    }

    @Test
    fun `setFilter updates selected filter state`() {
        val viewModel = buildViewModel()

        viewModel.setFilter(StatusFilter.Dead)

        assertEquals(StatusFilter.Dead, viewModel.selectedFilter.value)
    }
}
