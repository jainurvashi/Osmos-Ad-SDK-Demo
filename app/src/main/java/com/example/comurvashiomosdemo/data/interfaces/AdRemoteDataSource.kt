package com.example.comurvashiomosdemo.data.interfaces

import com.example.comurvashiomosdemo.domain.model.AdBanner

interface AdRemoteDataSource {
    suspend fun getAds(): List<AdBanner>
}