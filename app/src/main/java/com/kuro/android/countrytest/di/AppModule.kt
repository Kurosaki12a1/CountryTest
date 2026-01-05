package com.kuro.android.countrytest.di

import com.kuro.android.countrytest.domain.api.LocationApi
import com.kuro.android.countrytest.domain.impl.LocationApiImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideLocationApi(): LocationApi = LocationApiImpl()
}