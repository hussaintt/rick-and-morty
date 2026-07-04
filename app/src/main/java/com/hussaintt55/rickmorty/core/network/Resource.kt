package com.hussaintt55.rickmorty.core.network

import kotlinx.serialization.SerializationException
import retrofit2.HttpException
import java.io.IOException

sealed interface Resource<out T> {
    data class Success<T>(val data: T) : Resource<T>
    data class Error(val message: String, val code: Int? = null) : Resource<Nothing>
    data object Loading : Resource<Nothing>
}

suspend fun <T> safeApiCall(call: suspend () -> T): Resource<T> {
    return try {
        Resource.Success(call())
    } catch (e: HttpException) {
        Resource.Error(e.message(), e.code())
    } catch (e: IOException) {
        Resource.Error("No internet connection")
    } catch (e: SerializationException) {
        Resource.Error("Failed to parse server response")
    } catch (e: Exception) {
        Resource.Error(e.message ?: "An unexpected error occurred")
    }
}
