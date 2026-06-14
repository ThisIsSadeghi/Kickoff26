package thisissadeghi.kickoff.groups.presentation

import thisissadeghi.kickoff.common.UiState
import thisissadeghi.kickoff.groups.data.model.GroupsDto

data class GroupsUiModel(
    val selectedGroup: String = "A",
    val dataState: UiState<GroupsDto> = UiState.Uninitialized,
)
