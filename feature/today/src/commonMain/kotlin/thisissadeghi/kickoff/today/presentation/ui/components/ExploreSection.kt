package thisissadeghi.kickoff.today.presentation.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kickoff26.feature.today.generated.resources.Res
import kickoff26.feature.today.generated.resources.account_tree
import kickoff26.feature.today.generated.resources.today_explore_title
import kickoff26.feature.today.generated.resources.today_quicklink_bracket
import kickoff26.feature.today.generated.resources.today_quicklink_groups
import kickoff26.feature.today.generated.resources.today_quicklink_matches
import kickoff26.feature.today.generated.resources.today_quicklink_teams
import org.jetbrains.compose.resources.stringResource
import thisissadeghi.kickoff.designsystem.DesignSystemResources
import thisissadeghi.kickoff.designsystem.XText
import thisissadeghi.kickoff.designsystem.XTheme

@Composable
fun ExploreSection(
    onMatchesClick: () -> Unit,
    onGroupsClick: () -> Unit,
    onTeamsClick: () -> Unit,
    onBracketClick: () -> Unit,
) {
    Column(modifier = Modifier.padding(horizontal = 16.dp).padding(bottom = 32.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        XText(
            text = stringResource(Res.string.today_explore_title),
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
        )
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.heightIn(max = 200.dp),
        ) {
            item {
                QuickLinkCard(
                    DesignSystemResources.drawable.sports_soccer,
                    stringResource(Res.string.today_quicklink_matches),
                    onMatchesClick,
                )
            }
            item {
                QuickLinkCard(
                    DesignSystemResources.drawable.grid_view,
                    stringResource(Res.string.today_quicklink_groups),
                    onGroupsClick,
                )
            }
            item { QuickLinkCard(DesignSystemResources.drawable.groups, stringResource(Res.string.today_quicklink_teams), onTeamsClick) }
            item { QuickLinkCard(Res.drawable.account_tree, stringResource(Res.string.today_quicklink_bracket), onBracketClick) }
        }
    }
}

@Preview
@Composable
private fun ExploreSectionPreview() {
    XTheme {
        ExploreSection(
            onMatchesClick = {},
            onGroupsClick = {},
            onTeamsClick = {},
            onBracketClick = {},
        )
    }
}
