package com.majid.carousel.core

import androidx.compose.foundation.pager.PagerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.snapshotFlow

/**
 * Drives automatic paging on a [PagerState].
 *
 * The pager advances to the next page every [intervalMillis]. Auto-scroll is
 * automatically suspended while any scroll is in progress — whether the user is
 * dragging or a fling is settling — and the countdown resets every time the
 * settled page changes (so a manual swipe also restarts the timer). When the
 * last page is reached it loops back to the first; combine this with a large
 * ("infinite") page count for a seamless endless carousel.
 *
 * @param pagerState The pager to drive.
 * @param enabled Master switch. When `false` no auto-scrolling happens.
 * @param intervalMillis Idle time on each page before advancing.
 */
@Composable
fun AutoScrollEffect(
    pagerState: PagerState,
    enabled: Boolean,
    intervalMillis: Long,
) {
    if (!enabled) return
    LaunchedEffect(pagerState, intervalMillis) {
        snapshotFlow { pagerState.currentPage to pagerState.isScrollInProgress }
            .collectLatest { (_, scrolling) ->
                if (pagerState.pageCount <= 1 || scrolling) return@collectLatest
                // collectLatest cancels this delay if the user starts scrolling
                // or the page changes, effectively resetting the timer.
                delay(intervalMillis)
                val next = (pagerState.currentPage + 1) % pagerState.pageCount
                pagerState.animateScrollToPage(next)
            }
    }
}
