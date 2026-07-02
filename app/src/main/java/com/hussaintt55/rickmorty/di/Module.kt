package com.hussaintt55.rickmorty.di

import com.hussaintt55.rickmorty.core.network.RetrofitClient
import com.hussaintt55.rickmorty.data.remote.ApiService
import com.hussaintt55.rickmorty.data.repo.MainRepoImpl
import com.hussaintt55.rickmorty.domain.repository.MainRepo
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.create
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object Module {

    @Provides
    @Singleton
    fun provideApiService(): ApiService =
        RetrofitClient.createRetrofit().create(ApiService::class.java)


    @Provides
    @Singleton
    fun provideRepository(api: ApiService): MainRepo =
        MainRepoImpl(api)
}