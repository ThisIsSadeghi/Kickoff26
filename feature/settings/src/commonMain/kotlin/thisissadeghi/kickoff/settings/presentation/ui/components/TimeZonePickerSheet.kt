package thisissadeghi.kickoff.settings.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kickoff26.feature.settings.generated.resources.Res
import kickoff26.feature.settings.generated.resources.time_zone_picker_title
import kotlinx.datetime.TimeZone
import org.jetbrains.compose.resources.stringResource
import thisissadeghi.kickoff.data.app.timezone.cityLabel
import thisissadeghi.kickoff.data.app.timezone.offsetLabel
import thisissadeghi.kickoff.designsystem.XModalBottomSheet
import thisissadeghi.kickoff.designsystem.XRadioButton
import thisissadeghi.kickoff.designsystem.XText
import thisissadeghi.kickoff.designsystem.XTheme
import thisissadeghi.kickoff.settings.presentation.ui.CURATED_TIME_ZONES

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TimeZonePickerSheet(
    selectedTimeZoneId: String,
    onTimeZoneSelected: (String) -> Unit,
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
) {
    XModalBottomSheet(onDismissRequest = onDismissRequest, modifier = modifier) {
        XText(
            text = stringResource(Res.string.time_zone_picker_title),
            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.padding(horizontal = 24.dp, vertical = 16.dp),
        )
        LazyColumn(modifier = Modifier.navigationBarsPadding()) {
            items(CURATED_TIME_ZONES) { id ->
                val timeZone = remember(id) { TimeZone.of(id) }
                TimeZoneOptionRow(
                    cityLabel = timeZone.cityLabel(),
                    offsetLabel = timeZone.offsetLabel(),
                    selected = id == selectedTimeZoneId,
                    onClick = { onTimeZoneSelected(id) },
                )
            }
        }
    }
}

@Composable
private fun TimeZoneOptionRow(
    cityLabel: String,
    offsetLabel: String,
    selected: Boolean,
    onClick: () -> Unit,
) {
    Row(
        modifier =
            Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .clickable(onClick = onClick)
                .then(
                    if (selected) {
                        Modifier.background(MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f))
                    } else {
                        Modifier
                    },
                ).padding(horizontal = 24.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column {
            XText(
                text = cityLabel,
                style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurface,
            )
            XText(
                text = offsetLabel,
                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        XRadioButton(
            selected = selected,
            onClick = null,
            colors =
                RadioButtonDefaults.colors(
                    selectedColor = MaterialTheme.colorScheme.primary,
                    unselectedColor = MaterialTheme.colorScheme.outline,
                ),
        )
    }
}

@Preview
@Composable
private fun TimeZoneOptionRowPreview() {
    XTheme {
        Column {
            TimeZoneOptionRow(
                cityLabel = "Tehran",
                offsetLabel = "GMT+3:30",
                selected = true,
                onClick = {},
            )
            TimeZoneOptionRow(
                cityLabel = "London",
                offsetLabel = "GMT+0",
                selected = false,
                onClick = {},
            )
        }
    }
}
