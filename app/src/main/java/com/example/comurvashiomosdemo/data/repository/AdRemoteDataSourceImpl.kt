package com.example.comurvashiomosdemo.data.repository

import android.util.Log
import com.ai.osmos.utils.error.ErrorCallback
import com.example.comurvashiomosdemo.core.sdk.OsmosSdkManager
import com.example.comurvashiomosdemo.data.interfaces.AdRemoteDataSource
import com.example.comurvashiomosdemo.domain.model.AdBanner
import org.json.JSONObject
import javax.inject.Inject

class AdRemoteDataSourceImpl @Inject constructor() :
    AdRemoteDataSource {

    override suspend fun getAds(): List<AdBanner> {

        val resp = OsmosSdkManager
            .adFetcher()
            .fetchDisplayAdsWithAu(
                cliUbid = "Any",
                pageType = "demo_page",
                productCount = 10,
                adUnits = listOf("banner_ads"),
                targetingParams = emptyList(),
                errorCallback = object : ErrorCallback {
                    override fun onError(
                        errorCode: String,
                        errorMessage: String,
                        throwable: Throwable?
                    ) {
                        Log.e("AdError", errorMessage)
                    }
                }
            )

        return parseResponse(resp.toString())
    }

    private fun parseResponse(
        response: String
    ): List<AdBanner> {

        val result = mutableListOf<AdBanner>()

        val json = JSONObject(response)

        val responseObj =
            json.getJSONObject("response")

        val dataString =
            responseObj.getString("data")

        val inner =
            JSONObject(dataString)

        val ads =
            inner.optJSONObject("ads")
                ?: return emptyList()

        val bannerArray =
            ads.optJSONArray("banner_ads")
                ?: return emptyList()

        for (i in 0 until bannerArray.length()) {

            val obj =
                bannerArray.getJSONObject(i)

            result.add(
                AdBanner(
                    imageUrl = obj.getJSONObject("elements")
                        .optString("value"),

                    clickTrackingUrl = obj.optString(
                        "click_tracking_url"
                    ),

                    impressionTrackingUrl = obj.optString(
                        "impression_tracking_url"
                    ),

                    destinationUrl = obj.getJSONObject("elements")
                        .optString("destination_url"),

                    uclid = obj.optString("uclid"),
                    height = obj.getJSONObject("elements")
                        .optInt("height"),
                    width = obj.getJSONObject("elements")
                        .optInt("width"),

                )

            )
        }

        return result
    }
}