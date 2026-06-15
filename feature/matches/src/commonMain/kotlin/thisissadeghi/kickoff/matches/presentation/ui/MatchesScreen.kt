package thisissadeghi.kickoff.matches.presentation.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kickoff26.feature.matches.generated.resources.Res
import kickoff26.feature.matches.generated.resources.error_message
import kickoff26.feature.matches.generated.resources.error_title
import kotlinx.collections.immutable.persistentListOf
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import thisissadeghi.kickoff.common.ErrorModel
import thisissadeghi.kickoff.common.UiState
import thisissadeghi.kickoff.designsystem.XScreen
import thisissadeghi.kickoff.designsystem.XTheme
import thisissadeghi.kickoff.designsystem.app.AppErrorState
import thisissadeghi.kickoff.designsystem.app.AppLoadingState
import thisissadeghi.kickoff.matches.data.model.KnockoutFinalDto
import thisissadeghi.kickoff.matches.data.model.MatchDateSectionDto
import thisissadeghi.kickoff.matches.data.model.MatchDto
import thisissadeghi.kickoff.matches.data.model.MatchStatus
import thisissadeghi.kickoff.matches.data.model.MatchesDto
import thisissadeghi.kickoff.matches.data.model.MatchesTab
import thisissadeghi.kickoff.matches.data.model.TeamDto
import thisissadeghi.kickoff.matches.presentation.MatchesUiModel
import thisissadeghi.kickoff.matches.presentation.MatchesViewModel
import thisissadeghi.kickoff.matches.presentation.ui.components.GroupStageContent
import thisissadeghi.kickoff.matches.presentation.ui.components.KnockoutContent
import thisissadeghi.kickoff.matches.presentation.ui.components.MatchesTopBar
import thisissadeghi.kickoff.matches.presentation.ui.components.SegmentedControl

@Composable
fun MatchesScreen(viewModel: MatchesViewModel = koinViewModel()) {
    val uiModel by viewModel.uiModel.collectAsStateWithLifecycle()
    MatchesScreenRoot(
        uiModel = uiModel,
        onTabSelected = viewModel::onTabSelected,
        onMatchdaySelected = viewModel::onMatchdaySelected,
        onGroupSelected = viewModel::onGroupSelected,
        onMatchClick = {},
        onRetry = viewModel::retry,
    )
}

@Composable
fun MatchesScreenRoot(
    uiModel: MatchesUiModel,
    onTabSelected: (MatchesTab) -> Unit,
    onMatchdaySelected: (Int) -> Unit,
    onGroupSelected: (String) -> Unit,
    onMatchClick: (String) -> Unit,
    onRetry: () -> Unit,
) {
    XScreen(
        topBar = { MatchesTopBar() },
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            SegmentedControl(selected = uiModel.selectedTab, onSelect = onTabSelected)
            when (val state = uiModel.dataState) {
                is UiState.Uninitialized, is UiState.Loading -> AppLoadingState()
                is UiState.Failed ->
                    AppErrorState(
                        title = stringResource(Res.string.error_title),
                        message = stringResource(Res.string.error_message),
                        onRetry = onRetry,
                    )
                is UiState.Success ->
                    when (uiModel.selectedTab) {
                        MatchesTab.GROUP_STAGE ->
                            GroupStageContent(
                                data = state.value,
                                selectedMatchday = uiModel.selectedMatchday,
                                selectedGroup = uiModel.selectedGroup,
                                onMatchdaySelected = onMatchdaySelected,
                                onGroupSelected = onGroupSelected,
                                onMatchClick = onMatchClick,
                            )
                        MatchesTab.KNOCKOUT ->
                            KnockoutContent(rounds = state.value.knockoutRounds, final = state.value.final)
                    }
            }
        }
    }
}

private val previewMexico = TeamDto(code = "MEX", nameEn = "Mexico", flagUrl = "")
private val previewPoland = TeamDto(code = "POL", nameEn = "Poland", flagUrl = "")

private val previewMatchesDto =
    MatchesDto(
        matchdays = persistentListOf(1, 2, 3),
        groups = persistentListOf("A", "B", "C", "D"),
        dateSections =
            persistentListOf(
                MatchDateSectionDto(
                    dateLabel = "June 14, 2026",
                    matches =
                        persistentListOf(
                            MatchDto(
                                id = "match-1",
                                group = "A",
                                homeTeam = previewMexico,
                                awayTeam = previewPoland,
                                homeScore = null,
                                awayScore = null,
                                status = MatchStatus.UPCOMING,
                                kickoffTimeLabel = "13:00",
                                liveMinuteLabel = null,
                                stadiumName = "Estadio Azteca",
                                stadiumLocation = "Mexico City",
                            ),
                        ),
                ),
            ),
        knockoutRounds = persistentListOf(),
        final = KnockoutFinalDto(dateLabel = "July 19, 2026", stadiumName = "MetLife Stadium", stadiumLocation = "New York/New Jersey"),
    )

@Preview
@Composable
private fun MatchesScreenRootLoadingPreview() {
    XTheme {
        MatchesScreenRoot(
            uiModel = MatchesUiModel(dataState = UiState.Loading),
            onTabSelected = {},
            onMatchdaySelected = {},
            onGroupSelected = {},
            onMatchClick = {},
            onRetry = {},
        )
    }
}

@Preview
@Composable
private fun MatchesScreenRootSuccessPreview() {
    XTheme {
        MatchesScreenRoot(
            uiModel = MatchesUiModel(dataState = UiState.Success(previewMatchesDto)),
            onTabSelected = {},
            onMatchdaySelected = {},
            onGroupSelected = {},
            onMatchClick = {},
            onRetry = {},
        )
    }
}

@Preview
@Composable
private fun MatchesScreenRootFailedPreview() {
    XTheme {
        MatchesScreenRoot(
            uiModel = MatchesUiModel(dataState = UiState.Failed(ErrorModel.Message("Network error"))),
            onTabSelected = {},
            onMatchdaySelected = {},
            onGroupSelected = {},
            onMatchClick = {},
            onRetry = {},
        )
    }
}
