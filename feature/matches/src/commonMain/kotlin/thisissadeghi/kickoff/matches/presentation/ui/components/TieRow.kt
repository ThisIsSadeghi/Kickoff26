package thisissadeghi.kickoff.matches.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kickoff26.feature.matches.generated.resources.Res
import kickoff26.feature.matches.generated.resources.knockout_tbd
import org.jetbrains.compose.resources.stringResource
import thisissadeghi.kickoff.designsystem.AsyncImage
import thisissadeghi.kickoff.designsystem.DesignSystemResources
import thisissadeghi.kickoff.designsystem.XText
import thisissadeghi.kickoff.designsystem.XTheme
import thisissadeghi.kickoff.matches.data.model.TeamDto
import thisissadeghi.kickoff.matches.presentation.ui.localizedName

@Composable
fun TieRow(
    team: TeamDto?,
    score: String?,
    isWinner: Boolean,
) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
            if (team != null) {
                AsyncImage(
                    url = team.flagUrl,
                    loadingResId = DesignSystemResources.drawable.ds_image_placeholder,
                    contentDescription = team.localizedName(),
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.size(16.dp).clip(CircleShape),
                )
                XText(
                    text = team.code,
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface,
                )
            } else {
                Box(Modifier.size(16.dp).clip(CircleShape).background(MaterialTheme.colorScheme.surfaceVariant))
                XText(
                    text = stringResource(Res.string.knockout_tbd),
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                    color = MaterialTheme.colorScheme.onSurface,
                )
            }
        }
        score?.let {
            XText(
                text = it,
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Black),
                color = if (isWinner) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface,
            )
        }
    }
}

@Preview
@Composable
private fun TieRowResolvedPreview() {
    XTheme {
        TieRow(team = TeamDto(code = "MEX", nameEn = "Mexico", flagUrl = ""), score = "2", isWinner = true)
    }
}

@Preview
@Composable
private fun TieRowTbdPreview() {
    XTheme { TieRow(team = null, score = null, isWinner = false) }
}
