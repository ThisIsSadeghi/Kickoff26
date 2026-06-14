package thisissadeghi.kickoff.settings.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import thisissadeghi.kickoff.common.Either
import thisissadeghi.kickoff.common.UiState
import thisissadeghi.kickoff.common.setState
import thisissadeghi.kickoff.common.theme.AppThemeMode
import thisissadeghi.kickoff.settings.data.model.AppLanguage
import thisissadeghi.kickoff.settings.data.repository.SettingsRepository

class SettingsViewModel(
    private val repository: SettingsRepository,
) : ViewModel() {
    private val _uiModel = MutableStateFlow(SettingsUiModel())
    val uiModel: StateFlow<SettingsUiModel> = _uiModel.asStateFlow()

    init {
        loadSettings()
    }

    fun loadSettings() {
        viewModelScope.launch {
            _uiModel.setState { copy(dataState = UiState.Loading) }
            when (val result = repository.getSettings()) {
                is Either.Success -> _uiModel.setState { copy(dataState = UiState.Success(result.data)) }
                is Either.Failure -> _uiModel.setState { copy(dataState = UiState.Failed(result.error)) }
            }
        }
    }

    fun retry() = loadSettings()

    fun onLanguageSelected(language: AppLanguage) {
        repository.setLanguage(language)
        val state = _uiModel.value.dataState
        if (state is UiState.Success) {
            _uiModel.setState { copy(dataState = UiState.Success(state.value.copy(language = language))) }
        }
    }

    fun onThemeSelected(mode: AppThemeMode) {
        repository.setThemeMode(mode)
        val state = _uiModel.value.dataState
        if (state is UiState.Success) {
            _uiModel.setState { copy(dataState = UiState.Success(state.value.copy(themeMode = mode))) }
        }
    }

    fun onTimeZoneClick() {
        // Destination out of scope per blueprint (no-op).
    }

    fun onPrivacyPolicyClick() {
        // Destination out of scope per blueprint (no-op).
    }

    fun onTermsOfServiceClick() {
        // Destination out of scope per blueprint (no-op).
    }

    fun onLicensesClick() {
        // Destination out of scope per blueprint (no-op).
    }
}
