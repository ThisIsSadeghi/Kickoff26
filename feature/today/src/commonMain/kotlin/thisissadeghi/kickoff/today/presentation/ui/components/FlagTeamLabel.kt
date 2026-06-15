package thisissadeghi.kickoff.today.presentation.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
fun FlagTeamLabel(team: TeamDto) {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
        XText(
            text = team.code,
            style = MaterialTheme.typography.labelSmall.copy(fontSize = 12.sp, fontWeight = FontWeight.Black),
        )
        AsyncImage(
            url = team.flagUrl,
            loadingResId = DesignSystemResources.drawable.ds_image_placeholder,
            contentDescription = team.localizedName(),
            modifier = Modifier.size(width = 24.dp, height = 16.dp).clip(RoundedCornerShape(2.dp)),
        )
    }
}

@Preview
@Composable
private fun FlagTeamLabelPreview() {
    XTheme { FlagTeamLabel(team = TeamDto(code = "MEX", nameEn = "Mexico", flagUrl = "")) }
}
