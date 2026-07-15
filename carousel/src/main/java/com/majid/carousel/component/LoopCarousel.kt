package com.majid.carousel.component

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.majid.carousel.core.AutoScrollEffect
import com.majid.carousel.core.CarouselDefaults
import com.majid.carousel.core.pageToIndex
import com.majid.carousel.core.rememberLoopingPagerState
import com.majid.carousel.indicator.CarouselIndicator
import com.majid.carousel.indicator.IndicatorStyle
import com.majid.carousel.model.CarouselItem

/**
 * An endless, auto-playing banner carousel. Swiping never hits an edge — the
 * content wraps around seamlessly in both directions — and it advances on its
 * own by default, pausing while the user interacts. Ideal for promo banners and
 * "featured" strips at the top of a screen.
 *
 * The page [CarouselIndicator] is overlaid at the bottom and correctly tracks
 * the real item index despite the virtual infinite paging.
 *
 * @param items Slides to loop through.
 * @param itemHeight Banner height.
 * @param content Renders a single banner slide.
 */
@Composable
fun LoopCarousel(
    items: List<CarouselItem>,
    modifier: Modifier = Modifier,
    state: PagerState = rememberLoopingPagerState(items.size),
    itemHeight: Dp = 200.dp,
    contentPadding: Dp = CarouselDefaults.ContentPadding,
    itemSpacing: Dp = CarouselDefaults.ItemSpacing,
    autoPlay: Boolean = true,
    autoPlayIntervalMillis: Long = CarouselDefaults.AutoScrollIntervalMillis,
    showIndicator: Boolean = true,
    content: @Composable (item: CarouselItem) -> Unit,
) {
    if (items.isEmpty()) return
    AutoScrollEffect(state, autoPlay, autoPlayIntervalMillis)

    Box(modifier = modifier.fillMaxWidth().height(itemHeight)) {
        HorizontalPager(
            state = state,
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = contentPadding),
            pageSpacing = itemSpacing,
        ) { page ->
            val index = pageToIndex(page, items.size)
            Box(Modifier.fillMaxSize()) {
                content(items[index])
            }
        }

        if (showIndicator) {
            CarouselIndicator(
                pagerState = state,
                itemCount = items.size,
                style = IndicatorStyle.Worm,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 12.dp),
            )
        }
    }
}
