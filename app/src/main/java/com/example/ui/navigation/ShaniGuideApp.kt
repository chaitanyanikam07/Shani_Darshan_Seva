package com.example.ui.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Hotel
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.TempleHindu
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Hotel
import androidx.compose.material.icons.outlined.Map
import androidx.compose.material.icons.outlined.TempleHindu
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.data.AppStrings
import com.example.model.AppLanguage
import com.example.ui.screens.AartiScheduleScreen
import com.example.ui.screens.DarshanAndAartiHubScreen
import com.example.ui.screens.DarshanCrowdScreen
import com.example.ui.screens.DevoteeGuideScreen
import com.example.ui.screens.ExploreHubScreen
import com.example.ui.screens.FoodBhojanalayScreen
import com.example.ui.screens.HistoryStoryScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.HotelsScreen
import com.example.ui.screens.InteractiveMapScreen
import com.example.ui.screens.PhotoGalleryScreen
import com.example.ui.screens.StayAndFoodHubScreen
import com.example.ui.screens.WeatherScreen
import com.example.ui.theme.BrightGold
import com.example.ui.theme.GoldMutedSurface
import com.example.ui.theme.ObsidianSurface
import com.example.ui.theme.ObsidianVoid
import com.example.ui.theme.SoftParchment
import com.example.viewmodel.ShaniGuideViewModel

object ShaniRoutes {
    const val HOME = "home"
    const val DARSHAN_HUB = "darshan_hub"
    const val MAP = "map"
    const val STAY_FOOD_HUB = "stay_food_hub"
    const val EXPLORE_HUB = "explore_hub"

    // Direct detail routes
    const val DARSHAN = "darshan"
    const val AARTI = "aarti"
    const val HOTELS = "hotels"
    const val FOOD = "food"
    const val HISTORY = "history"
    const val WEATHER = "weather"
    const val GALLERY = "gallery"
    const val GUIDE = "guide"
}

private data class TopLevelNavItem(
    val route: String,
    val label: (AppLanguage) -> String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val matchRoutes: Set<String>
)

private val topLevelNavItems = listOf(
    TopLevelNavItem(
        route = ShaniRoutes.HOME,
        label = { AppStrings.navHome.get(it) },
        selectedIcon = Icons.Filled.Home,
        unselectedIcon = Icons.Outlined.Home,
        matchRoutes = setOf(ShaniRoutes.HOME)
    ),
    TopLevelNavItem(
        route = ShaniRoutes.DARSHAN_HUB,
        label = { AppStrings.navDarshan.get(it) },
        selectedIcon = Icons.Filled.TempleHindu,
        unselectedIcon = Icons.Outlined.TempleHindu,
        matchRoutes = setOf(ShaniRoutes.DARSHAN_HUB, ShaniRoutes.DARSHAN, ShaniRoutes.AARTI)
    ),
    TopLevelNavItem(
        route = ShaniRoutes.MAP,
        label = { AppStrings.navMap.get(it) },
        selectedIcon = Icons.Filled.Map,
        unselectedIcon = Icons.Outlined.Map,
        matchRoutes = setOf(ShaniRoutes.MAP)
    ),
    TopLevelNavItem(
        route = ShaniRoutes.STAY_FOOD_HUB,
        label = { AppStrings.navStayFood.get(it) },
        selectedIcon = Icons.Filled.Hotel,
        unselectedIcon = Icons.Outlined.Hotel,
        matchRoutes = setOf(ShaniRoutes.STAY_FOOD_HUB, ShaniRoutes.HOTELS, ShaniRoutes.FOOD)
    ),
    TopLevelNavItem(
        route = ShaniRoutes.EXPLORE_HUB,
        label = { AppStrings.navExplore.get(it) },
        selectedIcon = Icons.Filled.Explore,
        unselectedIcon = Icons.Outlined.Explore,
        matchRoutes = setOf(
            ShaniRoutes.EXPLORE_HUB,
            ShaniRoutes.HISTORY,
            ShaniRoutes.WEATHER,
            ShaniRoutes.GALLERY,
            ShaniRoutes.GUIDE
        )
    )
)

