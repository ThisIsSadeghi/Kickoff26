package thisissadeghi.kickoff.teams.presentation.ui.components

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kickoff26.feature.teams.generated.resources.Res
import kickoff26.feature.teams.generated.resources.group_section_template
import org.jetbrains.compose.resources.stringResource
import thisissadeghi.kickoff.designsystem.XText
import thisissadeghi.kickoff.designsystem.XTheme

@Composable
fun GroupSectionHeader(
    letter: String,
    modifier: Modifier = Modifier,
) {
    XText(
        text = stringResource(Res.string.group_section_template, letter),
        style =
            MaterialTheme.typography.labelSmall.copy(
                fontSize = 12.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = 2.4.sp,
            ),
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = modifier.padding(start = 4.dp),
    )
}

@Preview
@Composable
private fun GroupSectionHeaderPreview() {
    XTheme {
        GroupSectionHeader(letter = "A")
    }
}
