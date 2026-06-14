package thisissadeghi.kickoff.settings.presentation.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import thisissadeghi.kickoff.common.theme.AppThemeMode
import thisissadeghi.kickoff.designsystem.XTheme
import thisissadeghi.kickoff.settings.data.model.AppLanguage
import thisissadeghi.kickoff.settings.data.model.SettingsDto

@Composable
fun SettingsContent(
    data: SettingsDto,
    onLanguageSelected: (AppLanguage) -> Unit,
    onThemeSelected: (AppThemeMode) -> Unit,
    onTimeZoneClick: () -> Unit,
    onPrivacyPolicyClick: () -> Unit,
    onTermsOfServiceClick: () -> Unit,
    onLicensesClick: () -> Unit,
) {
    Column(
        modifier =
            Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .navigationBarsPadding()
                .padding(horizontal = 16.dp)
                .padding(top = 24.dp, bottom = 96.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp),
    ) {
        LanguageSection(data.language, onLanguageSelected)
        ThemeSection(data.themeMode, onThemeSelected)
        TimeZoneSection(data.timeZoneLabel, onTimeZoneClick)
        AboutSection(data.appVersion)
        SettingsFooter(onPrivacyPolicyClick, onTermsOfServiceClick, onLicensesClick)
    }
}

@Preview
@Composable
private fun SettingsContentPreview() {
    XTheme {
        SettingsContent(
            data =
                SettingsDto(
                    language = AppLanguage.ENGLISH,
                    themeMode = AppThemeMode.SYSTEM,
                    timeZoneLabel = "GMT-5 (New York)",
                    appVersion = "1.0.0",
                ),
            onLanguageSelected = {},
            onThemeSelected = {},
            onTimeZoneClick = {},
            onPrivacyPolicyClick = {},
            onTermsOfServiceClick = {},
            onLicensesClick = {},
        )
    }
}
