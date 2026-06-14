package thisissadeghi.kickoff.teams.presentation.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kickoff26.feature.teams.generated.resources.Res
import kickoff26.feature.teams.generated.resources.filter_all
import kotlinx.collections.immutable.persistentListOf
import org.jetbrains.compose.resources.stringResource
import thisissadeghi.kickoff.designsystem.XText
import thisissadeghi.kickoff.designsystem.XTheme

private val TEAM_GROUP_FILTERS =
    persistentListOf("All", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L")

@Composable
private fun TeamsFilterChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
) {
    XText(
        text = label,
        style =
            MaterialTheme.typography.labelLarge.copy(
                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                letterSpacing = 0.35.sp,
            ),
        color = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
        modifier =
            Modifier
                .clip(CircleShape)
                .then(
                    if (selected) {
                        Modifier.background(MaterialTheme.colorScheme.primary)
                    } else {
                        Modifier
                            .background(MaterialTheme.colorScheme.surfaceVariant)
                            .border(BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant), CircleShape)
                    },
                ).clickable(onClick = onClick)
                .padding(horizontal = 20.dp, vertical = 8.dp),
    )
}

@Composable
fun TeamsFilterRow(
    selected: String,
    onSelected: (String) -> Unit,
) {
    Row(
        modifier =
            Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(bottom = 24.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        TEAM_GROUP_FILTERS.forEach { filter ->
            TeamsFilterChip(
                label = if (filter == "All") stringResource(Res.string.filter_all) else filter,
                selected = filter == selected,
                onClick = { onSelected(filter) },
            )
        }
    }
}

@Preview
@Composable
private fun TeamsFilterRowPreview() {
    XTheme {
        TeamsFilterRow(selected = "All", onSelected = {})
    }
}
