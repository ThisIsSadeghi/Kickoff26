package thisissadeghi.kickoff.teams.presentation

import thisissadeghi.kickoff.common.UiState
import thisissadeghi.kickoff.teams.data.model.TeamsDto

data class TeamsUiModel(
    val selectedFilter: String = "All",
    val favoritesOnly: Boolean = false,
    val dataState: UiState<TeamsDto> = UiState.Uninitialized,
)
