package thisissadeghi.kickoff.teams.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kickoff26.feature.teams.generated.resources.Res
import kickoff26.feature.teams.generated.resources.cd_favorites_filter
import kickoff26.feature.teams.generated.resources.star_outline
import kickoff26.feature.teams.generated.resources.teams_title
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import thisissadeghi.kickoff.designsystem.DesignSystemResources
import thisissadeghi.kickoff.designsystem.XIcon
import thisissadeghi.kickoff.designsystem.XIconButton
import thisissadeghi.kickoff.designsystem.XText
import thisissadeghi.kickoff.designsystem.XTheme

@Composable
fun TeamsTopBar(
    favoritesOnly: Boolean,
    onFavoritesToggle: () -> Unit,
) {
    Row(
        modifier =
            Modifier
                .fillMaxWidth()
                .height(64.dp)
                .background(MaterialTheme.colorScheme.background)
                .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp), verticalAlignment = Alignment.CenterVertically) {
            XIcon(
                painter = painterResource(DesignSystemResources.drawable.sports_soccer),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(24.dp),
            )
            XText(
                text = stringResource(Res.string.teams_title),
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.primary,
            )
        }
        XIconButton(
            onClick = onFavoritesToggle,
            colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
        ) {
            XIcon(
                painter =
                    painterResource(
                        if (favoritesOnly) DesignSystemResources.drawable.star_fill else Res.drawable.star_outline,
                    ),
                contentDescription = stringResource(Res.string.cd_favorites_filter),
                tint =
                    if (favoritesOnly) {
                        MaterialTheme.colorScheme.secondary
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    },
            )
        }
    }
}

@Preview
@Composable
private fun TeamsTopBarPreview() {
    XTheme {
        TeamsTopBar(favoritesOnly = false, onFavoritesToggle = {})
    }
}

@Preview
@Composable
private fun TeamsTopBarFavoritesOnlyPreview() {
    XTheme {
        TeamsTopBar(favoritesOnly = true, onFavoritesToggle = {})
    }
}
