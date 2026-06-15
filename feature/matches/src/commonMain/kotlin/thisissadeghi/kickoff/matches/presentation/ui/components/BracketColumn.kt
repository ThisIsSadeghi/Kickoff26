package thisissadeghi.kickoff.matches.presentation.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.boundsInParent
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import thisissadeghi.kickoff.designsystem.XText
import thisissadeghi.kickoff.designsystem.XTheme
import thisissadeghi.kickoff.matches.data.model.KnockoutRoundDto
import thisissadeghi.kickoff.matches.data.model.KnockoutSide
import thisissadeghi.kickoff.matches.data.model.KnockoutTieDto
import thisissadeghi.kickoff.matches.data.model.TeamDto

private const val ROUND_OF_32_TIE_COUNT = 16

/**
 * Header height (round-label [XText] + its 24dp bottom padding) shared by every bracket
 * column. [BracketConnector]/[ConnectorLeft] render an invisible `Spacer` of this height so
 * their `Canvas`'s y=0 lines up with each column's ties-content origin.
 */
internal val KNOCKOUT_HEADER_HEIGHT = 40.dp

/**
 * One bracket column: header ([KnockoutRoundDto.roundLabel]) + a [Column] of tie cards.
 *
 * Round-dependent rendering:
 * - Round of 32 (16 ties): always [TieCard] at 64dp (unresolved sides render "TBD" per [TieCard]).
 * - Later rounds (R16/QF/SF — 8/4/2 ties): a resolved tie renders [TieCard]; an unresolved tie
 *   renders [LockedPlaceholderCard] sized/dimmed per round (96dp/0.6, 112dp/0.4, 128dp/0.3).
 *
 * The whole column is sized to [bracketHeight] (shared across every column/connector, see
 * [KnockoutContent]); the ties sit in a `weight(1f)` container below the header, distributed
 * with a per-round [Arrangement] matching tokens_knockout.md: R32 -> `SpaceBetween`
 * (`justify-between`), R16/QF -> `SpaceAround` (`justify-around`), SF -> `Center`
 * (`justify-center`).
 *
 * Each tie reports its y-center (relative to the `weight(1f)` ties container, i.e. comparable
 * across columns since every column shares the same [KNOCKOUT_HEADER_HEIGHT] header) via
 * [onTiePositioned] so [KnockoutContent] can draw [BracketConnector]/[ConnectorLeft] overlays.
 */
@Composable
fun BracketColumn(
    round: KnockoutRoundDto,
    onTiePositioned: (tieIndex: Int, yCenter: Float) -> Unit,
    bracketHeight: Dp,
    modifier: Modifier = Modifier,
    width: Dp = 192.dp,
) {
    val tieCount = round.ties.size
    val (height, opacity) =
        when (tieCount) {
            ROUND_OF_32_TIE_COUNT -> 64.dp to 1f
            8 -> 96.dp to 0.6f
            4 -> 112.dp to 0.4f
            else -> 128.dp to 0.3f
        }
    val tieArrangement =
        when (tieCount) {
            ROUND_OF_32_TIE_COUNT -> Arrangement.SpaceBetween
            8, 4 -> Arrangement.SpaceAround
            else -> Arrangement.Center
        }

    Column(modifier = modifier.width(width).height(bracketHeight)) {
        XText(
            text = round.roundLabel,
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, letterSpacing = 1.sp),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth().padding(bottom = 24.dp),
        )
        Column(modifier = Modifier.weight(1f).fillMaxWidth(), verticalArrangement = tieArrangement) {
            round.ties.forEachIndexed { index, tie ->
                val resolved = tie.homeTeam != null && tie.awayTeam != null
                val tieModifier =
                    Modifier
                        .fillMaxWidth()
                        .onGloballyPositioned { coords ->
                            onTiePositioned(index, coords.boundsInParent().center.y)
                        }
                if (tieCount == ROUND_OF_32_TIE_COUNT || resolved) {
                    TieCard(tie = tie, modifier = tieModifier, height = if (resolved) 64.dp else height)
                } else {
                    LockedPlaceholderCard(height = height, opacity = opacity, modifier = tieModifier)
                }
            }
        }
    }
}

@Preview
@Composable
private fun BracketColumnRoundOf32Preview() {
    XTheme {
        BracketColumn(
            round =
                KnockoutRoundDto(
                    roundLabel = "Round of 32",
                    ties =
                        kotlinx.collections.immutable.persistentListOf(
                            KnockoutTieDto(
                                homeTeam = TeamDto(code = "MEX", nameEn = "Mexico", flagUrl = ""),
                                awayTeam = TeamDto(code = "NED", nameEn = "Netherlands", flagUrl = ""),
                                homeScore = "2",
                                awayScore = "1",
                                winner = KnockoutSide.HOME,
                            ),
                            KnockoutTieDto(homeTeam = TeamDto(code = "USA", nameEn = "United States", flagUrl = ""), awayTeam = null),
                        ),
                ),
            onTiePositioned = { _, _ -> },
            bracketHeight = 200.dp,
        )
    }
}

@Preview
@Composable
private fun BracketColumnRoundOf16Preview() {
    XTheme {
        BracketColumn(
            round =
                KnockoutRoundDto(
                    roundLabel = "Round of 16",
                    ties =
                        kotlinx.collections.immutable.persistentListOf(
                            KnockoutTieDto(
                                homeTeam = TeamDto(code = "MEX", nameEn = "Mexico", flagUrl = ""),
                                awayTeam = TeamDto(code = "NED", nameEn = "Netherlands", flagUrl = ""),
                                homeScore = "2",
                                awayScore = "1",
                                winner = KnockoutSide.HOME,
                            ),
                            KnockoutTieDto(),
                        ),
                ),
            onTiePositioned = { _, _ -> },
            bracketHeight = 200.dp,
        )
    }
}
