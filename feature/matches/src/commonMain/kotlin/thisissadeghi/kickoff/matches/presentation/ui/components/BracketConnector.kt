package thisissadeghi.kickoff.matches.presentation.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import thisissadeghi.kickoff.designsystem.XTheme

/**
 * Draws all bracket connectors for the 48dp gap between round N (source, [sourceCenters]) and
 * round N+1 (target, [targetCenters]).
 *
 * Generalized pairing (count-agnostic): for round N with `2k` ties and round N+1 with `k` ties,
 * ties `2i`/`2i+1` in round N connect to tie `i` in round N+1 — i.e.
 * `sourceCenters[2*i]`/`sourceCenters[2*i+1]` -> `targetCenters[i]`.
 *
 * Each pair draws two L-shapes (one from the top sibling dropping down, one from the bottom
 * sibling rising up) that converge at the target's y-center.
 *
 * Sized to [bracketHeight] (shared with every [BracketColumn]/[FinalColumn]); a leading
 * [KNOCKOUT_HEADER_HEIGHT] [Spacer] mirrors each column's header so the `Canvas`'s local y=0
 * aligns with the columns' ties-content origin — i.e. [sourceCenters]/[targetCenters] (reported
 * relative to that same origin) map directly onto Canvas-local y.
 *
 * @param sourceCenters y-centers (px, relative to the shared ties-content top) of round N's ties.
 * @param targetCenters y-centers (px, relative to the shared ties-content top) of round N+1's ties.
 */
@Composable
fun BracketConnector(
    sourceCenters: List<Float>,
    targetCenters: List<Float>,
    bracketHeight: Dp,
    modifier: Modifier = Modifier,
) {
    val color = MaterialTheme.colorScheme.outlineVariant
    Column(modifier.width(48.dp).height(bracketHeight)) {
        Spacer(modifier = Modifier.height(KNOCKOUT_HEADER_HEIGHT))
        Canvas(Modifier.weight(1f).fillMaxWidth()) {
            val stroke = 1.dp.toPx()
            val corner = 8.dp.toPx()
            val width = size.width

            targetCenters.forEachIndexed { i, targetY ->
                val topY = sourceCenters.getOrNull(2 * i) ?: return@forEachIndexed
                val bottomY = sourceCenters.getOrNull(2 * i + 1) ?: topY

                // From top sibling: drop down to the target's y-center.
                val fromTop =
                    Path().apply {
                        moveTo(0f, topY)
                        lineTo(width - corner, topY)
                        quadraticTo(width, topY, width, topY + corner)
                        lineTo(width, targetY)
                    }
                drawPath(fromTop, color = color, style = Stroke(width = stroke))

                // From bottom sibling: rise up to the target's y-center.
                val fromBottom =
                    Path().apply {
                        moveTo(0f, bottomY)
                        lineTo(width - corner, bottomY)
                        quadraticTo(width, bottomY, width, bottomY - corner)
                        lineTo(width, targetY)
                    }
                drawPath(fromBottom, color = color, style = Stroke(width = stroke))
            }
        }
    }
}

@Preview
@Composable
private fun BracketConnectorPreview() {
    XTheme {
        BracketConnector(
            sourceCenters = listOf(40f, 120f, 200f, 280f),
            targetCenters = listOf(80f, 240f),
            bracketHeight = 320.dp,
        )
    }
}
