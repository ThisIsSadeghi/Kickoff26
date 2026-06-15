package thisissadeghi.kickoff.today.presentation.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kickoff26.feature.today.generated.resources.Res
import kickoff26.feature.today.generated.resources.today_matches_title
import kickoff26.feature.today.generated.resources.today_view_all_label
import org.jetbrains.compose.resources.stringResource
import thisissadeghi.kickoff.designsystem.XTheme
import thisissadeghi.kickoff.today.data.model.MatchDto
import thisissadeghi.kickoff.today.data.model.TeamDto

@Composable
fun TodaysMatchesSection(
    matches: List<MatchDto>,
    onMatchClick: (MatchDto) -> Unit,
    onViewAll: () -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        SectionHeader(
            title = stringResource(Res.string.today_matches_title),
            actionLabel = stringResource(Res.string.today_view_all_label),
            onAction = onViewAll,
            modifier = Modifier.padding(horizontal = 16.dp),
        )
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(horizontal = 16.dp),
        ) {
            items(matches) { match -> MatchCard(match, onClick = { onMatchClick(match) }) }
        }
    }
}

@Preview
@Composable
private fun TodaysMatchesSectionPreview() {
    XTheme {
        TodaysMatchesSection(
            matches =
                listOf(
                    MatchDto(
                        group = "A",
                        homeTeam = TeamDto(code = "MEX", nameEn = "Mexico", flagUrl = ""),
                        awayTeam = TeamDto(code = "POL", nameEn = "Poland", flagUrl = ""),
                        homeScore = null,
                        awayScore = null,
                        kickoffTime = "13:00",
                        isLive = false,
                        liveMinuteLabel = null,
                        stadiumName = "Estadio Azteca",
                        stadiumLocation = "Mexico City",
                        matchDateLabel = "Today",
                    ),
                ),
            onMatchClick = {},
            onViewAll = {},
        )
    }
}
