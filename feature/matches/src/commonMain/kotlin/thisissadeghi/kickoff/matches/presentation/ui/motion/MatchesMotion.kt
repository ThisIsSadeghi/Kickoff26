package thisissadeghi.kickoff.matches.presentation.ui.motion

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import thisissadeghi.kickoff.designsystem.motion.XMotion
import thisissadeghi.kickoff.designsystem.motion.rememberReducedMotion

/**
 * LIVE badge whole-pill pulse — alpha 1.0 ↔ 0.5, 2000ms ease-in-out, forever.
 *
 * Differs from `today`'s LIVE pulse (which animates only the dot): the consumer wraps the
 * **entire pill** (dot + "Live 67'" text) in `Modifier.graphicsLayer { alpha = ... }` using
 * this value.
 *
 * Gated by [rememberReducedMotion]: returns a static `1f` when reduced motion is enabled.
 */
@Composable
fun rememberLiveBadgePulseAlpha(): Float {
    val reducedMotion = rememberReducedMotion()
    if (reducedMotion) return 1f

    val transition = rememberInfiniteTransition(label = "live-badge-pulse")
    val alpha by transition.animateFloat(
        initialValue = 1f,
        targetValue = 0.5f,
        animationSpec =
            infiniteRepeatable(
                animation = tween(durationMillis = XMotion.PULSE, easing = XMotion.Standard),
                repeatMode = RepeatMode.Reverse,
            ),
        label = "alpha",
    )
    return alpha
}
