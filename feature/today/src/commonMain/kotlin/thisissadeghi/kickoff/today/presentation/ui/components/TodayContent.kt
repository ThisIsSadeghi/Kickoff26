package thisissadeghi.kickoff.today.presentation.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import thisissadeghi.kickoff.designsystem.XTheme
import thisissadeghi.kickoff.today.data.model.FollowingTeamDto
import thisissadeghi.kickoff.today.data.model.MatchDto
import thisissadeghi.kickoff.today.data.model.TeamDto
import thisissadeghi.kickoff.today.data.model.TodayDto

@Composable
fun TodayContent(
    todayDto: TodayDto,
    onMatchClick: (MatchDto) -> Unit,
    onTeamClick: (FollowingTeamDto) -> Unit,
    onViewAllMatches: () -> Unit,
    onViewAllUpcoming: () -> Unit,
    onMatchesClick: () -> Unit,
    onGroupsClick: () -> Unit,
    onTeamsClick: () -> Unit,
    onBracketClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(top = 16.dp, bottom = 96.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp),
    ) {
        item { TodaysMatchesSection(todayDto.matches, onMatchClick, onViewAllMatches) }
        item { FollowingSection(todayDto.followingTeams, onTeamClick) }
        item { UpcomingSection(todayDto.upcomingMatches, onMatchClick, onViewAllUpcoming) }
        item { ExploreSection(onMatchesClick, onGroupsClick, onTeamsClick, onBracketClick) }
    }
}

@Preview
@Composable
private fun TodayContentPreview() {
    val mexico = TeamDto(code = "MEX", nameEn = "Mexico", flagUrl = "")
    val poland = TeamDto(code = "POL", nameEn = "Poland", flagUrl = "")
    val match =
        MatchDto(
            group = "A",
            homeTeam = mexico,
            awayTeam = poland,
            homeScore = null,
            awayScore = null,
            kickoffTime = "13:00",
            isLive = false,
            liveMinuteLabel = null,
            stadiumName = "Estadio Azteca",
            stadiumLocation = "Mexico City",
            matchDateLabel = "Today",
        )
    XTheme {
        TodayContent(
            todayDto =
                TodayDto(
                    matches = listOf(match),
                    followingTeams =
                        listOf(
                            FollowingTeamDto(team = mexico, nextOpponentCode = "KOR", nextMatchDateLabel = "Jun 14"),
                        ),
                    upcomingMatches = listOf(match.copy(matchDateLabel = "Tomorrow")),
                ),
            onMatchClick = {},
            onTeamClick = {},
            onViewAllMatches = {},
            onViewAllUpcoming = {},
            onMatchesClick = {},
            onGroupsClick = {},
            onTeamsClick = {},
            onBracketClick = {},
        )
    }
}
