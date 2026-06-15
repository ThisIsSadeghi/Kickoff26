package thisissadeghi.kickoff.today.presentation

import thisissadeghi.kickoff.common.UiState
import thisissadeghi.kickoff.today.data.model.TodayDto

data class TodayUiModel(
    val dataState: UiState<TodayDto> = UiState.Uninitialized,
)
