package thisissadeghi.kickoff.matches.presentation

import thisissadeghi.kickoff.common.UiState
import thisissadeghi.kickoff.matches.data.model.MatchesDto
import thisissadeghi.kickoff.matches.data.model.MatchesTab

data class MatchesUiModel(
    val selectedTab: MatchesTab = MatchesTab.GROUP_STAGE,
    val selectedMatchday: Int = 1,
    val selectedGroup: String = "A",
    val dataState: UiState<MatchesDto> = UiState.Uninitialized,
)
