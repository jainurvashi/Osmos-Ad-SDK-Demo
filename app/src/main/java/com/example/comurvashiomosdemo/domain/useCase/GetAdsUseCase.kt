package com.example.comurvashiomosdemo.domain.useCase

import com.example.comurvashiomosdemo.domain.model.AdBanner
import com.example.comurvashiomosdemo.domain.repository.AdRepository
import javax.inject.Inject

class GetAdsUseCase @Inject constructor(
    private val repository: AdRepository
) {
    suspend operator fun invoke(): List<AdBanner> {
        return repository.getAds()
    }
}