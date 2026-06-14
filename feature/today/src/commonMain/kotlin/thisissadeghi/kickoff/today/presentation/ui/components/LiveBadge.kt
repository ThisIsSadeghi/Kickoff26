package thisissadeghi.kickoff.today.presentation.ui.components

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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kickoff26.feature.today.generated.resources.Res
import kickoff26.feature.today.generated.resources.today_live_template
import org.jetbrains.compose.resources.stringResource
import thisissadeghi.kickoff.designsystem.XText
import thisissadeghi.kickoff.designsystem.XTheme
import thisissadeghi.kickoff.today.presentation.ui.motion.livePulseAlpha

@Composable
fun LiveBadge(minuteLabel: String?) {
    val alpha = livePulseAlpha
    Row(
        modifier =
            Modifier
                .clip(CircleShape)
                .background(XTheme.Colors.Danger.copy(alpha = 0.3f))
                .padding(horizontal = 8.dp, vertical = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(Modifier.size(6.dp).clip(CircleShape).background(XTheme.Colors.Danger.copy(alpha = alpha)))
        XText(
            text = stringResource(Res.string.today_live_template, minuteLabel.orEmpty()),
            style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp, fontWeight = FontWeight.Black),
            color = XTheme.Colors.Danger,
        )
    }
}

@Preview
@Composable
private fun LiveBadgePreview() {
    XTheme { LiveBadge(minuteLabel = "45'") }
}
