package com.example.pawpulsecare.di

import com.example.pawpulsecare.data.repository.PetHealthRepositoryImpl
import com.example.pawpulsecare.domain.repository.PetHealthRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    @Singleton
    abstract fun bindPetHealthRepository(impl: PetHealthRepositoryImpl): PetHealthRepository
}
