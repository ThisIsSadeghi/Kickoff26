package thisissadeghi.kickoff.settings.presentation.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable
import org.koin.compose.viewmodel.koinViewModel
import thisissadeghi.kickoff.settings.presentation.SettingsScreen

@Serializable
object SettingsRoute

fun NavGraphBuilder.settings(onBackClick: () -> Unit) {
    composable<SettingsRoute> {
        SettingsScreen(
            viewModel = koinViewModel(),
            onBackClick = onBackClick,
        )
    }
}
