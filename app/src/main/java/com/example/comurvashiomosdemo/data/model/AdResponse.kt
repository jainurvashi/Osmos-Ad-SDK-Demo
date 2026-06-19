package com.example.comurvashiosmosadsdemo.data.model

data class AdResponse(
    val ads: Ads?
)

data class Ads(
    val banner_ads: List<BannerAd>?
)

data class BannerAd(
    val imageUrl: String,
    val destinationUrl: String,
    val impressionTrackingUrl: String,
    val clickTrackingUrl: String,
    val width: Int,
    val height: Int
)

data class Elements(
    val value: String?,              // image url
    val destination_url: String?     // click url
)