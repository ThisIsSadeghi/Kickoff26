package thisissadeghi.kickoff

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import thisissadeghi.kickoff.designsystem.XNavHost
import thisissadeghi.kickoff.groups.presentation.navigation.GroupsRoute
import thisissadeghi.kickoff.groups.presentation.navigation.groups
import thisissadeghi.kickoff.matches.presentation.navigation.MatchesRoute
import thisissadeghi.kickoff.matches.presentation.navigation.matches
import thisissadeghi.kickoff.settings.presentation.navigation.SettingsRoute
import thisissadeghi.kickoff.settings.presentation.navigation.settings
import thisissadeghi.kickoff.teams.presentation.navigation.TeamsRoute
import thisissadeghi.kickoff.teams.presentation.navigation.teams
import thisissadeghi.kickoff.today.presentation.navigation.TodayRoute
import thisissadeghi.kickoff.today.presentation.navigation.today

/**
 * Main app navigation host.
 */
@Composable
fun BaseAppNavHost(
    modifier: Modifier,
    navController: NavHostController,
) {
    XNavHost(
        modifier = modifier,
        navController = navController,
        startDestination = TodayRoute,
    ) {
        today(
            onSettingsClick = { navController.navigate(SettingsRoute) },
            onMatchesClick = { navController.navigateToTab(MatchesRoute) },
            onGroupsClick = { navController.navigateToTab(GroupsRoute) },
            onTeamsClick = { navController.navigateToTab(TeamsRoute) },
        )
        matches()
        groups()
        teams()
        settings(onBackClick = { navController.popBackStack() })
    }
}

private fun NavHostController.navigateToTab(route: Any) {
    navigate(route) {
        popUpTo(graph.findStartDestination().id) { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}
