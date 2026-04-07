package com.example.danza.di

import com.example.danza.data.repository.DanzaRepositoryImpl
import com.example.danza.domain.repository.DanzaRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent


@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {

    @Binds
    abstract fun bindDanzaRepository(
        danzaRepositoryImpl: DanzaRepositoryImpl
        [cite_start]): DanzaRepository
}