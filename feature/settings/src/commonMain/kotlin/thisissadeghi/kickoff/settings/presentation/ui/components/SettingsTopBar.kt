package thisissadeghi.kickoff.settings.presentation.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import kickoff26.feature.settings.generated.resources.Res
import kickoff26.feature.settings.generated.resources.arrow_back
import kickoff26.feature.settings.generated.resources.cd_back
import kickoff26.feature.settings.generated.resources.settings_title
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import thisissadeghi.kickoff.designsystem.XHorizontalDivider
import thisissadeghi.kickoff.designsystem.XIcon
import thisissadeghi.kickoff.designsystem.XIconButton
import thisissadeghi.kickoff.designsystem.XText
import thisissadeghi.kickoff.designsystem.XTheme
import thisissadeghi.kickoff.designsystem.toolbar.XTopAppBar
import thisissadeghi.kickoff.designsystem.toolbar.XTopAppBarAlignment

@Composable
fun SettingsTopBar(onBackClick: () -> Unit) {
    Column {
        XTopAppBar(
            title = {
                XText(
                    text = stringResource(Res.string.settings_title),
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                    color = MaterialTheme.colorScheme.primary,
                )
            },
            navigationIcon = {
                XIconButton(
                    onClick = onBackClick,
                    colors =
                        ButtonDefaults.buttonColors(
                            containerColor = Color.Transparent,
                            contentColor = MaterialTheme.colorScheme.onBackground,
                        ),
                ) {
                    XIcon(
                        painter = painterResource(Res.drawable.arrow_back),
                        contentDescription = stringResource(Res.string.cd_back),
                    )
                }
            },
            backgroundColor = MaterialTheme.colorScheme.background,
            alignment = XTopAppBarAlignment.Start,
        )
        XHorizontalDivider()
    }
}

@Preview
@Composable
private fun SettingsTopBarPreview() {
    XTheme {
        SettingsTopBar(onBackClick = {})
    }
}
