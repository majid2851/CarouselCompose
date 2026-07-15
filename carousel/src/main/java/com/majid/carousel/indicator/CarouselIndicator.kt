package com.majid.carousel.indicator

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.majid.carousel.core.pageToIndex

/** Visual style for [CarouselIndicator]. */
enum class IndicatorStyle {
    /** Equal-sized circular dots; the active one is emphasized by color. */
    Dots,

    /** The active indicator stretches into a pill while others stay circular. */
    Worm,
}

/**
 * A configurable page indicator that reflects the position of any [PagerState].
 *
 * Works for both regular and looping pagers: pass the real [itemCount] and the
 * indicator maps the (possibly huge) virtual page down to the correct dot.
 *
 * @param pagerState The pager whose position is visualized.
 * @param itemCount The number of *real* items (dots to render).
 * @param style [IndicatorStyle.Dots] or [IndicatorStyle.Worm].
 */
@Composable
fun CarouselIndicator(
    pagerState: PagerState,
    itemCount: Int,
    modifier: Modifier = Modifier,
    style: IndicatorStyle = IndicatorStyle.Worm,
    activeColor: Color = MaterialTheme.colorScheme.primary,
    inactiveColor: Color = MaterialTheme.colorScheme.primary.copy(alpha = 0.25f),
    dotSize: Dp = 8.dp,
    activeWidth: Dp = 24.dp,
    spacing: Dp = 6.dp,
) {
    if (itemCount <= 1) return
    val selected = pageToIndex(pagerState.currentPage, itemCount)

    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(spacing),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        repeat(itemCount) { index ->
            val isActive = index == selected
            when (style) {
                IndicatorStyle.Dots -> Dot(isActive, dotSize, activeColor, inactiveColor)
                IndicatorStyle.Worm -> WormDot(isActive, dotSize, activeWidth, activeColor, inactiveColor)
            }
        }
    }
}

@Composable
private fun RowScope.Dot(
    isActive: Boolean,
    dotSize: Dp,
    activeColor: Color,
    inactiveColor: Color,
) {
    val color by animateColorAsState(
        targetValue = if (isActive) activeColor else inactiveColor,
        label = "dotColor",
    )
    androidx.compose.foundation.layout.Box(
        modifier = Modifier
            .size(dotSize)
            .clip(CircleShape)
            .background(color),
    )
}

@Composable
private fun RowScope.WormDot(
    isActive: Boolean,
    dotSize: Dp,
    activeWidth: Dp,
    activeColor: Color,
    inactiveColor: Color,
) {
    val width by animateDpAsState(
        targetValue = if (isActive) activeWidth else dotSize,
        animationSpec = spring(dampingRatio = 0.75f, stiffness = 400f),
        label = "wormWidth",
    )
    val color by animateColorAsState(
        targetValue = if (isActive) activeColor else inactiveColor,
        label = "wormColor",
    )
    androidx.compose.foundation.layout.Box(
        modifier = Modifier
            .height(dotSize)
            .width(width)
            .clip(CircleShape)
            .background(color),
    )
}
