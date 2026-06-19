package com.example.comurvashiomosdemo.domain.repository

import com.example.comurvashiomosdemo.domain.model.AdBanner

interface AdRepository {
    suspend fun getAds(): List<AdBanner>

}