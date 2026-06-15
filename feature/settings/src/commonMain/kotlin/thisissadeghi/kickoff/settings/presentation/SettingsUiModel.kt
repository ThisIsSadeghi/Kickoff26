package thisissadeghi.kickoff.settings.presentation

import thisissadeghi.kickoff.common.UiState
import thisissadeghi.kickoff.settings.data.model.SettingsDto

data class SettingsUiModel(
    val dataState: UiState<SettingsDto> = UiState.Uninitialized,
    val isTimeZonePickerOpen: Boolean = false,
)
