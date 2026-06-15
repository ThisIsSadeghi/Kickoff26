package thisissadeghi.kickoff.matches.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import thisissadeghi.kickoff.designsystem.XTheme
import thisissadeghi.kickoff.matches.data.model.MatchDto
import thisissadeghi.kickoff.matches.data.model.MatchStatus
import thisissadeghi.kickoff.matches.data.model.TeamDto

@Composable
fun MatchCard(
    match: MatchDto,
    onMatchClick: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier =
            modifier
                .fillMaxWidth()
                .clip(MaterialTheme.shapes.large)
                .background(MaterialTheme.colorScheme.surface)
                .border(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f), MaterialTheme.shapes.large)
                .clickable { onMatchClick(match.id) }
                .padding(16.dp),
    ) {
        GroupBadge(match.group)
        Row(
            modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            TeamColumn(match.homeTeam, modifier = Modifier.weight(1f))
            MatchCenter(match)
            TeamColumn(match.awayTeam, modifier = Modifier.weight(1f))
        }
        StadiumRow(
            stadiumName = match.stadiumName,
            stadiumLocation = match.stadiumLocation,
            modifier = Modifier.padding(top = 24.dp).align(Alignment.CenterHorizontally),
        )
    }
}

@Preview
@Composable
private fun MatchCardLivePreview() {
    val mexico = TeamDto(code = "MEX", nameEn = "Mexico", flagUrl = "")
    val netherlands = TeamDto(code = "NED", nameEn = "Netherlands", flagUrl = "")
    XTheme {
        MatchCard(
            match =
                MatchDto(
                    id = "1",
                    group = "A",
                    homeTeam = mexico,
                    awayTeam = netherlands,
                    homeScore = 2,
                    awayScore = 1,
                    status = MatchStatus.LIVE,
                    liveMinuteLabel = "67",
                    stadiumName = "Estadio Azteca",
                    stadiumLocation = "Mexico City",
                ),
            onMatchClick = {},
        )
    }
}

@Preview
@Composable
private fun MatchCardUpcomingPreview() {
    val argentina = TeamDto(code = "ARG", nameEn = "Argentina", flagUrl = "")
    val brazil = TeamDto(code = "BRA", nameEn = "Brazil", flagUrl = "")
    XTheme {
        MatchCard(
            match =
                MatchDto(
                    id = "2",
                    group = "B",
                    homeTeam = argentina,
                    awayTeam = brazil,
                    status = MatchStatus.UPCOMING,
                    kickoffTimeLabel = "15:00",
                    stadiumName = "Estadio Azteca",
                    stadiumLocation = "Mexico City",
                ),
            onMatchClick = {},
        )
    }
}

@Preview
@Composable
private fun MatchCardFinishedPreview() {
    val spain = TeamDto(code = "ESP", nameEn = "Spain", flagUrl = "")
    val germany = TeamDto(code = "GER", nameEn = "Germany", flagUrl = "")
    XTheme {
        MatchCard(
            match =
                MatchDto(
                    id = "3",
                    group = "C",
                    homeTeam = spain,
                    awayTeam = germany,
                    homeScore = 3,
                    awayScore = 0,
                    status = MatchStatus.FINISHED,
                    stadiumName = "Estadio Azteca",
                    stadiumLocation = "Mexico City",
                ),
            onMatchClick = {},
        )
    }
}
