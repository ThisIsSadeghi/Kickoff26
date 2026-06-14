package thisissadeghi.kickoff.matches.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kickoff26.feature.matches.generated.resources.Res
import kickoff26.feature.matches.generated.resources.ft_label
import kickoff26.feature.matches.generated.resources.vs_label
import org.jetbrains.compose.resources.stringResource
import thisissadeghi.kickoff.designsystem.XText
import thisissadeghi.kickoff.designsystem.XTheme
import thisissadeghi.kickoff.matches.data.model.MatchDto
import thisissadeghi.kickoff.matches.data.model.MatchStatus
import thisissadeghi.kickoff.matches.data.model.TeamDto

@Composable
fun MatchCenter(match: MatchDto) {
    val scoreStyle = MaterialTheme.typography.displaySmall.copy(fontSize = 30.sp, fontWeight = FontWeight.Black)
    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(4.dp)) {
        when (match.status) {
            MatchStatus.LIVE -> {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    XText("${match.homeScore}", style = scoreStyle, color = MaterialTheme.colorScheme.onSurface)
                    XText("-", style = scoreStyle, color = MaterialTheme.colorScheme.primary.copy(alpha = 0.3f))
                    XText("${match.awayScore}", style = scoreStyle, color = MaterialTheme.colorScheme.onSurface)
                }
                LiveBadge(minuteLabel = match.liveMinuteLabel.orEmpty())
            }
            MatchStatus.FINISHED -> {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    XText("${match.homeScore}", style = scoreStyle, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    XText("-", style = scoreStyle, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    XText("${match.awayScore}", style = scoreStyle, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                XText(
                    text = stringResource(Res.string.ft_label),
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Black, letterSpacing = 1.sp),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier =
                        Modifier
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.surfaceVariant)
                            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, CircleShape)
                            .padding(horizontal = 12.dp, vertical = 4.dp),
                )
            }
            MatchStatus.UPCOMING -> {
                XText(match.kickoffTimeLabel.orEmpty(), style = scoreStyle, color = MaterialTheme.colorScheme.primary)
                XText(
                    text = stringResource(Res.string.vs_label),
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, letterSpacing = 1.sp),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

@Preview
@Composable
private fun MatchCenterLivePreview() {
    val mexico = TeamDto(code = "MEX", name = "Mexico", flagUrl = "")
    val netherlands = TeamDto(code = "NED", name = "Netherlands", flagUrl = "")
    XTheme {
        MatchCenter(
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
        )
    }
}

@Preview
@Composable
private fun MatchCenterFinishedPreview() {
    val mexico = TeamDto(code = "MEX", name = "Mexico", flagUrl = "")
    val netherlands = TeamDto(code = "NED", name = "Netherlands", flagUrl = "")
    XTheme {
        MatchCenter(
            match =
                MatchDto(
                    id = "1",
                    group = "A",
                    homeTeam = mexico,
                    awayTeam = netherlands,
                    homeScore = 2,
                    awayScore = 1,
                    status = MatchStatus.FINISHED,
                    stadiumName = "Estadio Azteca",
                    stadiumLocation = "Mexico City",
                ),
        )
    }
}

@Preview
@Composable
private fun MatchCenterUpcomingPreview() {
    val argentina = TeamDto(code = "ARG", name = "Argentina", flagUrl = "")
    val brazil = TeamDto(code = "BRA", name = "Brazil", flagUrl = "")
    XTheme {
        MatchCenter(
            match =
                MatchDto(
                    id = "1",
                    group = "A",
                    homeTeam = argentina,
                    awayTeam = brazil,
                    status = MatchStatus.UPCOMING,
                    kickoffTimeLabel = "15:00",
                    stadiumName = "Estadio Azteca",
                    stadiumLocation = "Mexico City",
                ),
        )
    }
}
