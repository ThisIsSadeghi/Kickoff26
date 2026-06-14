package thisissadeghi.kickoff.matches.presentation.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable
import org.koin.compose.viewmodel.koinViewModel
import thisissadeghi.kickoff.matches.presentation.ui.MatchesScreen

@Serializable
object MatchesRoute

fun NavGraphBuilder.matches() {
    composable<MatchesRoute> {
        MatchesScreen(
            viewModel = koinViewModel(),
        )
    }
}