@Composable
fun ShaniGuideApp(
    viewModel: ShaniGuideViewModel,
    navController: NavHostController = rememberNavController()
) {
    val language by viewModel.language.collectAsStateWithLifecycle()
    val clockState by viewModel.clockState.collectAsStateWithLifecycle()
    val crowdState by viewModel.crowdState.collectAsStateWithLifecycle()
    val weatherState by viewModel.weatherState.collectAsStateWithLifecycle()
    val notificationPrefs by viewModel.notificationPrefs.collectAsStateWithLifecycle()
    val userLocation by viewModel.userLocation.collectAsStateWithLifecycle()
    val locationStatusMessage by viewModel.locationStatusMessage.collectAsStateWithLifecycle()

    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: ShaniRoutes.HOME

    fun navigateTopLevel(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianVoid)
    ) {
        val useNavigationRail = maxWidth >= 600.dp

        Scaffold(
            containerColor = ObsidianVoid,
            contentWindowInsets = WindowInsets.safeDrawing,
            bottomBar = {
                if (!useNavigationRail) {
                    NavigationBar(
                        containerColor = ObsidianSurface,
                        tonalElevation = 4.dp
                    ) {
                        topLevelNavItems.forEach { item ->
                            val selected = currentRoute in item.matchRoutes
                            NavigationBarItem(
                                selected = selected,
                                onClick = { navigateTopLevel(item.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                        contentDescription = item.label(language)
                                    )
                                },
                                label = {
                                    Text(
                                        text = item.label(language),
                                        style = MaterialTheme.typography.labelSmall,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = BrightGold,
                                    selectedTextColor = BrightGold,
                                    indicatorColor = GoldMutedSurface,
                                    unselectedIconColor = SoftParchment,
                                    unselectedTextColor = SoftParchment
                                ),
                                modifier = Modifier.testTag("nav_${item.route}")
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useNavigationRail) {
                    NavigationRail(
                        containerColor = ObsidianSurface,
                        modifier = Modifier.statusBarsPadding()
                    ) {
                        topLevelNavItems.forEach { item ->
                            val selected = currentRoute in item.matchRoutes
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateTopLevel(item.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                        contentDescription = item.label(language)
                                    )
                                },
                                label = {
                                    Text(
                                        text = item.label(language),
                                        style = MaterialTheme.typography.labelSmall,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                },
                                colors = NavigationRailItemDefaults.colors(
                                    selectedIconColor = BrightGold,
                                    selectedTextColor = BrightGold,
                                    indicatorColor = GoldMutedSurface,
                                    unselectedIconColor = SoftParchment,
                                    unselectedTextColor = SoftParchment
                                ),
                                modifier = Modifier.testTag("rail_${item.route}")
                            )
                        }
                    }
                }

                NavHost(
                    navController = navController,
                    startDestination = ShaniRoutes.HOME,
                    modifier = Modifier.weight(1f)
                ) {
                    composable(ShaniRoutes.HOME) {
                        HomeScreen(
                            language = language,
                            clockState = clockState,
                            crowdState = crowdState,
                            weatherState = weatherState,
                            onSelectLanguage = viewModel::setLanguage,
                            onNavigateToDarshan = { navController.navigate(ShaniRoutes.DARSHAN) },
                            onNavigateToAarti = { navController.navigate(ShaniRoutes.AARTI) },
                            onNavigateToHotels = { navController.navigate(ShaniRoutes.HOTELS) },
                            onNavigateToFood = { navController.navigate(ShaniRoutes.FOOD) },
                            onNavigateToMap = { navigateTopLevel(ShaniRoutes.MAP) },
                            onNavigateToHistory = { navController.navigate(ShaniRoutes.HISTORY) },
                            onNavigateToWeather = { navController.navigate(ShaniRoutes.WEATHER) },
                            onNavigateToGallery = { navController.navigate(ShaniRoutes.GALLERY) },
                            onNavigateToGuide = { navController.navigate(ShaniRoutes.GUIDE) }
                        )
                    }

                    composable(ShaniRoutes.DARSHAN_HUB) {
                        DarshanAndAartiHubScreen(
                            initialTab = 0,
                            language = language,
                            clockState = clockState,
                            crowdState = crowdState,
                            notificationPrefs = notificationPrefs,
                            onRefreshCrowd = viewModel::refreshCrowdAssessment,
                            onToggleMorning = viewModel::toggleMorningAartiAlert,
                            onToggleMidday = viewModel::toggleMiddayAartiAlert,
                            onToggleEvening = viewModel::toggleEveningAartiAlert,
                            onToggleSaturdayCrowd = viewModel::toggleSaturdayCrowdAlert,
                            onSendTestAlert = viewModel::sendTestAlertNotification,
                            onSelectLanguage = viewModel::setLanguage
                        )
                    }

                    composable(ShaniRoutes.DARSHAN) {
                        DarshanCrowdScreen(
                            language = language,
                            crowdState = crowdState,
                            onRefreshCrowd = viewModel::refreshCrowdAssessment,
                            onSelectLanguage = viewModel::setLanguage,
                            onNavigateToAarti = { navController.navigate(ShaniRoutes.AARTI) },
                            onBack = { navController.popBackStack() }
                        )
                    }

                    composable(ShaniRoutes.AARTI) {
                        AartiScheduleScreen(
                            language = language,
                            clockState = clockState,
                            notificationPrefs = notificationPrefs,
                            onToggleMorning = viewModel::toggleMorningAartiAlert,
                            onToggleMidday = viewModel::toggleMiddayAartiAlert,
                            onToggleEvening = viewModel::toggleEveningAartiAlert,
                            onToggleSaturdayCrowd = viewModel::toggleSaturdayCrowdAlert,
                            onSendTestAlert = viewModel::sendTestAlertNotification,
                            onSelectLanguage = viewModel::setLanguage,
                            onBack = { navController.popBackStack() }
                        )
                    }

                    composable(ShaniRoutes.MAP) {
                        InteractiveMapScreen(
                            language = language,
                            userLocation = userLocation,
                            locationStatusMessage = locationStatusMessage,
                            onRequestLocation = viewModel::fetchUserLocation,
                            onSelectLanguage = viewModel::setLanguage,
                            onBack = null
                        )
                    }

                    composable(ShaniRoutes.STAY_FOOD_HUB) {
                        StayAndFoodHubScreen(
                            initialTab = 0,
                            language = language,
                            onSelectLanguage = viewModel::setLanguage
                        )
                    }

                    composable(ShaniRoutes.HOTELS) {
                        HotelsScreen(
                            language = language,
                            onSelectLanguage = viewModel::setLanguage,
                            onBack = { navController.popBackStack() }
                        )
                    }

                    composable(ShaniRoutes.FOOD) {
                        FoodBhojanalayScreen(
                            language = language,
                            onSelectLanguage = viewModel::setLanguage,
                            onBack = { navController.popBackStack() }
                        )
                    }

                    composable(ShaniRoutes.EXPLORE_HUB) {
                        ExploreHubScreen(
                            language = language,
                            onSelectLanguage = viewModel::setLanguage,
                            onOpenHistory = { navController.navigate(ShaniRoutes.HISTORY) },
                            onOpenWeather = { navController.navigate(ShaniRoutes.WEATHER) },
                            onOpenGallery = { navController.navigate(ShaniRoutes.GALLERY) },
                            onOpenGuide = { navController.navigate(ShaniRoutes.GUIDE) }
                        )
                    }

                    composable(ShaniRoutes.HISTORY) {
                        HistoryStoryScreen(
                            language = language,
                            onSelectLanguage = viewModel::setLanguage,
                            onBack = { navController.popBackStack() }
                        )
                    }

                    composable(ShaniRoutes.WEATHER) {
                        WeatherScreen(
                            language = language,
                            weatherState = weatherState,
                            onRefresh = viewModel::refreshWeather,
                            onSelectLanguage = viewModel::setLanguage,
                            onBack = { navController.popBackStack() }
                        )
                    }

                    composable(ShaniRoutes.GALLERY) {
                        PhotoGalleryScreen(
                            language = language,
                            onSelectLanguage = viewModel::setLanguage,
                            onBack = { navController.popBackStack() }
                        )
                    }

                    composable(ShaniRoutes.GUIDE) {
                        DevoteeGuideScreen(
                            language = language,
                            onSelectLanguage = viewModel::setLanguage,
                            onBack = { navController.popBackStack() }
                        )
                    }
                }
            }
        }
    }
}
