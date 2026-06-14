package thisissadeghi.kickoff.teams.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import thisissadeghi.kickoff.common.Either
import thisissadeghi.kickoff.common.UiState
import thisissadeghi.kickoff.common.setState
import thisissadeghi.kickoff.teams.data.repository.TeamsRepository

class TeamsViewModel(
    private val repository: TeamsRepository,
) : ViewModel() {
    private val _uiModel = MutableStateFlow(TeamsUiModel())
    val uiModel: StateFlow<TeamsUiModel> = _uiModel.asStateFlow()

    init {
        loadTeams()
    }

    private fun loadTeams() {
        viewModelScope.launch {
            _uiModel.setState { copy(dataState = UiState.Loading) }
            when (val result = repository.getTeams()) {
                is Either.Success -> _uiModel.setState { copy(dataState = UiState.Success(result.data)) }
                is Either.Failure -> _uiModel.setState { copy(dataState = UiState.Failed(result.error)) }
            }
        }
    }

    fun retry() = loadTeams()

    fun onFilterSelected(filter: String) = _uiModel.setState { copy(selectedFilter = filter) }

    fun onFavoritesToggle() = _uiModel.setState { copy(favoritesOnly = !favoritesOnly) }

    fun onFavoriteToggle(teamCode: String) {
        when (val result = repository.toggleFavorite(teamCode)) {
            is Either.Success -> _uiModel.setState { copy(dataState = UiState.Success(result.data)) }
            is Either.Failure -> _uiModel.setState { copy(dataState = UiState.Failed(result.error)) }
        }
    }
}
