package com.example.comurvashiomosdemo.domain.useCase

import com.ai.osmos.utils.error.ErrorCallback
import com.example.comurvashiomosdemo.domain.repository.ClickRepository
import javax.inject.Inject

class RegisterClickUseCase @Inject constructor(
    private val repository: ClickRepository
) {


    suspend operator fun invoke(
        cliUbid: String,
        uclid: String,
        sellerId: String,
        errorCallback: ErrorCallback
    ): Boolean {


        return repository.registerClick(
            cliUbid,
            uclid,
            sellerId,
            errorCallback
        )
    }
}