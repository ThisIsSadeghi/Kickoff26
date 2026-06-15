package thisissadeghi.kickoff.matches.presentation.ui.components

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.collections.immutable.toImmutableList
import thisissadeghi.kickoff.designsystem.XTheme
import thisissadeghi.kickoff.matches.data.model.MatchDateSectionDto
import thisissadeghi.kickoff.matches.data.model.MatchDto
import thisissadeghi.kickoff.matches.data.model.MatchStatus
import thisissadeghi.kickoff.matches.data.model.MatchesDto
import thisissadeghi.kickoff.matches.data.model.TeamDto

@Composable
fun GroupStageContent(
    data: MatchesDto,
    selectedMatchday: Int,
    selectedGroup: String,
    onMatchdaySelected: (Int) -> Unit,
    onGroupSelected: (String) -> Unit,
    onMatchClick: (String) -> Unit,
) {
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        stickyHeader {
            StickyFilterRow(
                matchdays = data.matchdays,
                selectedMatchday = selectedMatchday,
                groups = data.groups,
                selectedGroup = selectedGroup,
                onMatchdaySelected = onMatchdaySelected,
                onGroupSelected = onGroupSelected,
            )
        }
        if (data.dateSections.isEmpty()) {
            item { EmptyContent() }
        } else {
            data.dateSections.forEach { section ->
                item { DateHeader(section.dateLabel) }
                itemsIndexed(section.matches, key = { _, match -> match.id }) { index, match ->
                    val bottomSpacing = if (index == section.matches.lastIndex) 32.dp else 16.dp
                    MatchCard(
                        match = match,
                        onMatchClick = onMatchClick,
                        modifier = Modifier.padding(bottom = bottomSpacing),
                    )
                }
            }
        }
    }
}

@Preview
@Composable
private fun GroupStageContentPreview() {
    val mexico = TeamDto(code = "MEX", nameEn = "Mexico", flagUrl = "")
    val netherlands = TeamDto(code = "NED", nameEn = "Netherlands", flagUrl = "")
    val match =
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
        )
    XTheme {
        GroupStageContent(
            data =
                MatchesDto(
                    matchdays = listOf(1, 2, 3).toImmutableList(),
                    groups = listOf("A", "B", "C", "D", "E", "F").toImmutableList(),
                    dateSections =
                        listOf(MatchDateSectionDto(dateLabel = "FRIDAY, JUNE 12", matches = listOf(match).toImmutableList()))
                            .toImmutableList(),
                    knockoutRounds = emptyList<thisissadeghi.kickoff.matches.data.model.KnockoutRoundDto>().toImmutableList(),
                    final =
                        thisissadeghi.kickoff.matches.data.model.KnockoutFinalDto(
                            dateLabel = "July 19, 2026",
                            stadiumName = "MetLife Stadium",
                            stadiumLocation = "New York/New Jersey (East Rutherford)",
                        ),
                ),
            selectedMatchday = 1,
            selectedGroup = "A",
            onMatchdaySelected = {},
            onGroupSelected = {},
            onMatchClick = {},
        )
    }
}

@Preview
@Composable
private fun GroupStageContentEmptyPreview() {
    XTheme {
        GroupStageContent(
            data =
                MatchesDto(
                    matchdays = listOf(1, 2, 3).toImmutableList(),
                    groups = listOf("A", "B", "C", "D", "E", "F").toImmutableList(),
                    dateSections = emptyList<MatchDateSectionDto>().toImmutableList(),
                    knockoutRounds = emptyList<thisissadeghi.kickoff.matches.data.model.KnockoutRoundDto>().toImmutableList(),
                    final =
                        thisissadeghi.kickoff.matches.data.model.KnockoutFinalDto(
                            dateLabel = "July 19, 2026",
                            stadiumName = "MetLife Stadium",
                            stadiumLocation = "New York/New Jersey (East Rutherford)",
                        ),
                ),
            selectedMatchday = 1,
            selectedGroup = "A",
            onMatchdaySelected = {},
            onGroupSelected = {},
            onMatchClick = {},
        )
    }
}
