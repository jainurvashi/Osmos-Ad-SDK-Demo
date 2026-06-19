package com.example.comurvashiomosdemo.core.config

import android.util.Log
import timber.log.Timber

object AdLogger {

    private const val TAG = "AdSDK"
    fun sdkInitialized() {

        Timber.tag(TAG).d("SDK Initialized")
    }


    fun sdkInitializationFailed(
        error: String
    ){

        Timber.tag(TAG).e("SDK Initialization Failed : $error")
    }

    fun adLoaded() {
        Timber.tag(TAG).d("Ad Loaded")
    }


    fun adFailed(error: String) {
        Timber.tag(TAG).e("Ad Failed : $error")
    }


    fun impressionFired() {
        Timber.tag(TAG).d("Impression Fired")
    }


    fun clickFired() {
        Timber.tag(TAG).d("Click Fired")
    }
}