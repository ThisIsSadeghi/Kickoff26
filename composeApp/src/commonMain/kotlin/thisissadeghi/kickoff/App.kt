package thisissadeghi.kickoff

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import kickoff26.composeapp.generated.resources.Res
import kickoff26.composeapp.generated.resources.calendar_today_fill
import kickoff26.composeapp.generated.resources.grid_view
import kickoff26.composeapp.generated.resources.groups
import kickoff26.composeapp.generated.resources.groups_fill
import kickoff26.composeapp.generated.resources.sports_score
import kickoff26.composeapp.generated.resources.sports_score_fill
import kickoff26.composeapp.generated.resources.tab_groups
import kickoff26.composeapp.generated.resources.tab_matches
import kickoff26.composeapp.generated.resources.tab_teams
import kickoff26.composeapp.generated.resources.tab_today
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.koinInject
import thisissadeghi.kickoff.data.repository.theme.AppThemeMode
import thisissadeghi.kickoff.data.repository.theme.ThemeRepository
import thisissadeghi.kickoff.designsystem.DesignSystemResources
import thisissadeghi.kickoff.designsystem.SnackbarController
import thisissadeghi.kickoff.designsystem.Toast
import thisissadeghi.kickoff.designsystem.XNavigationBar
import thisissadeghi.kickoff.designsystem.XNavigationBarItem
import thisissadeghi.kickoff.designsystem.XScaffold
import thisissadeghi.kickoff.designsystem.XTheme
import thisissadeghi.kickoff.designsystem.rememberToastState

@Composable
fun App() {
    ProvideAppLocale {
        AppContent()
    }
}

@Composable
private fun AppContent() {
    val themeRepository = koinInject<ThemeRepository>()
    val themeMode by themeRepository.themeMode.collectAsStateWithLifecycle()
    val darkTheme =
        when (themeMode) {
            AppThemeMode.SYSTEM -> isSystemInDarkTheme()
            AppThemeMode.LIGHT -> false
            AppThemeMode.DARK -> true
        }

    XTheme(darkTheme = darkTheme) {
        val toastState = rememberToastState()
        val snackbarHostState = remember { SnackbarHostState() }
        val navController = rememberNavController()
        var selectedDestination by remember { mutableStateOf(TopLevelDestination.TODAY) }
        val currentBackStackEntry by navController.currentBackStackEntryAsState()

        LaunchedEffect(currentBackStackEntry) {
            val routeName = currentBackStackEntry?.destination?.route
            TopLevelDestination.entries
                .firstOrNull { it.route::class.qualifiedName == routeName }
                ?.let { selectedDestination = it }
        }

        XScaffold(
            snackbarHost = {
                SnackbarHost(
                    hostState = snackbarHostState,
                    modifier = Modifier.windowInsetsPadding(WindowInsets.safeDrawing),
                )
            },
            bottomBar = {
                XNavigationBar(
                    modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp)),
                    containerColor = MaterialTheme.colorScheme.surface,
                    windowInsets = NavigationBarDefaults.windowInsets,
                ) {
                    TopLevelDestination.entries.forEach { destination ->
                        val selected = selectedDestination == destination
                        XNavigationBarItem(
                            selected = selected,
                            onClick = {
                                selectedDestination = destination
                                navController.navigate(destination.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            colors =
                                NavigationBarItemDefaults.colors(
                                    selectedIconColor = MaterialTheme.colorScheme.primary,
                                    selectedTextColor = MaterialTheme.colorScheme.primary,
                                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                                ),
                            icon = {
                                when (destination) {
                                    TopLevelDestination.TODAY ->
                                        Icon(
                                            painter =
                                                if (selected) {
                                                    painterResource(Res.drawable.calendar_today_fill)
                                                } else {
                                                    painterResource(DesignSystemResources.drawable.calendar_today)
                                                },
                                            contentDescription = stringResource(Res.string.tab_today),
                                        )
                                    TopLevelDestination.MATCHES ->
                                        Icon(
                                            painter =
                                                if (selected) {
                                                    painterResource(Res.drawable.sports_score_fill)
                                                } else {
                                                    painterResource(Res.drawable.sports_score)
                                                },
                                            contentDescription = stringResource(Res.string.tab_matches),
                                        )
                                    TopLevelDestination.GROUPS ->
                                        Icon(
                                            painter = painterResource(Res.drawable.grid_view),
                                            contentDescription = stringResource(Res.string.tab_groups),
                                        )
                                    TopLevelDestination.TEAMS ->
                                        Icon(
                                            painter =
                                                if (selected) {
                                                    painterResource(Res.drawable.groups_fill)
                                                } else {
                                                    painterResource(Res.drawable.groups)
                                                },
                                            contentDescription = stringResource(Res.string.tab_teams),
                                        )
                                }
                            },
                            label = {
                                Text(
                                    text =
                                        when (destination) {
                                            TopLevelDestination.TODAY -> stringResource(Res.string.tab_today)
                                            TopLevelDestination.MATCHES -> stringResource(Res.string.tab_matches)
                                            TopLevelDestination.GROUPS -> stringResource(Res.string.tab_groups)
                                            TopLevelDestination.TEAMS -> stringResource(Res.string.tab_teams)
                                        },
                                )
                            },
                        )
                    }
                }
            },
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
        ) { innerPadding ->
            BaseAppNavHost(
                modifier =
                    Modifier
                        .fillMaxSize()
                        .windowInsetsPadding(
                            WindowInsets.safeDrawing.only(WindowInsetsSides.Top + WindowInsetsSides.Horizontal),
                        ).imePadding()
                        .padding(bottom = innerPadding.calculateBottomPadding()),
                navController = navController,
            )

            Toast(state = toastState)

            SnackbarController(snackbarHostState = snackbarHostState)
        }
    }
}
