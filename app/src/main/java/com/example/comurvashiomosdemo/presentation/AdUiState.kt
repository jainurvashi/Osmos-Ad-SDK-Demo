package com.example.comurvashiomosdemo.presentation

import com.example.comurvashiomosdemo.domain.model.AdBanner

sealed interface AdUiState {

    data object Loading : AdUiState

    data object Empty : AdUiState

    data class Success(
        val ads: List<AdBanner>
    ) : AdUiState

    data class Error(
        val message: String
    ) : AdUiState
}