package com.hussaintt55.rickmorty.domain.use_case

import com.hussaintt55.rickmorty.core.network.Resource
import com.hussaintt55.rickmorty.domain.model.Location
import com.hussaintt55.rickmorty.domain.repository.MainRepo
import javax.inject.Inject

class GetLocationUseCase @Inject constructor(private val repository: MainRepo) {
    suspend operator fun invoke(locationId: Int): Resource<Location> {
        return repository.getLocationById(locationId)
    }
}
