package com.example.comurvashiomosdemo.domain.repository

interface ImpressionRepository {

    suspend fun registerImpression(
        uclid: String
    )
}