package com.example.comurvashiomosdemo.presentation

import androidx.compose.foundation.clickable
import androidx.compose.runtime.collectAsState
import com.example.comurvashiomosdemo.presentation.viewModel.AdViewModel
import android.content.Intent
import android.content.res.Resources
import android.net.Uri
import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.boundsInWindow
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.example.comurvashiomosdemo.core.config.AdLogger
import com.example.comurvashiomosdemo.core.config.VisibilityTracker
import timber.log.Timber

@Composable
fun AdScreen(
    viewModel: AdViewModel = hiltViewModel()
) {

    val state by viewModel.uiState.collectAsState()

    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Top
    ) {

        Button(
            onClick = {
                viewModel.loadAds()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Load Ad")
        }

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)
        ) {

            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {

                when (val current = state) {

                    AdUiState.Loading -> {

                        CircularProgressIndicator()
                    }

                    is AdUiState.Success -> {
                        AdLogger.adLoaded()
                        val ad =
                            current.ads.firstOrNull()

                        if (ad == null) {

                            Text("Ad not available")

                        } else {

                            var impressionSent by rememberSaveable {
                                mutableStateOf(false)
                            }

                            AsyncImage(
                                model = ad.imageUrl,
                                contentDescription = "Banner Ad",
                                contentScale = ContentScale.Fit,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .aspectRatio(
                                        ad.width.toFloat() /
                                                ad.height.toFloat()
                                    )

                                    // Click Handling
                                    .clickable {
                                        if(
                                            ad.destinationUrl.isNullOrEmpty()
                                        ){

                                            Timber.tag("AdClick").e("Missing destination url")

                                            return@clickable
                                        }
                                        viewModel.onAdClick(
                                            cliUbid = "Any",
                                            uclid = ad.uclid

                                        )
                                        AdLogger.clickFired()
                                        context.startActivity(
                                            Intent(
                                                Intent.ACTION_VIEW,
                                                Uri.parse(
                                                    ad.destinationUrl
                                                )
                                            )
                                        )
                                    }

                                    // Impression Tracking
                                    .onGloballyPositioned { coordinates ->


                                        if (impressionSent)
                                            return@onGloballyPositioned


                                        if (
                                            VisibilityTracker
                                                .isVisible50Percent(
                                                    coordinates
                                                )
                                        ) {


                                            impressionSent = true


                                            viewModel.registerImpression(
                                                ad.uclid
                                            )


                                            AdLogger.impressionFired()
                                        }
                                    }
                            )
                        }
                    }

                    is AdUiState.Error -> {

                        AdLogger.adFailed(
                            "Ad response failed"
                        )
                        Column(
                            horizontalAlignment =
                                Alignment.CenterHorizontally
                        ){

                            Text(
                                text = "Ad not available"
                            )


                            Button(
                                onClick = {
                                    viewModel.loadAds()
                                }
                            ){

                                Text("Retry")
                            }
                        }
                    }

                    else -> {

                        Text("Tap Load Ad")
                    }
                }
            }
        }
    }
}
