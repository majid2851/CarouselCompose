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
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.majid.carousel.core.AutoScrollEffect
import com.majid.carousel.core.CarouselDefaults
import com.majid.carousel.core.lerp
import com.majid.carousel.core.pageOffsetFor
import com.majid.carousel.indicator.CarouselIndicator
import com.majid.carousel.indicator.IndicatorStyle
import com.majid.carousel.model.CarouselItem
import kotlin.math.absoluteValue

/**
 * A 3D "cover-flow" carousel. The centered item faces the viewer flat, while
 * items to the sides rotate around the Y axis (like album covers angled away
 * from you), producing a sense of depth. Side items also scale down and fade
 * slightly.
 *
 * @param items Slides to show.
 * @param maxRotationDegrees Peak Y rotation applied to fully off-center items.
 * @param minScale Scale applied to fully off-center items.
 */
@Composable
fun CoverFlowCarousel(
    items: List<CarouselItem>,
    modifier: Modifier = Modifier,
    state: PagerState = rememberPagerState { items.size },
    itemHeight: Dp = 240.dp,
    itemWidth: Dp = 200.dp,
    itemSpacing: Dp = 8.dp,
    maxRotationDegrees: Float = 45f,
    minScale: Float = 0.85f,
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
            val sidePadding = ((maxWidth - itemWidth) / 2).coerceAtLeast(0.dp)
            HorizontalPager(
                state = state,
                modifier = Modifier.fillMaxWidth().height(itemHeight),
                contentPadding = PaddingValues(horizontal = sidePadding),
                pageSpacing = itemSpacing,
                pageSize = PageSize.Fixed(itemWidth),
            ) { page ->
                val offset = state.pageOffsetFor(page)
                val fraction = offset.absoluteValue.coerceIn(0f, 1f)
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .graphicsLayer {
                            // Rotate side items away from the viewer. The sign of
                            // the offset decides which way they tilt.
                            rotationY = maxRotationDegrees * offset.coerceIn(-1f, 1f)
                            cameraDistance = 12f * density
                            // Anchor the rotation to the inner edge for a fanned look.
                            transformOrigin = TransformOrigin(
                                pivotFractionX = if (offset > 0) 0f else 1f,
                                pivotFractionY = 0.5f,
                            )
                            val scale = lerp(1f, minScale, fraction)
                            scaleX = scale
                            scaleY = scale
                            alpha = lerp(1f, 0.6f, fraction)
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
