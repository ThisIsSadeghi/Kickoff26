package thisissadeghi.kickoff.today.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import kickoff26.feature.today.generated.resources.Res
import kickoff26.feature.today.generated.resources.today_group_label_template
import kickoff26.feature.today.generated.resources.today_vs_label
import org.jetbrains.compose.resources.stringResource
import thisissadeghi.kickoff.designsystem.XText
import thisissadeghi.kickoff.designsystem.XTheme
import thisissadeghi.kickoff.today.data.model.MatchDto
import thisissadeghi.kickoff.today.data.model.TeamDto

@Composable
fun UpcomingMatchRow(
    match: MatchDto,
    onClick: () -> Unit,
) {
    Row(
        modifier =
            Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp)) // override — see Component Overrides
                .background(MaterialTheme.colorScheme.surface)
                .border(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.2f), RoundedCornerShape(24.dp))
                .clickable(onClick = onClick)
                .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column {
            XText(
                text = match.matchDateLabel,
                style = MaterialTheme.typography.bodyMedium.copy(fontSize = 14.sp, fontWeight = FontWeight.Black),
            )
            XText(
                text = match.kickoffTime,
                style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp, fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        Row(
            modifier = Modifier.weight(1f),
            horizontalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterHorizontally),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            FlagTeamLabel(match.homeTeam)
            XText(
                text = stringResource(Res.string.today_vs_label),
                style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp, fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.outlineVariant,
            )
            FlagTeamLabel(match.awayTeam)
        }
        XText(
            text = stringResource(Res.string.today_group_label_template, match.group),
            style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp, fontWeight = FontWeight.Bold, letterSpacing = (-0.05).em),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier =
                Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
                    .padding(horizontal = 8.dp, vertical = 2.dp),
        )
    }
}

@Preview
@Composable
private fun UpcomingMatchRowPreview() {
    XTheme {
        UpcomingMatchRow(
            match =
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
            onClick = {},
        )
    }
}
