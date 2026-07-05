package com.hussaintt55.rickmorty.presentation.characters_list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import androidx.paging.filter
import com.hussaintt55.rickmorty.domain.use_case.GetCharactersUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import javax.inject.Inject

enum class StatusFilter { All, Alive, Dead, Unknown }

@HiltViewModel
class CharactersViewModel @Inject constructor(
    getCharactersUseCase: GetCharactersUseCase
) : ViewModel() {

    private val _selectedFilter = MutableStateFlow(StatusFilter.All)
    val selectedFilter = _selectedFilter.asStateFlow()

    val charactersPagingFlow = getCharactersUseCase()
        .cachedIn(viewModelScope)
        .combine(_selectedFilter) { pagingData, filter ->
            if (filter == StatusFilter.All) pagingData
            else pagingData.filter { it.status.equals(filter.name, ignoreCase = true) }
        }

    fun setFilter(filter: StatusFilter) {
        _selectedFilter.value = filter
    }
}
