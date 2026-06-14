package thisissadeghi.kickoff.matches.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import kickoff26.feature.matches.generated.resources.Res
import kickoff26.feature.matches.generated.resources.live_minute_template
import org.jetbrains.compose.resources.stringResource
import thisissadeghi.kickoff.designsystem.XText
import thisissadeghi.kickoff.designsystem.XTheme
import thisissadeghi.kickoff.matches.presentation.ui.motion.rememberLiveBadgePulseAlpha

@Composable
fun LiveBadge(minuteLabel: String?) {
    val alpha = rememberLiveBadgePulseAlpha()
    Row(
        modifier =
            Modifier
                .graphicsLayer { this.alpha = alpha }
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.2f))
                .border(1.dp, MaterialTheme.colorScheme.error.copy(alpha = 0.2f), CircleShape)
                .padding(horizontal = 12.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Box(Modifier.size(6.dp).background(MaterialTheme.colorScheme.error, CircleShape))
        XText(
            text = stringResource(Res.string.live_minute_template, minuteLabel.orEmpty()),
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Black, letterSpacing = 1.sp),
            color = MaterialTheme.colorScheme.error,
        )
    }
}

@Preview
@Composable
private fun LiveBadgePreview() {
    XTheme { LiveBadge(minuteLabel = "67") }
}
