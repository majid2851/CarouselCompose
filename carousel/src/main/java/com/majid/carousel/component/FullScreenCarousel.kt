package com.majid.carousel.component

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.VerticalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import com.majid.carousel.core.AutoScrollEffect
import com.majid.carousel.core.CarouselDefaults
import com.majid.carousel.core.pageOffsetFor
import com.majid.carousel.model.CarouselItem

/**
 * A full-screen, vertically scrolling carousel that shows one edge-to-edge item
 * at a time — the layout popularized by stories/reels feeds and recommended for
 * content that is taller than it is wide.
 *
 * A subtle vertical parallax is applied to each slide as it scrolls, giving the
 * feed a bit of depth. Pass [parallax] = 0f to disable it.
 *
 * @param items Slides to show.
 * @param parallax Strength of the parallax translation (fraction of page height).
 * @param content Renders a single full-screen slide.
 */
@Composable
fun FullScreenCarousel(
    items: List<CarouselItem>,
    modifier: Modifier = Modifier,
    state: PagerState = rememberPagerState { items.size },
    parallax: Float = 0.15f,
    autoPlay: Boolean = false,
    autoPlayIntervalMillis: Long = CarouselDefaults.AutoScrollIntervalMillis,
    content: @Composable (item: CarouselItem) -> Unit,
) {
    AutoScrollEffect(state, autoPlay, autoPlayIntervalMillis)

    VerticalPager(
        state = state,
        modifier = modifier.fillMaxSize(),
    ) { page ->
        val offset = state.pageOffsetFor(page)
        Box(
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer {
                    if (parallax != 0f) {
                        translationY = -offset * size.height * parallax
                    }
                },
        ) {
            content(items[page])
        }
    }
}
