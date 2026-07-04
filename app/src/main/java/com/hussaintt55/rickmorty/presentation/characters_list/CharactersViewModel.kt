package com.hussaintt55.rickmorty.presentation.characters_list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.Pager
import androidx.paging.cachedIn
import androidx.paging.filter
import androidx.paging.map
import com.hussaintt55.rickmorty.data.local.CharacterEntity
import com.hussaintt55.rickmorty.data.mapper.toDomain
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import javax.inject.Inject

enum class StatusFilter { All, Alive, Dead, Unknown }

@HiltViewModel
class CharactersViewModel @Inject constructor(
    pager: Pager<Int, CharacterEntity>
) : ViewModel() {

    private val _selectedFilter = MutableStateFlow(StatusFilter.All)
    val selectedFilter = _selectedFilter.asStateFlow()

    val charactersPagingFlow = pager.flow
        .cachedIn(viewModelScope)
        .combine(_selectedFilter) { pagingData, filter ->
            pagingData
                .map { it.toDomain() }
                .let { data ->
                    if (filter == StatusFilter.All) data
                    else data.filter { it.status.equals(filter.name, ignoreCase = true) }
                }
        }

    fun setFilter(filter: StatusFilter) {
        _selectedFilter.value = filter
    }
}
