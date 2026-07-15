package com.majid.carousel.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PageSize
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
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
 * A "focus" carousel where the centered item is shown at full size and full
 * opacity while its neighbours are simultaneously scaled down and faded out.
 * The effect is driven continuously by the scroll position, so items smoothly
 * grow into focus as you swipe.
 *
 * @param items Slides to show.
 * @param itemWidth Fixed width of each page. The remaining horizontal space is
 *   split evenly so the active page is always centered with symmetric peeks.
 * @param minScale Scale applied to fully off-center neighbours.
 * @param minAlpha Opacity applied to fully off-center neighbours.
 */
@Composable
fun ScaleCarousel(
    items: List<CarouselItem>,
    modifier: Modifier = Modifier,
    state: PagerState = rememberPagerState { items.size },
    itemHeight: Dp = 260.dp,
    itemWidth: Dp = 260.dp,
    itemSpacing: Dp = CarouselDefaults.ItemSpacing,
    minScale: Float = 0.8f,
    minAlpha: Float = 0.5f,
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
        BoxWithConstraints(Modifier.fillMaxWidth()) {
            // Center the focused page by padding both edges with the leftover space.
            val sidePadding = ((maxWidth - itemWidth) / 2).coerceAtLeast(0.dp)
            HorizontalPager(
                state = state,
                modifier = Modifier.fillMaxWidth().height(itemHeight),
                contentPadding = PaddingValues(horizontal = sidePadding),
                pageSpacing = itemSpacing,
                pageSize = PageSize.Fixed(itemWidth),
            ) { page ->
                val fraction = state.absOffsetFraction(page)
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .graphicsLayer {
                            val scale = lerp(1f, minScale, fraction)
                            scaleX = scale
                            scaleY = scale
                            alpha = lerp(1f, minAlpha, fraction)
                        },
                    contentAlignment = Alignment.Center,
                ) {
                    content(items[page])
                }
            }
        }

        if (showIndicator) {
            CarouselIndicator(
                pagerState = state,
                itemCount = items.size,
                style = IndicatorStyle.Dots,
            )
        }
    }
}
