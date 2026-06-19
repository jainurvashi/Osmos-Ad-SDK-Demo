package com.example.comurvashiomosdemo.data.repository

import android.util.Log
import com.ai.osmos.utils.error.ErrorCallback
import com.example.comurvashiomosdemo.core.sdk.OsmosSdkManager
import com.example.comurvashiomosdemo.domain.repository.ImpressionRepository
import javax.inject.Inject

class ImpressionRepositoryImpl @Inject constructor() :
    ImpressionRepository {

    override suspend fun registerImpression(
        uclid: String
    ) {

        try {
            val response =
                OsmosSdkManager.registerEvent()
                    .registerAdImpressionEvent(
                        cliUbid = "Any",
                        uclid = uclid,
                        position = 1,
                        trackingParams = null,
                        errorCallback = object : ErrorCallback {
                            override fun onError(
                                errorCode: String,
                                errorMessage: String,
                                throwable: Throwable?
                            ) {
                                Log.e(
                                    "Impression",
                                    "Error : $errorMessage"
                                )
                            }
                        }
                    )

            Log.d(
                "Impression",
                "Success Response = $response"
            )

        } catch (e: Exception) {

            Log.d(
                "Impression",
                e.message ?: ""
            )
        }
    }
}