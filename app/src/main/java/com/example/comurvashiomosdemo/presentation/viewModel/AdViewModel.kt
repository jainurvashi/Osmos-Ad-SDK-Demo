package com.example.comurvashiomosdemo.presentation.viewModel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ai.osmos.utils.error.ErrorCallback
import com.example.comurvashiomosdemo.core.config.AdLogger
import com.example.comurvashiomosdemo.domain.useCase.GetAdsUseCase
import com.example.comurvashiomosdemo.domain.useCase.RegisterClickUseCase
import com.example.comurvashiomosdemo.domain.useCase.RegisterImpressionUseCase
import com.example.comurvashiomosdemo.presentation.AdUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class AdViewModel @Inject constructor(
    private val getAdsUseCase: GetAdsUseCase,
    private val registerImpressionUseCase:
    RegisterImpressionUseCase,
    private val registerClickUseCase:
    RegisterClickUseCase

) : ViewModel() {
    private var isLoading = false
    private var retryCount = 0
    private val maxRetry = 3
    private val _uiState =
        MutableStateFlow<AdUiState>(
            AdUiState.Empty
        )

    val uiState =
        _uiState.asStateFlow()

    fun loadAds() {
        if(isLoading) {
            return
        }
        viewModelScope.launch {
            isLoading = true
            try {

                _uiState.value =
                    AdUiState.Loading

                val ads =
                    getAdsUseCase()
                // No ads response
                if (ads.isEmpty()) {
                    retryLoad()
                  /*  _uiState.value =
                        AdUiState.Error(
                            "No ads available"
                        )*/

                    return@launch
                }
                val validAds =
                    ads.filter {

                        it.imageUrl.isNotEmpty()
                                &&
                                it.uclid.isNotEmpty()

                    }



                if (validAds.isEmpty()) {
                    retryLoad()
                    /*_uiState.value =
                        AdUiState.Error(
                            "Invalid ad data"
                        )*/

                    return@launch
                }
                retryCount = 0
                AdLogger.adLoaded()
                _uiState.value =
                    AdUiState.Success(
                        ads
                    )

            } catch (e: Exception) {

                /*_uiState.value =
                    AdUiState.Error(
                        e.message ?: "Unknown Error"
                    )*/
                retryLoad()
            }
            finally {
                isLoading = false

            }
        }
    }
    private fun retryLoad() {


        if (retryCount < maxRetry) {


            retryCount++


            AdLogger.adFailed(
                "Retry attempt $retryCount"
            )


            loadAds()


        } else {


            _uiState.value =
                AdUiState.Error(
                    "Ad not available"
                )


            AdLogger.adFailed(
                "Max retry reached"
            )

        }
    }
    private val firedImpressions =
        mutableSetOf<String>()
    fun registerImpression(
        uclid: String
    ) {

        if (firedImpressions.contains(uclid))
            return

        firedImpressions.add(uclid)

        viewModelScope.launch {
            registerImpressionUseCase(uclid)
        }
    }
    fun onAdClick( cliUbid: String,
                   uclid: String) {

        viewModelScope.launch {


            registerClickUseCase(

                cliUbid = cliUbid,

                uclid = uclid,

                sellerId = "1321cs1",

                errorCallback =
                    object : ErrorCallback {

                        override fun onError(
                            errorCode: String,
                            errorMessage: String,
                            throwable: Throwable?
                        ) {

                            Log.e(
                                "ClickEvent",
                                errorMessage
                            )
                        }
                    }
            )
        }
    }
}