package com.example.comurvashiomosdemo

import android.app.Application
import android.util.Log
import com.ai.osmos.core.OsmosSDK
import com.example.comurvashiomosdemo.core.config.AdLogger
import com.example.comurvashiomosdemo.core.config.SdkConfig
import dagger.hilt.android.HiltAndroidApp


@HiltAndroidApp
class MyApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        try {
            OsmosSDK.clientId(SdkConfig.CLIENT_ID)
                .debug(true) // Without https://
                .displayAdsHost(SdkConfig.DISPLAY_HOST)       // Without https://
                .productAdsHost(SdkConfig.PRODUCT_HOST)
                .buildGlobalInstance()
            AdLogger.sdkInitialized()
        }catch (e: Exception) {
            AdLogger.sdkInitializationFailed(
                e.message ?: "Unknown error"
            )

        }// Creates global instance
    }
}

val osmosSDK = OsmosSDK.globalInstance()