package thisissadeghi.kickoff.today.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kickoff26.feature.today.generated.resources.Res
import kickoff26.feature.today.generated.resources.today_error_message
import kickoff26.feature.today.generated.resources.today_error_title
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import thisissadeghi.kickoff.common.ErrorModel
import thisissadeghi.kickoff.common.UiState
import thisissadeghi.kickoff.designsystem.XScreen
import thisissadeghi.kickoff.designsystem.XTheme
import thisissadeghi.kickoff.designsystem.app.AppErrorState
import thisissadeghi.kickoff.designsystem.app.AppLoadingState
import thisissadeghi.kickoff.today.data.model.FollowingTeamDto
import thisissadeghi.kickoff.today.data.model.MatchDto
import thisissadeghi.kickoff.today.data.model.TeamDto
import thisissadeghi.kickoff.today.data.model.TodayDto
import thisissadeghi.kickoff.today.presentation.ui.components.TodayContent
import thisissadeghi.kickoff.today.presentation.ui.components.TodayTopBar

@Composable
fun TodayScreen(
    viewModel: TodayViewModel = koinViewModel(),
    onSettingsClick: () -> Unit,
) {
    val uiModel by viewModel.uiModel.collectAsStateWithLifecycle()
    TodayScreenRoot(
        uiModel = uiModel,
        onLanguageToggle = viewModel::onLanguageToggle,
        onRetry = viewModel::retry,
        onSettingsClick = onSettingsClick,
    )
}

@Composable
fun TodayScreenRoot(
    uiModel: TodayUiModel,
    onLanguageToggle: () -> Unit,
    onRetry: () -> Unit,
    onSettingsClick: () -> Unit,
) {
    XScreen(
        topBar = {
            TodayTopBar(
                language = uiModel.language,
                onLanguageToggle = onLanguageToggle,
                onSettingsClick = onSettingsClick,
            )
        },
    ) {
        when (val state = uiModel.dataState) {
            is UiState.Uninitialized, is UiState.Loading -> AppLoadingState()
            is UiState.Success ->
                TodayContent(
                    todayDto = state.value,
                    onMatchClick = {},
                    onTeamClick = {},
                    onViewAllMatches = {},
                    onViewAllUpcoming = {},
                    onMatchesClick = {},
                    onGroupsClick = {},
                    onTeamsClick = {},
                    onBracketClick = {},
                )
            is UiState.Failed ->
                AppErrorState(
                    title = stringResource(Res.string.today_error_title),
                    message = stringResource(Res.string.today_error_message),
                    onRetry = onRetry,
                )
        }
    }
}

@Preview
@Composable
private fun TodayScreenRootLoadingPreview() {
    XTheme {
        TodayScreenRoot(
            uiModel = TodayUiModel(dataState = UiState.Loading),
            onLanguageToggle = {},
            onRetry = {},
            onSettingsClick = {},
        )
    }
}

@Preview
@Composable
private fun TodayScreenRootSuccessPreview() {
    val mexico = TeamDto(code = "MEX", name = "Mexico", flagUrl = "")
    val poland = TeamDto(code = "POL", name = "Poland", flagUrl = "")
    val match =
        MatchDto(
            group = "A",
            homeTeam = mexico,
            awayTeam = poland,
            homeScore = null,
            awayScore = null,
            kickoffTime = "13:00",
            isLive = false,
            liveMinuteLabel = null,
            stadiumName = "Estadio Azteca",
            stadiumLocation = "Mexico City",
            matchDateLabel = "Today",
        )
    XTheme {
        TodayScreenRoot(
            uiModel =
                TodayUiModel(
                    dataState =
                        UiState.Success(
                            TodayDto(
                                matches = listOf(match),
                                followingTeams =
                                    listOf(
                                        FollowingTeamDto(team = mexico, nextOpponentCode = "KOR", nextMatchDateLabel = "Jun 14"),
                                    ),
                                upcomingMatches = listOf(match.copy(matchDateLabel = "Tomorrow")),
                            ),
                        ),
                ),
            onLanguageToggle = {},
            onRetry = {},
            onSettingsClick = {},
        )
    }
}

@Preview
@Composable
private fun TodayScreenRootFailedPreview() {
    XTheme {
        TodayScreenRoot(
            uiModel = TodayUiModel(dataState = UiState.Failed(ErrorModel.Message("Network error"))),
            onLanguageToggle = {},
            onRetry = {},
            onSettingsClick = {},
        )
    }
}
