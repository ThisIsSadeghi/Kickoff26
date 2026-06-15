package thisissadeghi.kickoff.today.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kickoff26.feature.today.generated.resources.Res
import kickoff26.feature.today.generated.resources.today_following_subtitle_template
import org.jetbrains.compose.resources.stringResource
import thisissadeghi.kickoff.designsystem.AsyncImage
import thisissadeghi.kickoff.designsystem.DesignSystemResources
import thisissadeghi.kickoff.designsystem.XText
import thisissadeghi.kickoff.designsystem.XTheme
import thisissadeghi.kickoff.today.data.model.FollowingTeamDto
import thisissadeghi.kickoff.today.data.model.TeamDto
import thisissadeghi.kickoff.today.presentation.ui.localizedName

@Composable
fun TeamChip(
    item: FollowingTeamDto,
    onClick: () -> Unit,
) {
    Row(
        modifier =
            Modifier
                .widthIn(min = 160.dp)
                .clip(RoundedCornerShape(24.dp)) // override — see Component Overrides
                .background(MaterialTheme.colorScheme.surface)
                .border(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f), RoundedCornerShape(24.dp))
                .clickable(onClick = onClick)
                .padding(horizontal = 12.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        AsyncImage(
            url = item.team.flagUrl,
            loadingResId = DesignSystemResources.drawable.ds_image_placeholder,
            contentDescription = item.team.localizedName(),
            modifier = Modifier.size(40.dp).clip(CircleShape),
        )
        Column {
            XText(item.team.code, style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Black))
            XText(
                text = stringResource(Res.string.today_following_subtitle_template, item.nextOpponentCode, item.nextMatchDateLabel),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Preview
@Composable
private fun TeamChipPreview() {
    XTheme {
        TeamChip(
            item =
                FollowingTeamDto(
                    team = TeamDto(code = "MEX", nameEn = "Mexico", flagUrl = ""),
                    nextOpponentCode = "KOR",
                    nextMatchDateLabel = "Jun 14",
                ),
            onClick = {},
        )
    }
}
