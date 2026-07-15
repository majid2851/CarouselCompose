package com.majid.carousel.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PageSize
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.majid.carousel.core.AutoScrollEffect
import com.majid.carousel.core.CarouselDefaults
import com.majid.carousel.core.absOffsetFraction
import com.majid.carousel.core.lerp
import com.majid.carousel.indicator.CarouselIndicator
import com.majid.carousel.indicator.IndicatorStyle
import com.majid.carousel.model.CarouselItem

/**
 * A hero carousel: one large, centered item with a small "peek" of the previous
 * and next items on either edge. Side items are gently scaled down so the focus
 * stays on the current slide — perfect for spotlighting featured content such as
 * movie posters or promotions.
 *
 * Supports optional [autoPlay] and a page [CarouselIndicator] underneath.
 *
 * @param items Slides to show.
 * @param itemHeight Height of the hero item.
 * @param peek How much of the neighbouring items to reveal on each side.
 * @param content Renders a single slide.
 */
@Composable
fun HeroCarousel(
    items: List<CarouselItem>,
    modifier: Modifier = Modifier,
    state: PagerState = rememberPagerState { items.size },
    itemHeight: Dp = 240.dp,
    peek: Dp = CarouselDefaults.HeroPeek,
    itemSpacing: Dp = CarouselDefaults.ItemSpacing,
    autoPlay: Boolean = false,
    autoPlayIntervalMillis: Long = CarouselDefaults.AutoScrollIntervalMillis,
    showIndicator: Boolean = true,
    content: @Composable (item: CarouselItem) -> Unit,
) {
    AutoScrollEffect(state, autoPlay, autoPlayIntervalMillis)

    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        HorizontalPager(
            state = state,
            modifier = Modifier.fillMaxWidth().height(itemHeight),
            contentPadding = PaddingValues(horizontal = peek + itemSpacing),
            pageSpacing = itemSpacing,
            pageSize = PageSize.Fill,
        ) { page ->
            // Neighbours shrink slightly to emphasize the centered hero item.
            val fraction = state.absOffsetFraction(page)
            val itemScale = lerp(1f, 0.88f, fraction)
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .scale(itemScale),
                contentAlignment = Alignment.Center,
            ) {
                content(items[page])
            }
        }

        if (showIndicator) {
            CarouselIndicator(
                pagerState = state,
                itemCount = items.size,
                style = IndicatorStyle.Worm,
            )
        }
    }
}
