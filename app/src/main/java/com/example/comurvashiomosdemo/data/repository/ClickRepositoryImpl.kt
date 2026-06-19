package com.example.comurvashiomosdemo.data.repository

import android.util.Log
import com.ai.osmos.models.events.TrackingParams
import com.ai.osmos.utils.error.ErrorCallback
import com.example.comurvashiomosdemo.domain.repository.ClickRepository
import com.example.comurvashiomosdemo.core.sdk.OsmosSdkManager
import javax.inject.Inject


class ClickRepositoryImpl @Inject constructor(
) : ClickRepository {


    override suspend fun registerClick(
        cliUbid: String,
        uclid: String,
        sellerId: String,
        errorCallback: ErrorCallback
    ): Boolean {

        return try {

            val trackingParams =
                TrackingParams.builder()
                    .sellerId(sellerId)
                    .build()


            val response =
                OsmosSdkManager.registerEvent().registerAdClickEvent(

                    cliUbid = cliUbid,

                    uclid = uclid,

                    trackingParams = trackingParams,

                    errorCallback = errorCallback
                )


            Log.d(
                "ClickEvent",
                "Click response : $response"
            )


             true


        } catch (e: Exception) {

            Log.e(
                "ClickEvent",
                "Click exception",
                e
            )

            false
        }
    }
}