package com.example.comurvashiomosdemo.data.repository

import com.example.comurvashiomosdemo.data.interfaces.AdRemoteDataSource
import com.example.comurvashiomosdemo.domain.model.AdBanner
import com.example.comurvashiomosdemo.domain.repository.AdRepository
import javax.inject.Inject

class AdRepositoryImpl @Inject constructor(
    private val remoteDataSource: AdRemoteDataSource
) : AdRepository {

    override suspend fun getAds(): List<AdBanner> {
        return remoteDataSource.getAds()
    }

}