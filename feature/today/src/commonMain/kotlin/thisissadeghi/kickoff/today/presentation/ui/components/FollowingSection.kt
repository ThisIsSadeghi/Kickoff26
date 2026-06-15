package thisissadeghi.kickoff.today.presentation.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kickoff26.feature.today.generated.resources.Res
import kickoff26.feature.today.generated.resources.today_following_empty
import kickoff26.feature.today.generated.resources.today_following_title
import org.jetbrains.compose.resources.stringResource
import thisissadeghi.kickoff.designsystem.XText
import thisissadeghi.kickoff.designsystem.XTheme
import thisissadeghi.kickoff.today.data.model.FollowingTeamDto
import thisissadeghi.kickoff.today.data.model.TeamDto

@Composable
fun FollowingSection(
    teams: List<FollowingTeamDto>,
    onTeamClick: (FollowingTeamDto) -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        XText(
            text = stringResource(Res.string.today_following_title),
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            modifier = Modifier.padding(horizontal = 16.dp),
        )
        if (teams.isEmpty()) {
            XText(
                text = stringResource(Res.string.today_following_empty),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(horizontal = 16.dp),
            )
        } else {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(horizontal = 16.dp),
            ) {
                items(teams) { item -> TeamChip(item, onClick = { onTeamClick(item) }) }
            }
        }
    }
}

@Preview
@Composable
private fun FollowingSectionPreview() {
    XTheme {
        FollowingSection(
            teams =
                listOf(
                    FollowingTeamDto(
                        team = TeamDto(code = "MEX", nameEn = "Mexico", flagUrl = ""),
                        nextOpponentCode = "KOR",
                        nextMatchDateLabel = "Jun 14",
                    ),
                ),
            onTeamClick = {},
        )
    }
}

@Preview
@Composable
private fun FollowingSectionEmptyPreview() {
    XTheme { FollowingSection(teams = emptyList(), onTeamClick = {}) }
}
