package thisissadeghi.kickoff.teams.presentation.ui

import androidx.compose.runtime.Composable
import thisissadeghi.kickoff.common.locale.LocalAppLocale
import thisissadeghi.kickoff.teams.data.model.TeamDto

@Composable
fun TeamDto.localizedName(): String =
    when (LocalAppLocale.current) {
        "fa" -> nameFa ?: nameEn
        else -> nameEn
    }
