package thisissadeghi.kickoff.teams.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kickoff26.feature.teams.generated.resources.Res
import kickoff26.feature.teams.generated.resources.cd_favorite_star
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import thisissadeghi.kickoff.designsystem.AsyncImage
import thisissadeghi.kickoff.designsystem.DesignSystemResources
import thisissadeghi.kickoff.designsystem.XIcon
import thisissadeghi.kickoff.designsystem.XIconButton
import thisissadeghi.kickoff.designsystem.XText
import thisissadeghi.kickoff.designsystem.XTheme
import thisissadeghi.kickoff.teams.data.model.TeamDto
import thisissadeghi.kickoff.teams.presentation.ui.localizedName

@Composable
fun TeamCard(
    team: TeamDto,
    groupLetter: String,
    onFavoriteToggle: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier =
            modifier
                .clip(RoundedCornerShape(24.dp))
                .background(MaterialTheme.colorScheme.surfaceContainer),
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            AsyncImage(
                url = team.flagUrl,
                loadingResId = DesignSystemResources.drawable.ds_image_placeholder,
                contentDescription = team.localizedName(),
                contentScale = ContentScale.Crop,
                modifier =
                    Modifier
                        .fillMaxWidth()
                        .height(64.dp)
                        .shadow(4.dp, RoundedCornerShape(16.dp))
                        .clip(RoundedCornerShape(16.dp)),
            )
            Spacer(modifier = Modifier.height(12.dp))
            XText(
                text = team.localizedName(),
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurface,
            )
            XText(
                text = team.code,
                style = MaterialTheme.typography.labelMedium.copy(letterSpacing = 1.2.sp),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        Box(
            modifier =
                Modifier
                    .align(Alignment.TopStart)
                    .padding(8.dp)
                    .size(24.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.secondaryContainer),
            contentAlignment = Alignment.Center,
        ) {
            XText(
                text = groupLetter,
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSecondaryContainer,
            )
        }
        XIconButton(
            onClick = { onFavoriteToggle(team.code) },
            modifier = Modifier.align(Alignment.TopEnd),
            colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
        ) {
            XIcon(
                painter =
                    painterResource(
                        if (team.isFavorite) DesignSystemResources.drawable.star_fill else DesignSystemResources.drawable.star,
                    ),
                contentDescription = stringResource(Res.string.cd_favorite_star),
                tint =
                    if (team.isFavorite) {
                        MaterialTheme.colorScheme.secondary
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                    },
                modifier = Modifier.size(18.dp),
            )
        }
    }
}

private val previewFavoritedTeam =
    TeamDto(code = "CAN", nameEn = "Canada", flagUrl = "", isFavorite = true)
private val previewUnfavoritedTeam =
    TeamDto(code = "USA", nameEn = "United States", flagUrl = "", isFavorite = false)

@Preview
@Composable
private fun TeamCardFavoritedPreview() {
    XTheme {
        TeamCard(team = previewFavoritedTeam, groupLetter = "A", onFavoriteToggle = {})
    }
}

@Preview
@Composable
private fun TeamCardUnfavoritedPreview() {
    XTheme {
        TeamCard(team = previewUnfavoritedTeam, groupLetter = "A", onFavoriteToggle = {})
    }
}
