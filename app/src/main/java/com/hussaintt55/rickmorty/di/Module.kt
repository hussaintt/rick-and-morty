package com.hussaintt55.rickmorty.di

import android.content.Context
import androidx.paging.ExperimentalPagingApi
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.room.Room
import com.hussaintt55.rickmorty.core.network.RetrofitClient
import com.hussaintt55.rickmorty.data.local.CharacterEntity
import com.hussaintt55.rickmorty.data.local.RickMortyDatabase
import com.hussaintt55.rickmorty.data.remote.ApiService
import com.hussaintt55.rickmorty.data.remote.CharacterRemoteMediator
import com.hussaintt55.rickmorty.data.repo.MainRepoImpl
import com.hussaintt55.rickmorty.domain.repository.MainRepo
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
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
    fun provideDatabase(@ApplicationContext context: Context): RickMortyDatabase =
        Room.databaseBuilder(
            context,
            RickMortyDatabase::class.java,
            "rickmorty.db"
        ).build()

    @OptIn(ExperimentalPagingApi::class)
    @Provides
    @Singleton
    fun provideCharacterPager(
        db: RickMortyDatabase,
        api: ApiService
    ): Pager<Int, CharacterEntity> =
        Pager(
            config = PagingConfig(pageSize = 20),
            remoteMediator = CharacterRemoteMediator(
                db = db,
                api = api
            ),
            pagingSourceFactory = {
                db.dao.pagingSource()
            }
        )

    @Provides
    @Singleton
    fun provideRepository(
        api: ApiService,
        characterPager: Pager<Int, CharacterEntity>
    ): MainRepo = MainRepoImpl(api, characterPager)
}
