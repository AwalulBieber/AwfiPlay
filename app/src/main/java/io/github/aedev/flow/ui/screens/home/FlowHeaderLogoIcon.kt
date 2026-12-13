package io.github.aedev.flow.ui.screens.home

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.combinedClickable
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke

/**
 * AwfiPlay's own A mark. Keep the long-press affordance for the inherited
 * Deep Flow toggle, but never display Flow's original play-button branding.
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
    val markColor = MaterialTheme.colorScheme.onSurface
    val alpha by animateFloatAsState(
        targetValue = if (isDeepFlowActive) 0.42f else 1f,
        animationSpec = tween(durationMillis = 220),
        label = "awfiPlayMarkAlpha",
    )

    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val mark = Path().apply {
            moveTo(w * 0.18f, h * 0.82f)
            lineTo(w * 0.43f, h * 0.18f)
            quadraticTo(w * 0.50f, h * 0.02f, w * 0.57f, h * 0.18f)
            lineTo(w * 0.82f, h * 0.82f)
            moveTo(w * 0.31f, h * 0.62f)
            lineTo(w * 0.69f, h * 0.62f)
        }
        drawPath(
            path = mark,
            color = markColor.copy(alpha = alpha),
            style = Stroke(width = w * 0.115f, cap = androidx.compose.ui.graphics.StrokeCap.Round, join = androidx.compose.ui.graphics.StrokeJoin.Round),
        )
    }
}
