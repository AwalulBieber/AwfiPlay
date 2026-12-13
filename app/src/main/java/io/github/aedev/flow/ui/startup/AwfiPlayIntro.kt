package io.github.aedev.flow.ui.startup

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import kotlinx.coroutines.delay

/**
 * A short, one-shot AwfiPlay wordmark reveal. The native Android splash already supplies
 * the adaptive A icon; this continuation types the name without holding up app startup.
 */
@Composable
internal fun AwfiPlayIntro(onFinished: () -> Unit) {
    var visible by remember { mutableStateOf(true) }
    var typedCharacters by remember { mutableIntStateOf(0) }
    val suffix = "wfiPlay"

    LaunchedEffect(Unit) {
        delay(160)
        repeat(suffix.length) {
            typedCharacters = it + 1
            delay(55)
        }
        delay(250)
        visible = false
        delay(210)
        onFinished()
    }

    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(animationSpec = tween(160)),
        exit = fadeOut(animationSpec = tween(200)),
        modifier = Modifier.fillMaxSize().zIndex(10f),
    ) {
        Box(
            modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
            contentAlignment = Alignment.Center,
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "A",
                    color = MaterialTheme.colorScheme.onBackground,
                    fontSize = 42.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = (-2).sp,
                )
                Text(
                    text = suffix.take(typedCharacters),
                    color = MaterialTheme.colorScheme.onBackground,
                    fontSize = 30.sp,
                    fontWeight = FontWeight.SemiBold,
                    letterSpacing = (-0.7).sp,
                )
            }
        }
    }
}
