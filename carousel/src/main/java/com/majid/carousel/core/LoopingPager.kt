package com.majid.carousel.core

import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable

/**
 * Number of virtual pages used to fake an infinite pager. It is intentionally
 * huge but far from [Int.MAX_VALUE] so we can start in the middle and let the
 * user scroll "forever" in either direction without hitting an edge in any
 * realistic session.
 */
internal const val LOOP_PAGE_COUNT = 100_000

/**
 * Creates a [PagerState] pre-configured for endless looping over [pageCount]
 * real items. It starts in the middle of a very large virtual range so the user
 * can swipe both forward and backward indefinitely.
 *
 * Use [pageToIndex] to convert a virtual pager page back into your real item
 * index (`0 until pageCount`).
 */
@Composable
fun rememberLoopingPagerState(pageCount: Int): PagerState {
    val startPage = if (pageCount <= 0) 0 else (LOOP_PAGE_COUNT / 2) - (LOOP_PAGE_COUNT / 2) % pageCount
    return rememberPagerState(initialPage = startPage) { if (pageCount <= 0) 0 else LOOP_PAGE_COUNT }
}

/** Maps a virtual looping [page] back to a real item index in `0 until pageCount`. */
fun pageToIndex(page: Int, pageCount: Int): Int =
    if (pageCount <= 0) 0 else ((page % pageCount) + pageCount) % pageCount
