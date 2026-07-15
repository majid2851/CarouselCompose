package com.majid.carousel.core

import androidx.compose.foundation.pager.PagerState
import kotlin.math.absoluteValue

/**
 * Returns the signed offset of [page] relative to the currently settled page,
 * expressed in "pages". `0f` means perfectly centered, `-1f` means exactly one
 * page to the left, `1f` exactly one page to the right, and fractional values
 * represent the in-between scroll positions while the user swipes.
 *
 * This is the single source of truth used by the transformation-based carousels
 * (scale, cover-flow, card-stack) to drive their visual effects.
 */
fun PagerState.pageOffsetFor(page: Int): Float =
    (currentPage - page) + currentPageOffsetFraction

/** Absolute [pageOffsetFor], clamped into the `0f..1f` range for easy lerping. */
fun PagerState.absOffsetFraction(page: Int): Float =
    pageOffsetFor(page).absoluteValue.coerceIn(0f, 1f)

/** Linear interpolation between [start] and [stop] by [fraction]. */
fun lerp(start: Float, stop: Float, fraction: Float): Float =
    start + (stop - start) * fraction
