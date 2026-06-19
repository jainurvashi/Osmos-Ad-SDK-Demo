package com.example.comurvashiomosdemo.core.di

import com.example.comurvashiomosdemo.data.interfaces.AdRemoteDataSource
import com.example.comurvashiomosdemo.data.repository.AdRemoteDataSourceImpl
import com.example.comurvashiomosdemo.data.repository.AdRepositoryImpl
import com.example.comurvashiomosdemo.data.repository.ClickRepositoryImpl
import com.example.comurvashiomosdemo.data.repository.ImpressionRepositoryImpl
import com.example.comurvashiomosdemo.domain.repository.AdRepository
import com.example.comurvashiomosdemo.domain.repository.ClickRepository
import com.example.comurvashiomosdemo.domain.repository.ImpressionRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AdModule {

    @Provides
    @Singleton
    fun provideRemoteDataSource(
    ): AdRemoteDataSource {

        return AdRemoteDataSourceImpl()
    }

    @Provides
    @Singleton
    fun provideRepository(
        remoteDataSource: AdRemoteDataSource
    ): AdRepository {

        return AdRepositoryImpl(
            remoteDataSource
        )
    }
    @Provides
    @Singleton
    fun provideImpressionRepository(): ImpressionRepository {
        return ImpressionRepositoryImpl()
    }

    // ADD THIS
    @Provides
    @Singleton
    fun provideClickRepository(): ClickRepository {

        return ClickRepositoryImpl()
    }
}