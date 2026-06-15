package thisissadeghi.kickoff.teams.presentation.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toImmutableList
import thisissadeghi.kickoff.designsystem.XTheme
import thisissadeghi.kickoff.teams.data.model.TeamDto
import thisissadeghi.kickoff.teams.data.model.TeamGroupDto
import thisissadeghi.kickoff.teams.data.model.TeamsDto

@Composable
fun TeamsContent(
    data: TeamsDto,
    selectedFilter: String,
    favoritesOnly: Boolean,
    onFilterSelected: (String) -> Unit,
    onFavoriteToggle: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val visibleGroups =
        data.groups
            .map { group ->
                if (favoritesOnly) {
                    group.copy(teams = group.teams.filter { it.isFavorite }.toImmutableList())
                } else {
                    group
                }
            }.filter { it.teams.isNotEmpty() && (selectedFilter == "All" || it.letter == selectedFilter) }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 32.dp),
    ) {
        item {
            TeamsFilterRow(selected = selectedFilter, onSelected = onFilterSelected)
        }
        visibleGroups.forEach { group ->
            item {
                GroupSectionHeader(letter = group.letter, modifier = Modifier.padding(bottom = 16.dp))
            }
            items(group.teams.chunked(2)) { row ->
                Row(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                    row.forEach { team ->
                        TeamCard(
                            team = team,
                            groupLetter = group.letter,
                            onFavoriteToggle = onFavoriteToggle,
                            modifier = Modifier.weight(1f),
                        )
                    }
                    if (row.size == 1) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
            item { Spacer(modifier = Modifier.height(24.dp)) }
        }
    }
}

private val previewTeamsDto =
    TeamsDto(
        groups =
            persistentListOf(
                TeamGroupDto(
                    letter = "A",
                    teams =
                        persistentListOf(
                            TeamDto(code = "CAN", nameEn = "Canada", flagUrl = "", isFavorite = true),
                            TeamDto(code = "USA", nameEn = "United States", flagUrl = "", isFavorite = false),
                        ),
                ),
                TeamGroupDto(
                    letter = "B",
                    teams =
                        persistentListOf(
                            TeamDto(code = "ENG", nameEn = "England", flagUrl = "", isFavorite = false),
                            TeamDto(code = "MEX", nameEn = "Mexico", flagUrl = "", isFavorite = false),
                        ),
                ),
                TeamGroupDto(
                    letter = "C",
                    teams =
                        persistentListOf(
                            TeamDto(code = "ARG", nameEn = "Argentina", flagUrl = "", isFavorite = false),
                            TeamDto(code = "FRA", nameEn = "France", flagUrl = "", isFavorite = false),
                        ),
                ),
            ),
    )

@Preview
@Composable
private fun TeamsContentPreview() {
    XTheme {
        TeamsContent(
            data = previewTeamsDto,
            selectedFilter = "All",
            favoritesOnly = false,
            onFilterSelected = {},
            onFavoriteToggle = {},
        )
    }
}
