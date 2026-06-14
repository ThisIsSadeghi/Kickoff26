package thisissadeghi.kickoff.groups.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kickoff26.feature.groups.generated.resources.Res
import kickoff26.feature.groups.generated.resources.group_tab_template
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import org.jetbrains.compose.resources.stringResource
import thisissadeghi.kickoff.designsystem.XText
import thisissadeghi.kickoff.designsystem.XTheme

@Composable
fun GroupTabRow(
    groups: ImmutableList<String>,
    selectedGroup: String,
    onGroupSelected: (String) -> Unit,
) {
    Row(
        modifier =
            Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.background.copy(alpha = 0.95f))
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        groups.forEach { group ->
            GroupTabChip(
                group = group,
                selected = group == selectedGroup,
                onClick = { onGroupSelected(group) },
            )
        }
    }
}

@Composable
fun GroupTabChip(
    group: String,
    selected: Boolean,
    onClick: () -> Unit,
) {
    val bg = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant
    val fg = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
    val weight = if (selected) FontWeight.Bold else FontWeight.SemiBold
    XText(
        text = stringResource(Res.string.group_tab_template, group),
        style = MaterialTheme.typography.labelLarge.copy(fontWeight = weight),
        color = fg,
        modifier =
            Modifier
                .clip(RoundedCornerShape(24.dp))
                .background(bg)
                .clickable(onClick = onClick)
                .padding(horizontal = 20.dp, vertical = 8.dp),
    )
}

@Preview
@Composable
private fun GroupTabRowPreview() {
    XTheme {
        GroupTabRow(
            groups = persistentListOf("A", "B", "C", "D", "E", "F", "G", "H"),
            selectedGroup = "A",
            onGroupSelected = {},
        )
    }
}
