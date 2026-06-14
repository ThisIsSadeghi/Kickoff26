package thisissadeghi.kickoff.today.presentation.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kickoff26.feature.today.generated.resources.Res
import kickoff26.feature.today.generated.resources.today_vs_label
import org.jetbrains.compose.resources.stringResource
import thisissadeghi.kickoff.designsystem.XCard
import thisissadeghi.kickoff.designsystem.XText
import thisissadeghi.kickoff.designsystem.XTheme
import thisissadeghi.kickoff.today.data.model.MatchDto
import thisissadeghi.kickoff.today.data.model.TeamDto

@Composable
fun MatchCard(
    match: MatchDto,
    onClick: () -> Unit,
) {
    XCard(
        modifier = Modifier.width(300.dp).clickable(onClick = onClick),
        shape = RoundedCornerShape(24.dp), // override — see Component Overrides (24dp vs shapes.large=20dp)
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = if (match.isLive) 0.5f else 0.3f)),
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                GroupBadge(match.group, faded = !match.isLive)
                if (match.isLive) LiveBadge(match.liveMinuteLabel) else KickoffBadge(match.kickoffTime)
            }
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                TeamColumn(match.homeTeam, faded = !match.isLive)
                if (match.isLive) {
                    ScoreRow(match.homeScore, match.awayScore)
                } else {
                    XText(
                        text = stringResource(Res.string.today_vs_label),
                        style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Black),
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.4f),
                    )
                }
                TeamColumn(match.awayTeam, faded = !match.isLive)
            }
            StadiumRow(match.stadiumName, match.stadiumLocation)
        }
    }
}

@Preview
@Composable
private fun MatchCardLivePreview() {
    XTheme {
        MatchCard(
            match =
                MatchDto(
                    group = "A",
                    homeTeam = TeamDto(code = "MEX", name = "Mexico", flagUrl = ""),
                    awayTeam = TeamDto(code = "POL", name = "Poland", flagUrl = ""),
                    homeScore = 1,
                    awayScore = 0,
                    kickoffTime = "13:00",
                    isLive = true,
                    liveMinuteLabel = "45'",
                    stadiumName = "Estadio Azteca",
                    stadiumLocation = "Mexico City",
                    matchDateLabel = "Today",
                ),
            onClick = {},
        )
    }
}

@Preview
@Composable
private fun MatchCardUpcomingPreview() {
    XTheme {
        MatchCard(
            match =
                MatchDto(
                    group = "A",
                    homeTeam = TeamDto(code = "MEX", name = "Mexico", flagUrl = ""),
                    awayTeam = TeamDto(code = "POL", name = "Poland", flagUrl = ""),
                    homeScore = null,
                    awayScore = null,
                    kickoffTime = "13:00",
                    isLive = false,
                    liveMinuteLabel = null,
                    stadiumName = "Estadio Azteca",
                    stadiumLocation = "Mexico City",
                    matchDateLabel = "Today",
                ),
            onClick = {},
        )
    }
}
