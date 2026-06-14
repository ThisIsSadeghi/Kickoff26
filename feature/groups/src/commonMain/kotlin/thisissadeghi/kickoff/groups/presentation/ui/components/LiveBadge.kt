package thisissadeghi.kickoff.groups.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kickoff26.feature.groups.generated.resources.Res
import kickoff26.feature.groups.generated.resources.live_minute_template
import org.jetbrains.compose.resources.stringResource
import thisissadeghi.kickoff.designsystem.XText
import thisissadeghi.kickoff.designsystem.XTheme
import thisissadeghi.kickoff.groups.presentation.ui.motion.rememberLiveBadgePulseAlpha

@Composable
fun LiveBadge(
    minuteLabel: String?,
    modifier: Modifier = Modifier,
) {
    val alpha = rememberLiveBadgePulseAlpha()
    Row(
        modifier =
            modifier
                .graphicsLayer { this.alpha = alpha }
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.error)
                .padding(horizontal = 8.dp, vertical = 2.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(Modifier.size(4.dp).background(MaterialTheme.colorScheme.onError, CircleShape))
        XText(
            text = stringResource(Res.string.live_minute_template, minuteLabel.orEmpty()),
            style = MaterialTheme.typography.labelSmall.copy(fontSize = 8.sp, fontWeight = FontWeight.Black),
            color = MaterialTheme.colorScheme.onError,
        )
    }
}

@Preview
@Composable
private fun LiveBadgePreview() {
    XTheme { LiveBadge(minuteLabel = "54") }
}
