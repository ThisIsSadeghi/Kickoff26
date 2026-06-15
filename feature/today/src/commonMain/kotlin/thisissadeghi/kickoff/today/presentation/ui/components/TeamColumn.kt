package thisissadeghi.kickoff.today.presentation.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import thisissadeghi.kickoff.designsystem.AsyncImage
import thisissadeghi.kickoff.designsystem.DesignSystemResources
import thisissadeghi.kickoff.designsystem.XText
import thisissadeghi.kickoff.designsystem.XTheme
import thisissadeghi.kickoff.today.data.model.TeamDto
import thisissadeghi.kickoff.today.presentation.ui.localizedName

@Composable
fun TeamColumn(
    team: TeamDto,
    faded: Boolean,
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        AsyncImage(
            url = team.flagUrl,
            loadingResId = DesignSystemResources.drawable.ds_image_placeholder,
            contentDescription = team.localizedName(),
            modifier =
                Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .border(BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant), CircleShape)
                    .alpha(if (faded) 0.8f else 1f),
        )
        XText(
            text = team.code,
            style = MaterialTheme.typography.bodyMedium.copy(fontSize = 14.sp, fontWeight = FontWeight.Black),
        )
    }
}

@Preview
@Composable
private fun TeamColumnPreview() {
    XTheme { TeamColumn(team = TeamDto(code = "MEX", nameEn = "Mexico", flagUrl = ""), faded = false) }
}
