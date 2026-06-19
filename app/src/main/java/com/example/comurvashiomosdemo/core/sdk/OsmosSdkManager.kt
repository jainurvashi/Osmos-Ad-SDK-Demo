package com.example.comurvashiomosdemo.core.sdk

import com.example.comurvashiomosdemo.osmosSDK


object OsmosSdkManager {


    // Ad fetching
    fun adFetcher() = osmosSDK.adFetcherSDK()

    // Event tracking
    fun registerEvent() = osmosSDK.registerEvent()


    // Ad rendering
    fun adRenderer() = osmosSDK.adRenderer()
}