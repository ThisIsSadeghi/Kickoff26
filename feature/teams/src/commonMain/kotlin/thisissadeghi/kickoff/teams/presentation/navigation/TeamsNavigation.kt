package thisissadeghi.kickoff.teams.presentation.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable
import org.koin.compose.viewmodel.koinViewModel
import thisissadeghi.kickoff.teams.presentation.ui.TeamsScreen

@Serializable
object TeamsRoute

fun NavGraphBuilder.teams() {
    composable<TeamsRoute> {
        TeamsScreen(
            viewModel = koinViewModel(),
        )
    }
}
