package thisissadeghi.kickoff.today.presentation.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable
import org.koin.compose.viewmodel.koinViewModel
import thisissadeghi.kickoff.today.presentation.TodayScreen

@Serializable
object TodayRoute

fun NavGraphBuilder.today(onSettingsClick: () -> Unit) {
    composable<TodayRoute> {
        TodayScreen(
            viewModel = koinViewModel(),
            onSettingsClick = onSettingsClick,
        )
    }
}
