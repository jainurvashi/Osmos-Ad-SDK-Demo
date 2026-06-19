package com.example.comurvashiomosdemo.core.config

import android.content.res.Resources
import androidx.compose.ui.layout.LayoutCoordinates
import androidx.compose.ui.layout.boundsInWindow

    object VisibilityTracker {

        fun isVisible50Percent(
            coordinates: LayoutCoordinates
        ): Boolean {


            val bounds =
                coordinates.boundsInWindow()


            val screenHeight =
                Resources.getSystem()
                    .displayMetrics.heightPixels


            val visibleTop =
                maxOf(
                    0f,
                    bounds.top
                )


            val visibleBottom =
                minOf(
                    screenHeight.toFloat(),
                    bounds.bottom
                )


            val visibleHeight =
                visibleBottom - visibleTop


            val visiblePercentage =
                visibleHeight /
                        bounds.height


            return visiblePercentage >= 0.5f
        }
    }