package thisissadeghi.kickoff.settings.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kickoff26.feature.settings.generated.resources.Res
import kickoff26.feature.settings.generated.resources.error_message
import kickoff26.feature.settings.generated.resources.error_title
import org.jetbrains.compose.resources.stringResource
import thisissadeghi.kickoff.common.ErrorModel
import thisissadeghi.kickoff.common.UiState
import thisissadeghi.kickoff.data.repository.theme.AppThemeMode
import thisissadeghi.kickoff.designsystem.XScreen
import thisissadeghi.kickoff.designsystem.XTheme
import thisissadeghi.kickoff.designsystem.app.AppErrorState
import thisissadeghi.kickoff.designsystem.app.AppLoadingState
import thisissadeghi.kickoff.settings.data.model.AppLanguage
import thisissadeghi.kickoff.settings.data.model.SettingsDto
import thisissadeghi.kickoff.settings.presentation.ui.components.SettingsContent
import thisissadeghi.kickoff.settings.presentation.ui.components.SettingsTopBar
import thisissadeghi.kickoff.settings.presentation.ui.components.TimeZonePickerSheet

@Composable
fun SettingsScreen(
    viewModel: SettingsViewModel,
    onBackClick: () -> Unit,
) {
    val uiModel by viewModel.uiModel.collectAsStateWithLifecycle()
    SettingsScreenRoot(
        uiModel = uiModel,
        onBackClick = onBackClick,
        onRetry = viewModel::retry,
        onLanguageSelected = viewModel::onLanguageSelected,
        onThemeSelected = viewModel::onThemeSelected,
        onTimeZoneClick = viewModel::onTimeZoneClick,
        onTimeZoneSelected = viewModel::onTimeZoneSelected,
        onTimeZonePickerDismiss = viewModel::onTimeZonePickerDismiss,
    )
}

@Composable
fun SettingsScreenRoot(
    uiModel: SettingsUiModel,
    onBackClick: () -> Unit,
    onRetry: () -> Unit,
    onLanguageSelected: (AppLanguage) -> Unit,
    onThemeSelected: (AppThemeMode) -> Unit,
    onTimeZoneClick: () -> Unit,
    onTimeZoneSelected: (String) -> Unit,
    onTimeZonePickerDismiss: () -> Unit,
) {
    XScreen(topBar = { SettingsTopBar(onBackClick) }) {
        when (val state = uiModel.dataState) {
            is UiState.Uninitialized, is UiState.Loading -> AppLoadingState()
            is UiState.Failed ->
                AppErrorState(
                    title = stringResource(Res.string.error_title),
                    message = stringResource(Res.string.error_message),
                    onRetry = onRetry,
                )
            is UiState.Success ->
                SettingsContent(
                    data = state.value,
                    onLanguageSelected = onLanguageSelected,
                    onThemeSelected = onThemeSelected,
                    onTimeZoneClick = onTimeZoneClick,
                )
        }
    }
    val dataState = uiModel.dataState
    if (uiModel.isTimeZonePickerOpen && dataState is UiState.Success) {
        TimeZonePickerSheet(
            selectedTimeZoneId = dataState.value.timeZoneId,
            onTimeZoneSelected = onTimeZoneSelected,
            onDismissRequest = onTimeZonePickerDismiss,
        )
    }
}

@Preview
@Composable
private fun SettingsScreenRootLoadingPreview() {
    XTheme {
        SettingsScreenRoot(
            uiModel = SettingsUiModel(dataState = UiState.Loading),
            onBackClick = {},
            onRetry = {},
            onLanguageSelected = {},
            onThemeSelected = {},
            onTimeZoneClick = {},
            onTimeZoneSelected = {},
            onTimeZonePickerDismiss = {},
        )
    }
}

@Preview
@Composable
private fun SettingsScreenRootSuccessPreview() {
    XTheme {
        SettingsScreenRoot(
            uiModel =
                SettingsUiModel(
                    dataState =
                        UiState.Success(
                            SettingsDto(
                                language = AppLanguage.ENGLISH,
                                themeMode = AppThemeMode.SYSTEM,
                                timeZoneId = "America/New_York",
                                timeZoneLabel = "GMT-5 (New York)",
                                appVersion = "1.0.0",
                            ),
                        ),
                ),
            onBackClick = {},
            onRetry = {},
            onLanguageSelected = {},
            onThemeSelected = {},
            onTimeZoneClick = {},
            onTimeZoneSelected = {},
            onTimeZonePickerDismiss = {},
        )
    }
}

@Preview
@Composable
private fun SettingsScreenRootFailedPreview() {
    XTheme {
        SettingsScreenRoot(
            uiModel = SettingsUiModel(dataState = UiState.Failed(ErrorModel.Message("Network error"))),
            onBackClick = {},
            onRetry = {},
            onLanguageSelected = {},
            onThemeSelected = {},
            onTimeZoneClick = {},
            onTimeZoneSelected = {},
            onTimeZonePickerDismiss = {},
        )
    }
}
