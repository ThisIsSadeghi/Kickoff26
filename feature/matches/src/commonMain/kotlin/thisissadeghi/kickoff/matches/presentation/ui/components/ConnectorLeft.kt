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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import thisissadeghi.kickoff.designsystem.XTheme

/**
 * Draws the final 48dp connector gap: SF (source, [sourceCenters]) -> Final (single, geometric
 * target).
 *
 * Each SF winner slot draws one straight diagonal line into a shared target y — the connector
 * `Canvas`'s own vertical center (`size.height / 2f`). This is geometrically identical to
 * [FinalColumn]'s trophy card center (`Box(Modifier.weight(1f), contentAlignment =
 * Alignment.Center)` over the same `bracketHeight - KNOCKOUT_HEADER_HEIGHT` content height), so
 * the lines always converge on the Final card regardless of [bracketHeight] or SF tie count.
 *
 * Sized to [bracketHeight] (shared with every [BracketColumn]/[FinalColumn]); a leading
 * [KNOCKOUT_HEADER_HEIGHT] [Spacer] mirrors each column's header so the `Canvas`'s local y=0
 * aligns with the columns' ties-content origin.
 */
@Composable
fun ConnectorLeft(
    sourceCenters: List<Float>,
    bracketHeight: Dp,
    modifier: Modifier = Modifier,
) {
    val color = MaterialTheme.colorScheme.outlineVariant
    Column(modifier.width(48.dp).height(bracketHeight)) {
        Spacer(modifier = Modifier.height(KNOCKOUT_HEADER_HEIGHT))
        Canvas(Modifier.weight(1f).fillMaxWidth()) {
            val stroke = 1.dp.toPx()
            val width = size.width
            val targetCenter = size.height / 2f
            sourceCenters.forEach { sourceY ->
                drawLine(
                    color = color,
                    start = Offset(0f, sourceY),
                    end = Offset(width, targetCenter),
                    strokeWidth = stroke,
                )
            }
        }
    }
}

@Preview
@Composable
private fun ConnectorLeftPreview() {
    XTheme {
        ConnectorLeft(
            sourceCenters = listOf(80f, 240f),
            bracketHeight = 320.dp,
        )
    }
}
