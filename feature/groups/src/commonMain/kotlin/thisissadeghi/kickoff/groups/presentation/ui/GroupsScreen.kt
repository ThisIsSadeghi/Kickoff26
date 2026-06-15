package thisissadeghi.kickoff.groups.presentation.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kickoff26.feature.groups.generated.resources.Res
import kickoff26.feature.groups.generated.resources.error_message
import kickoff26.feature.groups.generated.resources.error_title
import kotlinx.collections.immutable.persistentListOf
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import thisissadeghi.kickoff.common.ErrorModel
import thisissadeghi.kickoff.common.UiState
import thisissadeghi.kickoff.designsystem.XScreen
import thisissadeghi.kickoff.designsystem.XTheme
import thisissadeghi.kickoff.designsystem.app.AppErrorState
import thisissadeghi.kickoff.designsystem.app.AppLoadingState
import thisissadeghi.kickoff.groups.data.model.FixtureDto
import thisissadeghi.kickoff.groups.data.model.FixtureStatus
import thisissadeghi.kickoff.groups.data.model.GroupsDto
import thisissadeghi.kickoff.groups.data.model.StandingRowDto
import thisissadeghi.kickoff.groups.data.model.TeamDto
import thisissadeghi.kickoff.groups.presentation.GroupsUiModel
import thisissadeghi.kickoff.groups.presentation.GroupsViewModel
import thisissadeghi.kickoff.groups.presentation.ui.components.GroupsContent
import thisissadeghi.kickoff.groups.presentation.ui.components.GroupsTopBar

@Composable
fun GroupsScreen(viewModel: GroupsViewModel = koinViewModel()) {
    val uiModel by viewModel.uiModel.collectAsStateWithLifecycle()
    GroupsScreenRoot(
        uiModel = uiModel,
        onGroupSelected = viewModel::onGroupSelected,
        onFixtureClick = {},
        onRetry = viewModel::retry,
    )
}

@Composable
fun GroupsScreenRoot(
    uiModel: GroupsUiModel,
    onGroupSelected: (String) -> Unit,
    onFixtureClick: (String) -> Unit,
    onRetry: () -> Unit,
) {
    XScreen(topBar = { GroupsTopBar() }) {
        when (val state = uiModel.dataState) {
            is UiState.Uninitialized, is UiState.Loading -> AppLoadingState()
            is UiState.Failed ->
                AppErrorState(
                    title = stringResource(Res.string.error_title),
                    message = stringResource(Res.string.error_message),
                    onRetry = onRetry,
                )
            is UiState.Success ->
                GroupsContent(
                    data = state.value,
                    selectedGroup = uiModel.selectedGroup,
                    onGroupSelected = onGroupSelected,
                    onFixtureClick = onFixtureClick,
                )
        }
    }
}

private val previewMexico = TeamDto(code = "MEX", nameEn = "Mexico", flagUrl = "")
private val previewBrazil = TeamDto(code = "BRA", nameEn = "Brazil", flagUrl = "")
private val previewCroatia = TeamDto(code = "CRO", nameEn = "Croatia", flagUrl = "")
private val previewGhana = TeamDto(code = "GHA", nameEn = "Ghana", flagUrl = "")

private val previewGroupsDto =
    GroupsDto(
        groups = persistentListOf("A", "B", "C", "D", "E", "F", "G", "H"),
        standings =
            persistentListOf(
                StandingRowDto(
                    rank = 1,
                    team = previewMexico,
                    played = 2,
                    won = 2,
                    drawn = 0,
                    lost = 0,
                    goalsFor = 5,
                    goalsAgainst = 2,
                    goalDifference = 3,
                    points = 6,
                ),
                StandingRowDto(
                    rank = 2,
                    team = previewBrazil,
                    played = 2,
                    won = 1,
                    drawn = 1,
                    lost = 0,
                    goalsFor = 4,
                    goalsAgainst = 2,
                    goalDifference = 2,
                    points = 4,
                ),
                StandingRowDto(
                    rank = 3,
                    team = previewCroatia,
                    played = 2,
                    won = 0,
                    drawn = 1,
                    lost = 1,
                    goalsFor = 2,
                    goalsAgainst = 3,
                    goalDifference = -1,
                    points = 1,
                ),
                StandingRowDto(
                    rank = 4,
                    team = previewGhana,
                    played = 2,
                    won = 0,
                    drawn = 0,
                    lost = 2,
                    goalsFor = 1,
                    goalsAgainst = 7,
                    goalDifference = -6,
                    points = 0,
                ),
            ),
        fixtures =
            persistentListOf(
                FixtureDto(
                    id = "fixture-1",
                    homeTeam = previewCroatia,
                    awayTeam = previewGhana,
                    homeScore = 1,
                    awayScore = 1,
                    status = FixtureStatus.LIVE,
                    liveMinuteLabel = "54",
                ),
                FixtureDto(
                    id = "fixture-2",
                    homeTeam = previewMexico,
                    awayTeam = previewBrazil,
                    homeScore = 2,
                    awayScore = 1,
                    status = FixtureStatus.FINISHED,
                ),
                FixtureDto(
                    id = "fixture-3",
                    homeTeam = previewGhana,
                    awayTeam = previewMexico,
                    status = FixtureStatus.UPCOMING,
                    dateLabel = "June 24",
                    kickoffTimeLabel = "18:00",
                ),
            ),
    )

@Preview
@Composable
private fun GroupsScreenRootLoadingPreview() {
    XTheme {
        GroupsScreenRoot(
            uiModel = GroupsUiModel(dataState = UiState.Loading),
            onGroupSelected = {},
            onFixtureClick = {},
            onRetry = {},
        )
    }
}

@Preview
@Composable
private fun GroupsScreenRootSuccessPreview() {
    XTheme {
        GroupsScreenRoot(
            uiModel = GroupsUiModel(dataState = UiState.Success(previewGroupsDto)),
            onGroupSelected = {},
            onFixtureClick = {},
            onRetry = {},
        )
    }
}

@Preview
@Composable
private fun GroupsScreenRootFailedPreview() {
    XTheme {
        GroupsScreenRoot(
            uiModel = GroupsUiModel(dataState = UiState.Failed(ErrorModel.Message("Network error"))),
            onGroupSelected = {},
            onFixtureClick = {},
            onRetry = {},
        )
    }
}
