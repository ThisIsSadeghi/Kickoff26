package thisissadeghi.kickoff.today.presentation.ui.motion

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
 * LIVE dot pulse — alpha 1.0 ↔ 0.5, 2000ms ease-in-out, forever.
 * Gated by [rememberReducedMotion]: returns a static `1f` when reduced motion is enabled.
 */
val livePulseAlpha: Float
    @Composable get() {
        val reducedMotion = rememberReducedMotion()
        if (reducedMotion) return 1f
        val infiniteTransition = rememberInfiniteTransition(label = "live_pulse")
        val alpha by infiniteTransition.animateFloat(
            initialValue = 1f,
            targetValue = 0.5f,
            animationSpec =
                infiniteRepeatable(
                    animation = tween(durationMillis = XMotion.PULSE, easing = XMotion.Standard),
                    repeatMode = RepeatMode.Reverse,
                ),
            label = "live_dot_alpha",
        )
        return alpha
    }
