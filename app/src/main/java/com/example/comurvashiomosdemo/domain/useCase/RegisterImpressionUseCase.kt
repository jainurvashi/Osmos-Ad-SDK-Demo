package com.example.comurvashiomosdemo.domain.useCase

import com.example.comurvashiomosdemo.domain.repository.ImpressionRepository
import javax.inject.Inject

class RegisterImpressionUseCase @Inject constructor(
    private val repository: ImpressionRepository
) {

    suspend operator fun invoke(
        uclid: String
    ) {
        repository.registerImpression(
            uclid
        )
    }
}