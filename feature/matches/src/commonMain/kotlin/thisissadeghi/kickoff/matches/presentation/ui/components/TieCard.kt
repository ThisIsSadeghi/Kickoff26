package thisissadeghi.kickoff.matches.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import thisissadeghi.kickoff.designsystem.XTheme
import thisissadeghi.kickoff.matches.data.model.KnockoutSide
import thisissadeghi.kickoff.matches.data.model.KnockoutTieDto
import thisissadeghi.kickoff.matches.data.model.TeamDto

/**
 * One bracket tie.
 *
 * - Both teams resolved -> two [TieRow]s with scores + winner highlight.
 * - Unresolved ([isFirstRound] == true, i.e. Round of 32): [TieRow]s render "TBD" for the
 *   missing side(s) — `home_team_label`/`away_team_label` are NOT surfaced (Design Decision).
 * - Unresolved in any later round (R16/QF/SF): the caller renders [LockedPlaceholderCard]
 *   instead of this composable.
 */
@Composable
fun TieCard(
    tie: KnockoutTieDto,
    modifier: Modifier = Modifier,
    height: Dp = 64.dp,
) {
    val resolved = tie.homeTeam != null && tie.awayTeam != null
    Column(
        modifier =
            modifier
                .fillMaxWidth()
                .height(height)
                .clip(MaterialTheme.shapes.medium)
                .background(MaterialTheme.colorScheme.surface)
                .border(
                    1.dp,
                    MaterialTheme.colorScheme.outlineVariant.copy(alpha = if (resolved) 0.3f else 0.1f),
                    MaterialTheme.shapes.medium,
                ).alpha(if (resolved) 1f else 0.4f)
                .padding(8.dp),
        verticalArrangement = Arrangement.Center,
    ) {
        TieRow(team = tie.homeTeam, score = tie.homeScore, isWinner = tie.winner == KnockoutSide.HOME)
        TieRow(team = tie.awayTeam, score = tie.awayScore, isWinner = tie.winner == KnockoutSide.AWAY)
    }
}

@Preview
@Composable
private fun TieCardResolvedPreview() {
    XTheme {
        TieCard(
            tie =
                KnockoutTieDto(
                    homeTeam = TeamDto(code = "MEX", nameEn = "Mexico", flagUrl = ""),
                    awayTeam = TeamDto(code = "NED", nameEn = "Netherlands", flagUrl = ""),
                    homeScore = "2",
                    awayScore = "1",
                    winner = KnockoutSide.HOME,
                ),
        )
    }
}

@Preview
@Composable
private fun TieCardTbdPreview() {
    XTheme {
        TieCard(
            tie =
                KnockoutTieDto(
                    homeTeam = TeamDto(code = "USA", nameEn = "United States", flagUrl = ""),
                    awayTeam = null,
                ),
        )
    }
}
