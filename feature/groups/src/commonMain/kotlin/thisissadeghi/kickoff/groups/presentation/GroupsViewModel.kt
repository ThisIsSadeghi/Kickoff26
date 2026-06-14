package thisissadeghi.kickoff.groups.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import thisissadeghi.kickoff.common.Either
import thisissadeghi.kickoff.common.UiState
import thisissadeghi.kickoff.common.setState
import thisissadeghi.kickoff.groups.data.repository.GroupsRepository

class GroupsViewModel(
    private val repository: GroupsRepository,
) : ViewModel() {
    private val _uiModel = MutableStateFlow(GroupsUiModel())
    val uiModel: StateFlow<GroupsUiModel> = _uiModel.asStateFlow()

    init {
        loadGroups()
    }

    private fun loadGroups() {
        viewModelScope.launch {
            _uiModel.setState { copy(dataState = UiState.Loading) }
            when (val result = repository.getGroups(selectedGroup = _uiModel.value.selectedGroup)) {
                is Either.Success -> _uiModel.setState { copy(dataState = UiState.Success(result.data)) }
                is Either.Failure -> _uiModel.setState { copy(dataState = UiState.Failed(result.error)) }
            }
        }
    }

    fun retry() = loadGroups()

    fun onGroupSelected(group: String) {
        _uiModel.setState { copy(selectedGroup = group) }
        loadGroups()
    }
}
