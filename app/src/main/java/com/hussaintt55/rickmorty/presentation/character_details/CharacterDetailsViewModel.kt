package com.hussaintt55.rickmorty.presentation.character_details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hussaintt55.rickmorty.domain.model.Location
import com.hussaintt55.rickmorty.domain.use_case.GetLocationUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CharacterDetailsViewModel @Inject constructor(
    private val getLocationUseCase: GetLocationUseCase
) : ViewModel() {

    private val _location = MutableStateFlow<Location>(Location(0, "", ""))
    val location: StateFlow<Location> = _location

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    fun fetchLocation(locationId: Int) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val loc = getLocationUseCase(locationId)
                _location.value = loc
            } catch (e: Exception) {
                _error.value = e.message
                println("Error fetching location: ${e.message}")
            } finally {
                _isLoading.value = false
            }
        }
    }
}
