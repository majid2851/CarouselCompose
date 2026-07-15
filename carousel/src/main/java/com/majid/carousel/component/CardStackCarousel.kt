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
import androidx.compose.ui.zIndex
import com.majid.carousel.core.AutoScrollEffect
import com.majid.carousel.core.CarouselDefaults
import com.majid.carousel.core.lerp
import com.majid.carousel.core.pageOffsetFor
import com.majid.carousel.indicator.CarouselIndicator
import com.majid.carousel.indicator.IndicatorStyle
import com.majid.carousel.model.CarouselItem
import kotlin.math.absoluteValue

/**
 * A stacked-deck carousel. The active card sits on top and centered; upcoming
 * cards peek out from behind it, each slightly smaller and shifted down, like a
 * fanned stack of cards. Swiping sends the front card off to the side and
 * promotes the next one to the top.
 *
 * @param items Slides to show.
 * @param visibleStackCount How many cards behind the front one are drawn.
 * @param stackSpacing Vertical peek distance between consecutive stacked cards.
 * @param scaleStep How much smaller each deeper card gets.
 */
@Composable
fun CardStackCarousel(
    items: List<CarouselItem>,
    modifier: Modifier = Modifier,
    state: PagerState = rememberPagerState { items.size },
    itemHeight: Dp = 300.dp,
    itemWidthFraction: Float = 0.78f,
    visibleStackCount: Int = 3,
    stackSpacing: Dp = 18.dp,
    scaleStep: Float = 0.06f,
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
            val sidePadding = (maxWidth * (1f - itemWidthFraction) / 2f).coerceAtLeast(0.dp)
            HorizontalPager(
                state = state,
                modifier = Modifier.fillMaxWidth().height(itemHeight),
                contentPadding = PaddingValues(horizontal = sidePadding),
                pageSpacing = 0.dp,
                pageSize = PageSize.Fraction(itemWidthFraction),
                beyondViewportPageCount = visibleStackCount,
            ) { page ->
                // Signed distance from the settled page: 0 = front, negative =
                // upcoming cards behind, positive = cards already swiped away.
                val offset = state.pageOffsetFor(page)
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .zIndex(-offset.absoluteValue)
                        .graphicsLayer {
                            if (offset <= 0f) {
                                val depth = (-offset).coerceAtMost(visibleStackCount.toFloat())
                                // Cancel the pager's horizontal travel so upcoming
                                // cards stay centered directly behind the front one.
                                translationX = offset * size.width
                                val scale = 1f - scaleStep * depth
                                scaleX = scale
                                scaleY = scale
                                translationY = stackSpacing.toPx() * depth
                                alpha = lerp(1f, 0.4f, (depth / (visibleStackCount + 1)).coerceIn(0f, 1f))
                            } else {
                                // Front card being dragged off: let it travel and fade.
                                alpha = (1f - offset).coerceIn(0f, 1f)
                            }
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
                style = IndicatorStyle.Worm,
            )
        }
    }
}
