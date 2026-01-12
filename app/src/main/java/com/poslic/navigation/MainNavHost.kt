package com.poslic.navigation

import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Work
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Work
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.poslic.R
import com.poslic.core.ui.theme.Primary
import com.poslic.features.create_job.presentation.CreateJobScreen
import com.poslic.features.home.presentation.HomeScreen
import com.poslic.features.my_jobs.presentation.MyJobsScreen
import com.poslic.features.profile.presentation.profile.ProfileScreen

/**
 * Bottom navigation items
 */
sealed class BottomNavItem(
    val route: String,
    val titleResId: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
) {
    data object Home : BottomNavItem(
        route = Routes.HOME,
        titleResId = R.string.nav_home,
        selectedIcon = Icons.Filled.Home,
        unselectedIcon = Icons.Outlined.Home
    )

    data object Jobs : BottomNavItem(
        route = Routes.JOBS,
        titleResId = R.string.nav_jobs,
        selectedIcon = Icons.Filled.Work,
        unselectedIcon = Icons.Outlined.Work
    )

    data object Create : BottomNavItem(
        route = Routes.CREATE_JOB,
        titleResId = R.string.nav_create,
        selectedIcon = Icons.Filled.Add,
        unselectedIcon = Icons.Filled.Add
    )

    data object Profile : BottomNavItem(
        route = Routes.PROFILE,
        titleResId = R.string.nav_profile,
        selectedIcon = Icons.Filled.Person,
        unselectedIcon = Icons.Outlined.Person
    )
}

private val bottomNavItems = listOf(
    BottomNavItem.Home,
    BottomNavItem.Jobs,
    BottomNavItem.Create,
    BottomNavItem.Profile
)

/**
 * Main navigation host with bottom navigation bar.
 */
@Composable
fun MainNavHost(
    onNavigateToAuth: () -> Unit,
    onNavigateToJobDetails: (String) -> Unit,
    onNavigateToEditJob: (String) -> Unit = {},
    navController: NavHostController = rememberNavController()
) {
    Scaffold(
        bottomBar = {
            BottomNavigationBar(navController = navController)
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Routes.HOME,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .consumeWindowInsets(innerPadding)
        ) {
            composable(Routes.HOME) {
                HomeScreen()
            }

            composable(Routes.JOBS) {
                MyJobsScreen(
                    onNavigateToJobDetails = onNavigateToJobDetails,
                    onNavigateToCreateJob = {
                        navController.navigate(Routes.CREATE_JOB)
                    },
                    onNavigateToEditJob = onNavigateToEditJob
                )
            }

            composable(Routes.CREATE_JOB) {
                CreateJobScreen(
                    onNavigateBack = {
                        // Navigate to Home tab when back is pressed from Create tab
                        navController.navigate(Routes.HOME) {
                            popUpTo(Routes.HOME) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    onNavigateToJobDetails = onNavigateToJobDetails
                )
            }

            composable(Routes.PROFILE) {
                ProfileScreen(
                    onNavigateToLogin = onNavigateToAuth
                )
            }
        }
    }
}

@Composable
private fun BottomNavigationBar(
    navController: NavHostController
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface
    ) {
        bottomNavItems.forEach { item ->
            val selected = currentDestination?.hierarchy?.any { it.route == item.route } == true

            NavigationBarItem(
                selected = selected,
                onClick = {
                    navController.navigate(item.route) {
                        // Pop up to the start destination of the graph to avoid
                        // building up a large stack of destinations
                        popUpTo(Routes.HOME) {
                            saveState = true
                        }
                        // Avoid multiple copies of the same destination
                        launchSingleTop = true
                        // Restore state when reselecting a previously selected item
                        restoreState = true
                    }
                },
                icon = {
                    Icon(
                        imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                        contentDescription = stringResource(item.titleResId)
                    )
                },
                label = {
                    Text(
                        text = stringResource(item.titleResId),
                        style = MaterialTheme.typography.labelSmall
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Primary,
                    selectedTextColor = Primary,
                    indicatorColor = Primary.copy(alpha = 0.1f)
                )
            )
        }
    }
}
