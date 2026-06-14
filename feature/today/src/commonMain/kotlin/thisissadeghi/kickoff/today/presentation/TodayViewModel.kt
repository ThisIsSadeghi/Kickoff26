package thisissadeghi.kickoff.today.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import thisissadeghi.kickoff.common.Either
import thisissadeghi.kickoff.common.UiState
import thisissadeghi.kickoff.common.locale.LanguageController
import thisissadeghi.kickoff.common.setState
import thisissadeghi.kickoff.today.data.repository.TodayRepository

class TodayViewModel(
    private val repository: TodayRepository,
    private val languageController: LanguageController,
) : ViewModel() {
    private val _uiModel = MutableStateFlow(TodayUiModel())
    val uiModel: StateFlow<TodayUiModel> = _uiModel.asStateFlow()

    init {
        observeLanguage()
        loadToday()
    }

    private fun observeLanguage() {
        viewModelScope.launch {
            languageController.language.collect { tag ->
                _uiModel.setState { copy(language = if (tag == "fa") "FA" else "EN") }
            }
        }
    }

    fun loadToday() {
        viewModelScope.launch {
            _uiModel.setState { copy(dataState = UiState.Loading) }
            when (val result = repository.getToday()) {
                is Either.Success -> _uiModel.setState { copy(dataState = UiState.Success(result.data)) }
                is Either.Failure -> _uiModel.setState { copy(dataState = UiState.Failed(result.error)) }
            }
        }
    }

    fun retry() = loadToday()

    fun onLanguageToggle() {
        val newTag = if (_uiModel.value.language == "EN") "fa" else "en"
        languageController.setLanguage(newTag)
    }
}
