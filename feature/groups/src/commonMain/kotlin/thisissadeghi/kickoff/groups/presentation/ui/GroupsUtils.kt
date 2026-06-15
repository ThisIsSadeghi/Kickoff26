package thisissadeghi.kickoff.groups.presentation.ui

import androidx.compose.runtime.Composable
import thisissadeghi.kickoff.designsystem.locale.LocalAppLocale
import thisissadeghi.kickoff.groups.data.model.TeamDto

fun formatGoalDifference(value: Int): String = if (value > 0) "+$value" else value.toString()

@Composable
fun TeamDto.localizedName(): String =
    when (LocalAppLocale.current) {
        "fa" -> nameFa ?: nameEn
        else -> nameEn
    }
