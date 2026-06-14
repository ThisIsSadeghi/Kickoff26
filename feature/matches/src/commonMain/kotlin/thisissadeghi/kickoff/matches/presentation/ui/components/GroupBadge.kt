package thisissadeghi.kickoff.matches.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kickoff26.feature.matches.generated.resources.Res
import kickoff26.feature.matches.generated.resources.group_badge_template
import org.jetbrains.compose.resources.stringResource
import thisissadeghi.kickoff.designsystem.XText
import thisissadeghi.kickoff.designsystem.XTheme

@Composable
fun GroupBadge(group: String) {
    val (bg, fg, border) =
        when (group) {
            "A" ->
                Triple(
                    MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f),
                    MaterialTheme.colorScheme.primary,
                    MaterialTheme.colorScheme.primary.copy(alpha = 0.2f),
                )
            "C" ->
                Triple(
                    MaterialTheme.colorScheme.tertiary.copy(alpha = 0.1f),
                    MaterialTheme.colorScheme.tertiary,
                    MaterialTheme.colorScheme.tertiary.copy(alpha = 0.2f),
                )
            "E" ->
                Triple(
                    MaterialTheme.colorScheme.secondary.copy(alpha = 0.1f),
                    MaterialTheme.colorScheme.secondary,
                    MaterialTheme.colorScheme.secondary.copy(alpha = 0.2f),
                )
            else ->
                Triple(
                    MaterialTheme.colorScheme.surfaceVariant,
                    MaterialTheme.colorScheme.onSurfaceVariant,
                    MaterialTheme.colorScheme.outlineVariant,
                )
        }
    XText(
        text = stringResource(Res.string.group_badge_template, group),
        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, letterSpacing = 0.5.sp),
        color = fg,
        modifier =
            Modifier
                .clip(MaterialTheme.shapes.small)
                .background(bg)
                .border(1.dp, border, MaterialTheme.shapes.small)
                .padding(horizontal = 8.dp, vertical = 2.dp),
    )
}

@Preview
@Composable
private fun GroupBadgeAPreview() {
    XTheme { GroupBadge(group = "A") }
}

@Preview
@Composable
private fun GroupBadgeCPreview() {
    XTheme { GroupBadge(group = "C") }
}

@Preview
@Composable
private fun GroupBadgeEPreview() {
    XTheme { GroupBadge(group = "E") }
}

@Preview
@Composable
private fun GroupBadgeNeutralPreview() {
    XTheme { GroupBadge(group = "B") }
}
