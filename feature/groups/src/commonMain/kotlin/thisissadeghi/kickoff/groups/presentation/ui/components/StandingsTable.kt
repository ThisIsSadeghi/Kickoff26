package thisissadeghi.kickoff.groups.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import kickoff26.feature.groups.generated.resources.Res
import kickoff26.feature.groups.generated.resources.standings_col_d
import kickoff26.feature.groups.generated.resources.standings_col_ga
import kickoff26.feature.groups.generated.resources.standings_col_gd
import kickoff26.feature.groups.generated.resources.standings_col_gf
import kickoff26.feature.groups.generated.resources.standings_col_l
import kickoff26.feature.groups.generated.resources.standings_col_mp
import kickoff26.feature.groups.generated.resources.standings_col_pts
import kickoff26.feature.groups.generated.resources.standings_col_rank
import kickoff26.feature.groups.generated.resources.standings_col_team
import kickoff26.feature.groups.generated.resources.standings_col_w
import kickoff26.feature.groups.generated.resources.standings_header_template
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import org.jetbrains.compose.resources.stringResource
import thisissadeghi.kickoff.designsystem.AsyncImage
import thisissadeghi.kickoff.designsystem.DesignSystemResources
import thisissadeghi.kickoff.designsystem.XHorizontalDivider
import thisissadeghi.kickoff.designsystem.XText
import thisissadeghi.kickoff.designsystem.XTheme
import thisissadeghi.kickoff.groups.data.model.StandingRowDto
import thisissadeghi.kickoff.groups.data.model.TeamDto
import thisissadeghi.kickoff.groups.presentation.ui.formatGoalDifference
import thisissadeghi.kickoff.groups.presentation.ui.localizedName

@Composable
fun StandingsTable(
    groupLabel: String,
    standings: ImmutableList<StandingRowDto>,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier =
            modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .background(MaterialTheme.colorScheme.surface)
                .border(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.2f), RoundedCornerShape(24.dp)),
    ) {
        Row(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.1f))
                    .padding(horizontal = 16.dp, vertical = 12.dp),
        ) {
            XText(
                text = stringResource(Res.string.standings_header_template, groupLabel),
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, letterSpacing = 0.025.em),
                color = MaterialTheme.colorScheme.onSurface,
            )
        }
        XHorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f))
        Row(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f))
                    .padding(vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            StandingsHeaderCell(stringResource(Res.string.standings_col_rank), modifier = Modifier.width(32.dp))
            StandingsHeaderCell(stringResource(Res.string.standings_col_team), modifier = Modifier.weight(1f), startPadding = 8.dp)
            StandingsHeaderCell(stringResource(Res.string.standings_col_mp), modifier = Modifier.width(28.dp))
            StandingsHeaderCell(stringResource(Res.string.standings_col_w), modifier = Modifier.width(28.dp))
            StandingsHeaderCell(stringResource(Res.string.standings_col_d), modifier = Modifier.width(24.dp))
            StandingsHeaderCell(stringResource(Res.string.standings_col_l), modifier = Modifier.width(24.dp))
            StandingsHeaderCell(stringResource(Res.string.standings_col_gf), modifier = Modifier.width(28.dp))
            StandingsHeaderCell(stringResource(Res.string.standings_col_ga), modifier = Modifier.width(28.dp))
            StandingsHeaderCell(stringResource(Res.string.standings_col_gd), modifier = Modifier.width(32.dp))
            StandingsHeaderCell(
                text = stringResource(Res.string.standings_col_pts),
                modifier = Modifier.width(36.dp),
                color = MaterialTheme.colorScheme.primary,
            )
        }
        standings.forEachIndexed { index, row ->
            StandingsRow(row)
            if (index != standings.lastIndex) {
                XHorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.1f))
            }
        }
    }
}

@Composable
fun StandingsHeaderCell(
    text: String,
    modifier: Modifier = Modifier,
    startPadding: Dp = 0.dp,
    color: Color = MaterialTheme.colorScheme.onSurfaceVariant,
) {
    XText(
        text = text,
        style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = (-0.05).em),
        color = color,
        textAlign = TextAlign.Center,
        modifier = modifier.padding(start = startPadding),
    )
}

