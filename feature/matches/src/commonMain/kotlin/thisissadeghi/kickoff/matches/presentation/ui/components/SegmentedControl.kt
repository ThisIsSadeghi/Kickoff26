package thisissadeghi.kickoff.matches.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kickoff26.feature.matches.generated.resources.Res
import kickoff26.feature.matches.generated.resources.segment_group_stage
import kickoff26.feature.matches.generated.resources.segment_knockout
import org.jetbrains.compose.resources.stringResource
import thisissadeghi.kickoff.designsystem.XText
import thisissadeghi.kickoff.designsystem.XTheme
import thisissadeghi.kickoff.matches.data.model.MatchesTab

@Composable
fun SegmentedControl(
    selected: MatchesTab,
    onSelect: (MatchesTab) -> Unit,
) {
    Row(
        modifier =
            Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 16.dp)
                .background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(24.dp))
                .padding(4.dp),
    ) {
        SegmentButton(
            label = stringResource(Res.string.segment_group_stage),
            active = selected == MatchesTab.GROUP_STAGE,
            onClick = { onSelect(MatchesTab.GROUP_STAGE) },
            modifier = Modifier.weight(1f),
        )
        SegmentButton(
            label = stringResource(Res.string.segment_knockout),
            active = selected == MatchesTab.KNOCKOUT,
            onClick = { onSelect(MatchesTab.KNOCKOUT) },
            modifier = Modifier.weight(1f),
        )
    }
}

@Composable
private fun SegmentButton(
    label: String,
    active: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val bg = if (active) MaterialTheme.colorScheme.primary else Color.Transparent
    val fg = if (active) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
    val style =
        if (active) {
            MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold)
        } else {
            MaterialTheme.typography.labelLarge
        }
    Box(
        modifier =
            modifier
                .clip(RoundedCornerShape(8.dp))
                .background(bg)
                .clickable(onClick = onClick)
                .padding(vertical = 8.dp),
        contentAlignment = Alignment.Center,
    ) {
        XText(text = label, style = style, color = fg)
    }
}

@Preview
@Composable
private fun SegmentedControlGroupStagePreview() {
    XTheme { SegmentedControl(selected = MatchesTab.GROUP_STAGE, onSelect = {}) }
}

@Preview
@Composable
private fun SegmentedControlKnockoutPreview() {
    XTheme { SegmentedControl(selected = MatchesTab.KNOCKOUT, onSelect = {}) }
}
