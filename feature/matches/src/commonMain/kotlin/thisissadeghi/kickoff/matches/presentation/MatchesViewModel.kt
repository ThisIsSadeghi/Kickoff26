package thisissadeghi.kickoff.matches.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import thisissadeghi.kickoff.common.Either
import thisissadeghi.kickoff.common.UiState
import thisissadeghi.kickoff.common.setState
import thisissadeghi.kickoff.matches.data.model.MatchesTab
import thisissadeghi.kickoff.matches.data.repository.MatchesRepository

class MatchesViewModel(
    private val repository: MatchesRepository,
) : ViewModel() {
    private val _uiModel = MutableStateFlow(MatchesUiModel())
    val uiModel: StateFlow<MatchesUiModel> = _uiModel.asStateFlow()

    init {
        loadMatches()
    }

    private fun loadMatches() {
        viewModelScope.launch {
            _uiModel.setState { copy(dataState = UiState.Loading) }
            val current = _uiModel.value
            when (
                val result =
                    repository.getMatches(
                        matchday = current.selectedMatchday,
                        group = current.selectedGroup,
                    )
            ) {
                is Either.Success -> _uiModel.setState { copy(dataState = UiState.Success(result.data)) }
                is Either.Failure -> _uiModel.setState { copy(dataState = UiState.Failed(result.error)) }
            }
        }
    }

    fun retry() = loadMatches()

    fun onTabSelected(tab: MatchesTab) {
        _uiModel.setState { copy(selectedTab = tab) }
    }

    fun onMatchdaySelected(matchday: Int) {
        _uiModel.setState { copy(selectedMatchday = matchday) }
        loadMatches()
    }

    fun onGroupSelected(group: String) {
        _uiModel.setState { copy(selectedGroup = group) }
        loadMatches()
    }
}
