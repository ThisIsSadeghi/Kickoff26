package thisissadeghi.kickoff.today.presentation.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kickoff26.feature.today.generated.resources.Res
import kickoff26.feature.today.generated.resources.today_upcoming_title
import kickoff26.feature.today.generated.resources.today_view_all_label
import org.jetbrains.compose.resources.stringResource
import thisissadeghi.kickoff.designsystem.XTheme
import thisissadeghi.kickoff.today.data.model.MatchDto
import thisissadeghi.kickoff.today.data.model.TeamDto

@Composable
fun UpcomingSection(
    matches: List<MatchDto>,
    onMatchClick: (MatchDto) -> Unit,
    onViewAll: () -> Unit,
) {
    Column(modifier = Modifier.padding(horizontal = 16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        SectionHeader(
            title = stringResource(Res.string.today_upcoming_title),
            actionLabel = stringResource(Res.string.today_view_all_label),
            onAction = onViewAll,
        )
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            matches.forEach { match -> UpcomingMatchRow(match, onClick = { onMatchClick(match) }) }
        }
    }
}

@Preview
@Composable
private fun UpcomingSectionPreview() {
    XTheme {
        UpcomingSection(
            matches =
                listOf(
                    MatchDto(
                        group = "B",
                        homeTeam = TeamDto(code = "ARG", nameEn = "Argentina", flagUrl = ""),
                        awayTeam = TeamDto(code = "BRA", nameEn = "Brazil", flagUrl = ""),
                        homeScore = null,
                        awayScore = null,
                        kickoffTime = "16:00",
                        isLive = false,
                        liveMinuteLabel = null,
                        stadiumName = "Estadio Azteca",
                        stadiumLocation = "Mexico City",
                        matchDateLabel = "Tomorrow",
                    ),
                ),
            onMatchClick = {},
            onViewAll = {},
        )
    }
}
