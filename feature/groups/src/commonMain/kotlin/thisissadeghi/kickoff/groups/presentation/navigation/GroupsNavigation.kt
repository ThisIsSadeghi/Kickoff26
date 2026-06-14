package thisissadeghi.kickoff.groups.presentation.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable
import org.koin.compose.viewmodel.koinViewModel
import thisissadeghi.kickoff.groups.presentation.ui.GroupsScreen

@Serializable
object GroupsRoute

fun NavGraphBuilder.groups() {
    composable<GroupsRoute> {
        GroupsScreen(viewModel = koinViewModel())
    }
}
