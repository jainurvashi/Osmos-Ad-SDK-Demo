package com.example.comurvashiomosdemo.domain.repository

import com.ai.osmos.utils.error.ErrorCallback

interface ClickRepository {

    suspend fun registerClick(
        cliUbid: String,
        uclid: String,
        sellerId: String,
        errorCallback: ErrorCallback
    ): Boolean

}