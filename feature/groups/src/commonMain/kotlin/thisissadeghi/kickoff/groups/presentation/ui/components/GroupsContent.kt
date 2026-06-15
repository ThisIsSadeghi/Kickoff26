package thisissadeghi.kickoff.groups.presentation.ui.components

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.collections.immutable.persistentListOf
import thisissadeghi.kickoff.designsystem.XTheme
import thisissadeghi.kickoff.groups.data.model.FixtureDto
import thisissadeghi.kickoff.groups.data.model.FixtureStatus
import thisissadeghi.kickoff.groups.data.model.GroupsDto
import thisissadeghi.kickoff.groups.data.model.StandingRowDto
import thisissadeghi.kickoff.groups.data.model.TeamDto

@Composable
fun GroupsContent(
    data: GroupsDto,
    selectedGroup: String,
    onGroupSelected: (String) -> Unit,
    onFixtureClick: (String) -> Unit,
) {
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        stickyHeader {
            GroupTabRow(groups = data.groups, selectedGroup = selectedGroup, onGroupSelected = onGroupSelected)
        }
        item {
            StandingsTable(
                groupLabel = selectedGroup,
                standings = data.standings,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 16.dp),
            )
        }
        item {
            FixturesSectionHeader(
                modifier = Modifier.padding(horizontal = 16.dp).padding(top = 16.dp, bottom = 16.dp),
            )
        }
        items(data.fixtures, key = { it.id }) { fixture ->
            FixtureCard(
                fixture = fixture,
                onClick = { onFixtureClick(fixture.id) },
                modifier = Modifier.padding(horizontal = 16.dp).padding(bottom = 12.dp),
            )
        }
        item { Spacer(Modifier.navigationBarsPadding()) }
    }
}

private val previewMexico = TeamDto(code = "MEX", nameEn = "Mexico", flagUrl = "")
private val previewBrazil = TeamDto(code = "BRA", nameEn = "Brazil", flagUrl = "")
private val previewCroatia = TeamDto(code = "CRO", nameEn = "Croatia", flagUrl = "")
private val previewGhana = TeamDto(code = "GHA", nameEn = "Ghana", flagUrl = "")

private val previewGroupsDto =
    GroupsDto(
        groups = persistentListOf("A", "B", "C", "D", "E", "F", "G", "H"),
        standings =
            persistentListOf(
                StandingRowDto(
                    rank = 1,
                    team = previewMexico,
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
                    team = previewBrazil,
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
                    team = previewCroatia,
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
                    team = previewGhana,
                    played = 2,
                    won = 0,
                    drawn = 0,
                    lost = 2,
                    goalsFor = 1,
                    goalsAgainst = 7,
                    goalDifference = -6,
                    points = 0,
                ),
            ),
        fixtures =
            persistentListOf(
                FixtureDto(
                    id = "fixture-1",
                    homeTeam = previewCroatia,
                    awayTeam = previewGhana,
                    homeScore = 1,
                    awayScore = 1,
                    status = FixtureStatus.LIVE,
                    liveMinuteLabel = "54",
                ),
                FixtureDto(
                    id = "fixture-2",
                    homeTeam = previewMexico,
                    awayTeam = previewBrazil,
                    homeScore = 2,
                    awayScore = 1,
                    status = FixtureStatus.FINISHED,
                ),
                FixtureDto(
                    id = "fixture-3",
                    homeTeam = previewGhana,
                    awayTeam = previewMexico,
                    status = FixtureStatus.UPCOMING,
                    dateLabel = "June 24",
                    kickoffTimeLabel = "18:00",
                ),
            ),
    )

@Preview
@Composable
private fun GroupsContentPreview() {
    XTheme {
        GroupsContent(
            data = previewGroupsDto,
            selectedGroup = "A",
            onGroupSelected = {},
            onFixtureClick = {},
        )
    }
}
