package thisissadeghi.kickoff.groups.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import kickoff26.feature.groups.generated.resources.Res
import kickoff26.feature.groups.generated.resources.cd_stadium
import kickoff26.feature.groups.generated.resources.cd_view_fixture
import kickoff26.feature.groups.generated.resources.ft_label
import kickoff26.feature.groups.generated.resources.stadium
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import thisissadeghi.kickoff.designsystem.DesignSystemResources
import thisissadeghi.kickoff.designsystem.XIcon
import thisissadeghi.kickoff.designsystem.XText
import thisissadeghi.kickoff.designsystem.XTheme
import thisissadeghi.kickoff.groups.data.model.FixtureDto
import thisissadeghi.kickoff.groups.data.model.FixtureStatus
import thisissadeghi.kickoff.groups.data.model.TeamDto

@Composable
fun FixtureCard(
    fixture: FixtureDto,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val isLive = fixture.status == FixtureStatus.LIVE
    val borderColor =
        if (isLive) {
            MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)
        } else {
            MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f)
        }
    val borderWidth = if (isLive) 2.dp else 1.dp
    Box(
        modifier =
            modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .background(MaterialTheme.colorScheme.surface)
                .border(borderWidth, borderColor, RoundedCornerShape(24.dp))
                .then(
                    if (fixture.status == FixtureStatus.FINISHED) Modifier.clickable(onClick = onClick) else Modifier,
                ).padding(16.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Row(
                modifier = Modifier.weight(1f),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                FixtureTeamCode(fixture.homeTeam.code)
                FixtureCenter(fixture)
                FixtureTeamCode(fixture.awayTeam.code)
            }
            FixtureTrailingIcon(fixture.status)
        }
        if (isLive) {
            LiveBadge(
                minuteLabel = fixture.liveMinuteLabel,
                modifier = Modifier.align(Alignment.TopEnd).padding(6.dp),
            )
        }
    }
}

@Composable
private fun FixtureTeamCode(code: String) {
    XText(
        text = code,
        style = MaterialTheme.typography.titleMedium.copy(fontSize = 18.sp, fontWeight = FontWeight.Bold),
        color = MaterialTheme.colorScheme.onSurface,
        textAlign = TextAlign.Center,
        modifier = Modifier.width(48.dp),
    )
}

@Composable
private fun FixtureCenter(fixture: FixtureDto) {
    when (fixture.status) {
        FixtureStatus.LIVE, FixtureStatus.FINISHED -> ScorePill(fixture)
        FixtureStatus.UPCOMING -> KickoffPill(fixture)
    }
}

@Composable
private fun ScorePill(fixture: FixtureDto) {
    val isLive = fixture.status == FixtureStatus.LIVE
    val bg =
        if (isLive) {
            MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f)
        } else {
            MaterialTheme.colorScheme.background.copy(alpha = 0.5f)
        }
    val borderColor =
        if (isLive) {
            MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)
        } else {
            MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.2f)
        }
    val homeColor =
        if (!isLive && (fixture.homeScore ?: 0) > (fixture.awayScore ?: 0)) {
            MaterialTheme.colorScheme.primary
        } else {
            MaterialTheme.colorScheme.onSurface
        }
    val awayColor =
        if (!isLive && (fixture.awayScore ?: 0) > (fixture.homeScore ?: 0)) {
            MaterialTheme.colorScheme.primary
        } else {
            MaterialTheme.colorScheme.onSurface
        }
    Row(
        modifier =
            Modifier
                .clip(RoundedCornerShape(16.dp))
                .background(bg)
                .border(1.dp, borderColor, RoundedCornerShape(16.dp))
                .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        ScoreDigit(fixture.homeScore, color = homeColor)
        if (isLive) {
            XText(
                text = "-",
                style = MaterialTheme.typography.labelLarge.copy(fontSize = 12.sp, fontWeight = FontWeight.Bold, letterSpacing = 0.1.em),
                color = MaterialTheme.colorScheme.tertiary,
            )
        } else {
            XText(
                text = stringResource(Res.string.ft_label),
                style = MaterialTheme.typography.labelLarge.copy(fontSize = 12.sp, fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        ScoreDigit(fixture.awayScore, color = awayColor)
    }
}

@Composable
private fun ScoreDigit(
    score: Int?,
    color: Color,
) {
    XText(
        text = score?.toString().orEmpty(),
        style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.ExtraBold),
        color = color,
    )
}

@Composable
private fun KickoffPill(fixture: FixtureDto) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        XText(
            text = fixture.dateLabel.orEmpty(),
            style = MaterialTheme.typography.labelLarge.copy(fontSize = 12.sp, fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 4.dp),
        )
        XText(
            text = fixture.kickoffTimeLabel.orEmpty(),
            style = MaterialTheme.typography.titleLarge.copy(fontSize = 20.sp, fontWeight = FontWeight.Black, letterSpacing = (-0.05).em),
            color = MaterialTheme.colorScheme.onSurface,
            modifier =
                Modifier
                    .clip(RoundedCornerShape(16.dp))
                    .background(MaterialTheme.colorScheme.background.copy(alpha = 0.8f))
                    .border(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.2f), RoundedCornerShape(16.dp))
                    .padding(horizontal = 20.dp, vertical = 8.dp),
        )
    }
}

@Composable
private fun FixtureTrailingIcon(status: FixtureStatus) {
    when (status) {
        FixtureStatus.LIVE ->
            XIcon(
                painter = painterResource(Res.drawable.stadium),
                contentDescription = stringResource(Res.string.cd_stadium),
                tint = MaterialTheme.colorScheme.primary,
            )
        FixtureStatus.FINISHED ->
            XIcon(
                painter = painterResource(DesignSystemResources.drawable.chevron_right),
                contentDescription = stringResource(Res.string.cd_view_fixture),
                tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f),
            )
        FixtureStatus.UPCOMING ->
            XIcon(
                painter = painterResource(DesignSystemResources.drawable.calendar_today),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
            )
    }
}

private val previewMexico = TeamDto(code = "MEX", name = "Mexico", flagUrl = "")
private val previewGhana = TeamDto(code = "GHA", name = "Ghana", flagUrl = "")
private val previewBrazil = TeamDto(code = "BRA", name = "Brazil", flagUrl = "")
private val previewCroatia = TeamDto(code = "CRO", name = "Croatia", flagUrl = "")

@Preview
@Composable
private fun FixtureCardLivePreview() {
    XTheme {
        FixtureCard(
            fixture =
                FixtureDto(
                    id = "live-1",
                    homeTeam = previewCroatia,
                    awayTeam = previewGhana,
                    homeScore = 1,
                    awayScore = 1,
                    status = FixtureStatus.LIVE,
                    liveMinuteLabel = "54",
                ),
            onClick = {},
        )
    }
}

@Preview
@Composable
private fun FixtureCardFinishedPreview() {
    XTheme {
        FixtureCard(
            fixture =
                FixtureDto(
                    id = "finished-1",
                    homeTeam = previewMexico,
                    awayTeam = previewBrazil,
                    homeScore = 2,
                    awayScore = 1,
                    status = FixtureStatus.FINISHED,
                ),
            onClick = {},
        )
    }
}

@Preview
@Composable
private fun FixtureCardUpcomingPreview() {
    XTheme {
        FixtureCard(
            fixture =
                FixtureDto(
                    id = "upcoming-1",
                    homeTeam = previewGhana,
                    awayTeam = previewMexico,
                    status = FixtureStatus.UPCOMING,
                    dateLabel = "June 24",
                    kickoffTimeLabel = "18:00",
                ),
            onClick = {},
        )
    }
}
