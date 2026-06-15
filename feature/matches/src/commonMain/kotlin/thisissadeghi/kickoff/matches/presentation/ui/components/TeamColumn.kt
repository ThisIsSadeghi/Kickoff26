package thisissadeghi.kickoff.matches.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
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
import thisissadeghi.kickoff.designsystem.AsyncImage
import thisissadeghi.kickoff.designsystem.DesignSystemResources
import thisissadeghi.kickoff.designsystem.XText
import thisissadeghi.kickoff.designsystem.XTheme
import thisissadeghi.kickoff.matches.data.model.TeamDto
import thisissadeghi.kickoff.matches.presentation.ui.localizedName

@Composable
fun TeamColumn(
    team: TeamDto,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        AsyncImage(
            url = team.flagUrl,
            loadingResId = DesignSystemResources.drawable.ds_image_placeholder,
            contentDescription = team.localizedName(),
            contentScale = ContentScale.Crop,
            modifier =
                Modifier
                    .size(56.dp)
                    .border(2.dp, MaterialTheme.colorScheme.outlineVariant, CircleShape)
                    .padding(2.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.surfaceVariant),
        )
        XText(
            text = team.code,
            style = MaterialTheme.typography.titleMedium.copy(fontSize = 18.sp, fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.padding(top = 8.dp),
        )
        XText(
            text = team.localizedName().uppercase(),
            style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Preview
@Composable
private fun TeamColumnPreview() {
    XTheme {
        TeamColumn(team = TeamDto(code = "MEX", nameEn = "Mexico", flagUrl = ""))
    }
}
