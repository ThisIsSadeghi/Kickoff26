package thisissadeghi.kickoff

import thisissadeghi.kickoff.groups.presentation.navigation.GroupsRoute
import thisissadeghi.kickoff.matches.presentation.navigation.MatchesRoute
import thisissadeghi.kickoff.teams.presentation.navigation.TeamsRoute
import thisissadeghi.kickoff.today.presentation.navigation.TodayRoute

enum class TopLevelDestination(
    val route: Any,
) {
    TODAY(TodayRoute),
    MATCHES(MatchesRoute),
    GROUPS(GroupsRoute),
    TEAMS(TeamsRoute),
}
