package thisissadeghi.kickoff.matches.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.toImmutableList
import thisissadeghi.kickoff.designsystem.XTheme

@Composable
fun StickyFilterRow(
    matchdays: ImmutableList<Int>,
    selectedMatchday: Int,
    groups: ImmutableList<String>,
    selectedGroup: String,
    onMatchdaySelected: (Int) -> Unit,
    onGroupSelected: (String) -> Unit,
) {
    Column(
        modifier =
            Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.background.copy(alpha = 0.95f))
                .padding(bottom = 8.dp),
    ) {
        Row(
            modifier = Modifier.horizontalScroll(rememberScrollState()).padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            matchdays.forEach { day ->
                MatchdayChip(
                    matchday = day,
                    selected = day == selectedMatchday,
                    onClick = { onMatchdaySelected(day) },
                )
            }
        }
        Row(
            modifier = Modifier.horizontalScroll(rememberScrollState()).padding(horizontal = 16.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            groups.forEach { group ->
                GroupChip(group = group, selected = group == selectedGroup, onClick = { onGroupSelected(group) })
            }
        }
    }
}

@Preview
@Composable
private fun StickyFilterRowPreview() {
    XTheme {
        StickyFilterRow(
            matchdays = listOf(1, 2, 3).toImmutableList(),
            selectedMatchday = 1,
            groups = listOf("A", "B", "C", "D", "E", "F").toImmutableList(),
            selectedGroup = "A",
            onMatchdaySelected = {},
            onGroupSelected = {},
        )
    }
}
