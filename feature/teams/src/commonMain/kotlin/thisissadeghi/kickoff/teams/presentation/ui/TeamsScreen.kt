package thisissadeghi.kickoff.teams.presentation.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kickoff26.feature.teams.generated.resources.Res
import kickoff26.feature.teams.generated.resources.empty_teams_subtitle
import kickoff26.feature.teams.generated.resources.empty_teams_title
import kickoff26.feature.teams.generated.resources.error_message
import kickoff26.feature.teams.generated.resources.error_title
import kotlinx.collections.immutable.persistentListOf
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import thisissadeghi.kickoff.common.ErrorModel
import thisissadeghi.kickoff.common.UiState
import thisissadeghi.kickoff.designsystem.DesignSystemResources
import thisissadeghi.kickoff.designsystem.XIcon
import thisissadeghi.kickoff.designsystem.XScreen
import thisissadeghi.kickoff.designsystem.XText
import thisissadeghi.kickoff.designsystem.XTheme
import thisissadeghi.kickoff.designsystem.app.AppErrorState
import thisissadeghi.kickoff.designsystem.app.AppLoadingState
import thisissadeghi.kickoff.teams.data.model.TeamDto
import thisissadeghi.kickoff.teams.data.model.TeamGroupDto
import thisissadeghi.kickoff.teams.data.model.TeamsDto
import thisissadeghi.kickoff.teams.presentation.TeamsUiModel
import thisissadeghi.kickoff.teams.presentation.TeamsViewModel
import thisissadeghi.kickoff.teams.presentation.ui.components.TeamsContent
import thisissadeghi.kickoff.teams.presentation.ui.components.TeamsTopBar

@Composable
fun TeamsScreen(viewModel: TeamsViewModel = koinViewModel()) {
    val uiModel by viewModel.uiModel.collectAsStateWithLifecycle()
    TeamsScreenRoot(
        uiModel = uiModel,
        onFilterSelected = viewModel::onFilterSelected,
        onFavoritesToggle = viewModel::onFavoritesToggle,
        onFavoriteToggle = viewModel::onFavoriteToggle,
        onRetry = viewModel::retry,
    )
}

@Composable
fun TeamsScreenRoot(
    uiModel: TeamsUiModel,
    onFilterSelected: (String) -> Unit,
    onFavoritesToggle: () -> Unit,
    onFavoriteToggle: (String) -> Unit,
    onRetry: () -> Unit,
    onSearchClick: () -> Unit = {},
) {
    XScreen(
        topBar = {
            TeamsTopBar(
                favoritesOnly = uiModel.favoritesOnly,
                onSearchClick = onSearchClick,
                onFavoritesToggle = onFavoritesToggle,
            )
        },
    ) {
        when (val state = uiModel.dataState) {
            is UiState.Uninitialized, is UiState.Loading -> AppLoadingState()
            is UiState.Failed ->
                AppErrorState(
                    title = stringResource(Res.string.error_title),
                    message = stringResource(Res.string.error_message),
                    onRetry = onRetry,
                )
            is UiState.Success -> {
                val data = state.value
                if (uiModel.favoritesOnly && data.groups.flatMap { it.teams }.none { it.isFavorite }) {
                    EmptyContent()
                } else {
                    TeamsContent(
                        data = data,
                        selectedFilter = uiModel.selectedFilter,
                        favoritesOnly = uiModel.favoritesOnly,
                        onFilterSelected = onFilterSelected,
                        onFavoriteToggle = onFavoriteToggle,
                    )
                }
            }
        }
    }
}

@Composable
private fun EmptyContent(modifier: Modifier = Modifier) {
    Column(
        modifier =
            modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        XIcon(
            painter = painterResource(DesignSystemResources.drawable.star),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.4f),
            modifier = Modifier.size(60.dp),
        )
        XText(
            text = stringResource(Res.string.empty_teams_title),
            style = MaterialTheme.typography.titleMedium.copy(fontSize = 18.sp, fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(top = 16.dp),
        )
        XText(
            text = stringResource(Res.string.empty_teams_subtitle),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.4f),
            modifier = Modifier.padding(top = 8.dp),
            textAlign = TextAlign.Center,
        )
    }
}

private val previewTeamsDto =
    TeamsDto(
        groups =
            persistentListOf(
                TeamGroupDto(
                    letter = "A",
                    teams =
                        persistentListOf(
                            TeamDto(code = "CAN", name = "Canada", flagUrl = "", isFavorite = true),
                            TeamDto(code = "USA", name = "United States", flagUrl = "", isFavorite = false),
                        ),
                ),
                TeamGroupDto(
                    letter = "B",
                    teams =
                        persistentListOf(
                            TeamDto(code = "ENG", name = "England", flagUrl = "", isFavorite = false),
                            TeamDto(code = "MEX", name = "Mexico", flagUrl = "", isFavorite = false),
                        ),
                ),
            ),
    )

@Preview
@Composable
private fun TeamsScreenRootLoadingPreview() {
    XTheme {
        TeamsScreenRoot(
            uiModel = TeamsUiModel(dataState = UiState.Loading),
            onFilterSelected = {},
            onFavoritesToggle = {},
            onFavoriteToggle = {},
            onRetry = {},
        )
    }
}

@Preview
@Composable
private fun TeamsScreenRootSuccessPreview() {
    XTheme {
        TeamsScreenRoot(
            uiModel = TeamsUiModel(dataState = UiState.Success(previewTeamsDto)),
            onFilterSelected = {},
            onFavoritesToggle = {},
            onFavoriteToggle = {},
            onRetry = {},
        )
    }
}

@Preview
@Composable
private fun TeamsScreenRootFailedPreview() {
    XTheme {
        TeamsScreenRoot(
            uiModel = TeamsUiModel(dataState = UiState.Failed(ErrorModel.Message("Network error"))),
            onFilterSelected = {},
            onFavoritesToggle = {},
            onFavoriteToggle = {},
            onRetry = {},
        )
    }
}

@Preview
@Composable
private fun TeamsScreenRootEmptyPreview() {
    XTheme {
        TeamsScreenRoot(
            uiModel =
                TeamsUiModel(
                    favoritesOnly = true,
                    dataState =
                        UiState.Success(
                            TeamsDto(
                                groups =
                                    persistentListOf(
                                        TeamGroupDto(
                                            letter = "A",
                                            teams =
                                                persistentListOf(
                                                    TeamDto(code = "CAN", name = "Canada", flagUrl = "", isFavorite = false),
                                                ),
                                        ),
                                    ),
                            ),
                        ),
                ),
            onFilterSelected = {},
            onFavoritesToggle = {},
            onFavoriteToggle = {},
            onRetry = {},
        )
    }
}
