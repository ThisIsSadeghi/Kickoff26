package thisissadeghi.kickoff.matches.presentation.ui

import androidx.compose.runtime.Composable
import thisissadeghi.kickoff.designsystem.locale.LocalAppLocale
import thisissadeghi.kickoff.matches.data.model.TeamDto

@Composable
fun TeamDto.localizedName(): String =
    when (LocalAppLocale.current) {
        "fa" -> nameFa ?: nameEn
        else -> nameEn
    }
