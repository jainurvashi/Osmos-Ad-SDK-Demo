package com.example.comurvashiomosdemo.domain.model

data class AdBanner(
    val imageUrl: String,
    val clickTrackingUrl: String,
    val impressionTrackingUrl: String,
    val destinationUrl: String,
    val uclid: String,
    val height: Int,
    val width: Int,

    )
