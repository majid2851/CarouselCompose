package com.majid.carousel.core

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/** Shared default values used across the carousel components. */
object CarouselDefaults {
    val ItemSpacing: Dp = 12.dp
    val ContentPadding: Dp = 16.dp
    val CornerRadius: Dp = 24.dp
    val Shape = RoundedCornerShape(24.dp)

    /** Default auto-scroll dwell time per page. */
    const val AutoScrollIntervalMillis: Long = 3_000L

    /** Hero peek sizing. */
    val HeroItemWidthFraction: Float = 0.82f
    val HeroPeek: Dp = 28.dp
}
