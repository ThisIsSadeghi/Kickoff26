package thisissadeghi.kickoff.groups.presentation.ui.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import kickoff26.feature.groups.generated.resources.Res
import kickoff26.feature.groups.generated.resources.fixtures_header
import org.jetbrains.compose.resources.stringResource
import thisissadeghi.kickoff.designsystem.XText
import thisissadeghi.kickoff.designsystem.XTheme

@Composable
fun FixturesSectionHeader(modifier: Modifier = Modifier) {
    XText(
        text = stringResource(Res.string.fixtures_header),
        style = MaterialTheme.typography.titleLarge.copy(fontSize = 20.sp, fontWeight = FontWeight.Bold),
        color = MaterialTheme.colorScheme.onSurface,
        modifier = modifier,
    )
}

@Preview
@Composable
private fun FixturesSectionHeaderPreview() {
    XTheme { FixturesSectionHeader() }
}