@Composable
fun StandingsRow(row: StandingRowDto) {
    val highlighted = row.rank <= 2
    val tintAlpha =
        if (row.rank == 1) {
            0.2f
        } else if (row.rank == 2) {
            0.1f
        } else {
            0f
        }
    Box(
        modifier =
            Modifier
                .fillMaxWidth()
                .then(
                    if (highlighted) {
                        Modifier.background(MaterialTheme.colorScheme.primaryContainer.copy(alpha = tintAlpha))
                    } else {
                        Modifier
                    },
                ),
    ) {
        if (highlighted) {
            Box(
                modifier =
                    Modifier
                        .width(4.dp)
                        .fillMaxHeight()
                        .align(Alignment.CenterStart)
                        .background(MaterialTheme.colorScheme.primary),
            )
        }
        Row(
            modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp).padding(start = 12.dp, end = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            XText(
                text = row.rank.toString(),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.width(32.dp),
            )
            Row(
                modifier = Modifier.weight(1f).padding(start = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                AsyncImage(
                    url = row.team.flagUrl,
                    loadingResId = DesignSystemResources.drawable.ds_image_placeholder,
                    contentDescription = row.team.localizedName(),
                    contentScale = ContentScale.Crop,
                    modifier =
                        Modifier
                            .size(20.dp)
                            .clip(RoundedCornerShape(4.dp))
                            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(4.dp))
                            .background(MaterialTheme.colorScheme.surfaceVariant),
                )
                XText(
                    text = row.team.code,
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface,
                )
            }
            StandingsStatCell(row.played)
            StandingsStatCell(row.won)
            StandingsStatCell(row.drawn, width = 24.dp)
            StandingsStatCell(row.lost, width = 24.dp)
            StandingsStatCell(row.goalsFor)
            StandingsStatCell(row.goalsAgainst)
            StandingsStatCell(
                text = formatGoalDifference(row.goalDifference),
                width = 32.dp,
                color = if (row.goalDifference < 0) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurface,
            )
            XText(
                text = row.points.toString(),
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                color = if (highlighted) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center,
                modifier = Modifier.width(36.dp),
            )
        }
    }
}

@Composable
fun StandingsStatCell(
    value: Int,
    width: Dp = 28.dp,
) {
    StandingsStatCell(text = value.toString(), width = width)
}

@Composable
fun StandingsStatCell(
    text: String,
    width: Dp = 28.dp,
    color: Color = MaterialTheme.colorScheme.onSurface,
) {
    XText(
        text = text,
        style = MaterialTheme.typography.bodyMedium,
        color = color,
        textAlign = TextAlign.Center,
        modifier = Modifier.width(width),
    )
}

private val previewStandings =
    persistentListOf(
        StandingRowDto(
            rank = 1,
            team = TeamDto(code = "MEX", nameEn = "Mexico", flagUrl = ""),
            played = 2,
            won = 2,
            drawn = 0,
            lost = 0,
            goalsFor = 5,
            goalsAgainst = 2,
            goalDifference = 3,
            points = 6,
        ),
        StandingRowDto(
            rank = 2,
            team = TeamDto(code = "BRA", nameEn = "Brazil", flagUrl = ""),
            played = 2,
            won = 1,
            drawn = 1,
            lost = 0,
            goalsFor = 4,
            goalsAgainst = 2,
            goalDifference = 2,
            points = 4,
        ),
        StandingRowDto(
            rank = 3,
            team = TeamDto(code = "CRO", nameEn = "Croatia", flagUrl = ""),
            played = 2,
            won = 0,
            drawn = 1,
            lost = 1,
            goalsFor = 2,
            goalsAgainst = 3,
            goalDifference = -1,
            points = 1,
        ),
        StandingRowDto(
            rank = 4,
            team = TeamDto(code = "GHA", nameEn = "Ghana", flagUrl = ""),
            played = 2,
            won = 0,
            drawn = 0,
            lost = 2,
            goalsFor = 1,
            goalsAgainst = 7,
            goalDifference = -6,
            points = 0,
        ),
    )

@Preview
@Composable
private fun StandingsTablePreview() {
    XTheme {
        StandingsTable(groupLabel = "A", standings = previewStandings)
    }
}
