package thisissadeghi.kickoff.matches.presentation.ui.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import thisissadeghi.kickoff.designsystem.XTheme
import thisissadeghi.kickoff.matches.data.model.KnockoutFinalDto
import thisissadeghi.kickoff.matches.data.model.KnockoutRoundDto
import thisissadeghi.kickoff.matches.data.model.KnockoutSide
import thisissadeghi.kickoff.matches.data.model.KnockoutTieDto
import thisissadeghi.kickoff.matches.data.model.TeamDto

/**
 * Knockout-stage bracket: a horizontally scrollable [LazyRow] of [BracketColumn]s (one per
 * [KnockoutRoundDto]) followed by [FinalColumn]. The 48dp gap between adjacent columns is itself
 * a [BracketConnector] (or [ConnectorLeft] before [FinalColumn]) item — replacing what would
 * otherwise be `Arrangement.spacedBy(48.dp)` so the connector lines are drawn in the gap.
 *
 * Every column/connector shares one [bracketHeight], driven by the Round of 32 column (16
 * ties @ 64dp + 15 gaps @ 16dp + the [KNOCKOUT_HEADER_HEIGHT] header) — the tallest round. The
 * [LazyRow] adds `verticalScroll` since that height (~1300dp) exceeds the viewport.
 *
 * Each [BracketColumn] reports its ties' y-centers via `onTiePositioned`, lifted here into a
 * `roundIndex to tieIndex -> yCenter` map. [BracketConnector] draws the count-agnostic 2-to-1
 * pairing (round N's ties `2i`/`2i+1` -> round N+1's tie `i`); [ConnectorLeft] draws every
 * semi-final tie's y-center into the Final card's geometric center.
 */
@Composable
fun KnockoutContent(
    rounds: ImmutableList<KnockoutRoundDto>,
    final: KnockoutFinalDto,
    modifier: Modifier = Modifier,
) {
    val positions = remember { mutableStateMapOf<Pair<Int, Int>, Float>() }

    // Driven by Round of 32 (16 ties @ 64dp + 15 gaps @ 16dp) — must match BracketColumn's
    // R32 sizing so every other column/connector stretches to the same total height.
    val r32TieCount = rounds.firstOrNull()?.ties?.size ?: 0
    val bracketHeight = KNOCKOUT_HEADER_HEIGHT + 64.dp * r32TieCount + 16.dp * (r32TieCount - 1).coerceAtLeast(0)

    LazyRow(
        modifier = modifier.fillMaxSize().verticalScroll(rememberScrollState()),
        contentPadding = PaddingValues(horizontal = 24.dp, vertical = 16.dp),
    ) {
        rounds.forEachIndexed { roundIndex, round ->
            item {
                BracketColumn(
                    round = round,
                    onTiePositioned = { tieIndex, yCenter -> positions[roundIndex to tieIndex] = yCenter },
                    bracketHeight = bracketHeight,
                )
            }

            val nextRound = rounds.getOrNull(roundIndex + 1)
            item {
                if (nextRound != null) {
                    val sourceCenters = (0 until round.ties.size).map { positions[roundIndex to it] ?: 0f }
                    val targetCenters = (0 until nextRound.ties.size).map { positions[roundIndex + 1 to it] ?: 0f }
                    BracketConnector(sourceCenters = sourceCenters, targetCenters = targetCenters, bracketHeight = bracketHeight)
                } else {
                    val sourceCenters = (0 until round.ties.size).map { positions[roundIndex to it] ?: 0f }
                    ConnectorLeft(sourceCenters = sourceCenters, bracketHeight = bracketHeight)
                }
            }
        }

        item {
            FinalColumn(final = final, bracketHeight = bracketHeight)
        }
    }
}

private val previewRounds: ImmutableList<KnockoutRoundDto> =
    persistentListOf(
        KnockoutRoundDto(
            roundLabel = "Round of 32",
            ties =
                persistentListOf(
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
        KnockoutRoundDto(roundLabel = "Round of 16", ties = persistentListOf(KnockoutTieDto())),
    )

private val previewFinal =
    KnockoutFinalDto(
        dateLabel = "July 19, 2026",
        stadiumName = "MetLife Stadium",
        stadiumLocation = "New York/New Jersey (East Rutherford)",
    )

@Preview
@Composable
private fun KnockoutContentPreview() {
    XTheme {
        KnockoutContent(rounds = previewRounds, final = previewFinal)
    }
}
