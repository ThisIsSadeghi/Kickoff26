package thisissadeghi.kickoff.settings.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kickoff26.feature.settings.generated.resources.Res
import kickoff26.feature.settings.generated.resources.section_theme
import kickoff26.feature.settings.generated.resources.theme_dark
import kickoff26.feature.settings.generated.resources.theme_light
import kickoff26.feature.settings.generated.resources.theme_system
import org.jetbrains.compose.resources.stringResource
import thisissadeghi.kickoff.data.repository.theme.AppThemeMode
import thisissadeghi.kickoff.designsystem.XSelectionButton
import thisissadeghi.kickoff.designsystem.XText
import thisissadeghi.kickoff.designsystem.XTheme

@Composable
fun ThemeSection(
    selectedTheme: AppThemeMode,
    onThemeSelected: (AppThemeMode) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(12.dp)) {
        SectionHeader(stringResource(Res.string.section_theme))
        Row(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .background(MaterialTheme.colorScheme.surfaceVariant)
                    .padding(4.dp),
        ) {
            ThemeSegment(
                label = stringResource(Res.string.theme_system),
                selected = selectedTheme == AppThemeMode.SYSTEM,
                onClick = { onThemeSelected(AppThemeMode.SYSTEM) },
                modifier = Modifier.weight(1f).fillMaxHeight(),
            )
            ThemeSegment(
                label = stringResource(Res.string.theme_light),
                selected = selectedTheme == AppThemeMode.LIGHT,
                onClick = { onThemeSelected(AppThemeMode.LIGHT) },
                modifier = Modifier.weight(1f).fillMaxHeight(),
            )
            ThemeSegment(
                label = stringResource(Res.string.theme_dark),
                selected = selectedTheme == AppThemeMode.DARK,
                onClick = { onThemeSelected(AppThemeMode.DARK) },
                modifier = Modifier.weight(1f).fillMaxHeight(),
            )
        }
    }
}

@Composable
private fun ThemeSegment(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    XSelectionButton(
        selected = selected,
        onClick = onClick,
        modifier = modifier.clip(RoundedCornerShape(16.dp)),
    ) {
        XText(
            text = label,
            style =
                MaterialTheme.typography.labelLarge.copy(
                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                ),
            color = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Preview
@Composable
private fun ThemeSectionPreview() {
    XTheme {
        ThemeSection(
            selectedTheme = AppThemeMode.SYSTEM,
            onThemeSelected = {},
        )
    }
}
