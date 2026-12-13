package io.github.aedev.flow.ui.screens.home

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.combinedClickable
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import io.github.aedev.flow.R

/**
 * AwfiPlay's monochrome A-play mark. Keep the long-press affordance for the inherited
 * Deep Flow toggle, and never display Flow's original play-button branding.
 */
@OptIn(ExperimentalFoundationApi::class)
internal fun Modifier.homeLogoClicks(
    clickLabel: String,
    longClickLabel: String,
    onClick: () -> Unit,
    onLongClick: () -> Unit,
): Modifier = combinedClickable(
    onClickLabel = clickLabel,
    onLongClickLabel = longClickLabel,
    onClick = onClick,
    onLongClick = onLongClick,
)

@Composable
internal fun FlowHeaderLogoIcon(
    isDeepFlowActive: Boolean,
    modifier: Modifier = Modifier,
) {
    val alpha by animateFloatAsState(
        targetValue = if (isDeepFlowActive) 0.42f else 1f,
        animationSpec = tween(durationMillis = 220),
        label = "awfiPlayMarkAlpha",
    )
    Icon(
        painter = painterResource(R.drawable.awfiplay_logo),
        contentDescription = "AwfiPlay",
        modifier = modifier.graphicsLayer { this.alpha = alpha },
        tint = Color.Unspecified,
    )
}
