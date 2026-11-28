package com.example

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.PoseCatalog
import com.example.model.CategoryId
import com.example.model.GenderFilter
import com.example.model.SubFilter
import com.example.ui.screens.CategoryScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.PoseDetailScreen
import com.example.ui.screens.SavedScreen
import com.example.ui.screens.SearchScreen
import com.example.ui.theme.ShutterPoseTheme
import com.example.viewmodel.ShutterPoseViewModel
import kotlinx.coroutines.launch

object ShutterRoutes {
    const val HOME = "home"
    const val SEARCH = "search"
    const val SAVED = "saved"
    const val CATEGORY = "category/{categoryId}"
    const val POSE_DETAIL = "pose/{poseId}"

    fun categoryRoute(categoryId: CategoryId): String = "category/${categoryId.routeKey}"
    fun poseDetailRoute(poseId: String): String = "pose/$poseId"
}

private data class TopNavItem(
    val route: String,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

private val TopNavItems = listOf(
    TopNavItem(
        route = ShutterRoutes.HOME,
        labelRes = R.string.nav_home,
        selectedIcon = Icons.Rounded.Explore,
        unselectedIcon = Icons.Outlined.Explore,
        testTag = "nav_tab_home"
    ),
    TopNavItem(
        route = ShutterRoutes.SEARCH,
        labelRes = R.string.nav_search,
        selectedIcon = Icons.Rounded.Search,
        unselectedIcon = Icons.Outlined.Search,
        testTag = "nav_tab_search"
    ),
    TopNavItem(
        route = ShutterRoutes.SAVED,
        labelRes = R.string.nav_saved,
        selectedIcon = Icons.Rounded.Favorite,
        unselectedIcon = Icons.Outlined.FavoriteBorder,
        testTag = "nav_tab_saved"
    )
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT)
        )
        setContent {
            val viewModel: ShutterPoseViewModel = viewModel()
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()

            LaunchedEffect(uiState.isDarkTheme) {
                if (uiState.isDarkTheme) {
                    enableEdgeToEdge(
                        statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
                        navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT)
                    )
                } else {
                    enableEdgeToEdge(
                        statusBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT),
                        navigationBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
                    )
                }
            }

            ShutterPoseTheme(darkTheme = uiState.isDarkTheme) {
                ShutterPoseApp(viewModel = viewModel)
            }
        }
    }
}

@Composable
fun ShutterPoseApp(viewModel: ShutterPoseViewModel) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val noBrowserMessage = stringResource(R.string.error_no_browser)

    val showTopLevelNav = currentRoute in setOf(
        ShutterRoutes.HOME,
        ShutterRoutes.SEARCH,
        ShutterRoutes.SAVED
    )

    fun navigateTopLevel(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavRail = maxWidth >= 600.dp
        val gridColumns = if (maxWidth >= 720.dp) 3 else 2

        Row(modifier = Modifier.fillMaxSize()) {
            if (useNavRail && showTopLevelNav) {
                NavigationRail(
                    containerColor = MaterialTheme.colorScheme.surface,
                    modifier = Modifier.statusBarsPadding()
                ) {
                    TopNavItems.forEach { item ->
                        val selected = currentRoute == item.route
                        NavigationRailItem(
                            selected = selected,
                            onClick = { navigateTopLevel(item.route) },
                            icon = {
                                NavTabIcon(
                                    item = item,
                                    selected = selected,
                                    savedCount = uiState.savedIds.size
                                )
                            },
                            label = { Text(stringResource(item.labelRes)) },
                            colors = NavigationRailItemDefaults.colors(
                                selectedIconColor = MaterialTheme.colorScheme.primary,
                                selectedTextColor = MaterialTheme.colorScheme.primary,
                                indicatorColor = MaterialTheme.colorScheme.primaryContainer
                            ),
                            modifier = Modifier.testTag(item.testTag)
                        )
                    }
                }
            }

            Scaffold(
                modifier = Modifier.fillMaxSize(),
                containerColor = MaterialTheme.colorScheme.background,
                contentWindowInsets = WindowInsets.safeDrawing,
                snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
                bottomBar = {
                    if (!useNavRail && showTopLevelNav) {
                        NavigationBar(
                            containerColor = MaterialTheme.colorScheme.surface,
                            tonalElevation = 2.dp,
                            windowInsets = WindowInsets.navigationBars
                        ) {
                            TopNavItems.forEach { item ->
                                val selected = currentRoute == item.route
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { navigateTopLevel(item.route) },
                                    icon = {
                                        NavTabIcon(
                                            item = item,
                                            selected = selected,
                                            savedCount = uiState.savedIds.size
                                        )
                                    },
                                    label = {
                                        Text(
                                            text = stringResource(item.labelRes),
                                            style = MaterialTheme.typography.labelSmall
                                        )
                                    },
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = MaterialTheme.colorScheme.primary,
                                        selectedTextColor = MaterialTheme.colorScheme.primary,
                                        indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                                        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                        unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                    ),
                                    modifier = Modifier.testTag(item.testTag)
                                )
                            }
                        }
                    }
                }
            ) { innerPadding ->
                NavHost(
                    navController = navController,
                    startDestination = ShutterRoutes.HOME,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    enterTransition = { fadeIn(animationSpec = tween(220)) },
                    exitTransition = { fadeOut(animationSpec = tween(180)) }
                ) {
                    composable(ShutterRoutes.HOME) {
                        HomeScreen(
                            uiState = uiState,
                            columns = gridColumns,
                            onCategoryClick = { categoryId ->
                                if (categoryId == CategoryId.SAVED) {
                                    navigateTopLevel(ShutterRoutes.SAVED)
                                } else {
                                    navController.navigate(ShutterRoutes.categoryRoute(categoryId))
                                }
                            },
                            onRetryCategoryCover = { categoryId ->
                                viewModel.ensureCategoryPhotosLoaded(categoryId, forceRefresh = true)
                            },
                            onSearchClick = { navigateTopLevel(ShutterRoutes.SEARCH) },
                            onToggleTheme = { viewModel.toggleTheme() }
                        )
                    }

                    composable(ShutterRoutes.SEARCH) {
                        SearchScreen(
                            uiState = uiState,
                            columns = gridColumns,
                            onEnsureAllBucketsLoaded = { viewModel.ensureAllSearchBucketsLoaded() },
                            onRetryBucket = { bucket -> viewModel.ensureBucketLoaded(bucket, forceRefresh = true) },
                            onQueryChange = { viewModel.updateSearchQuery(it) },
                            onPoseClick = { poseId ->
                                navController.navigate(ShutterRoutes.poseDetailRoute(poseId))
                            },
                            onToggleSave = { poseId -> viewModel.toggleFavorite(poseId) }
                        )
                    }

                    composable(ShutterRoutes.SAVED) {
                        SavedScreen(
                            uiState = uiState,
                            columns = gridColumns,
                            onEnsureSavedPhotosLoaded = { viewModel.ensureCategoryPhotosLoaded(CategoryId.SAVED) },
                            onRetryBucket = { bucket -> viewModel.ensureBucketLoaded(bucket, forceRefresh = true) },
                            onPoseClick = { poseId ->
                                navController.navigate(ShutterRoutes.poseDetailRoute(poseId))
                            },
                            onToggleSave = { poseId -> viewModel.toggleFavorite(poseId) },
                            onExploreClick = { navigateTopLevel(ShutterRoutes.HOME) }
                        )
                    }

                    composable(
                        route = ShutterRoutes.CATEGORY,
                        arguments = listOf(navArgument("categoryId") { type = NavType.StringType }),
                        enterTransition = {
                            slideInHorizontally(animationSpec = tween(240)) { it / 4 } + fadeIn(tween(220))
                        },
                        exitTransition = { fadeOut(tween(160)) },
                        popEnterTransition = { fadeIn(tween(200)) },
                        popExitTransition = {
                            slideOutHorizontally(animationSpec = tween(220)) { it / 4 } + fadeOut(tween(180))
                        }
                    ) { backStackEntry ->
                        val catKey = backStackEntry.arguments?.getString("categoryId")
                        val categoryId = CategoryId.fromRouteKey(catKey)
                        val poses = uiState.filteredPosesFor(categoryId)
                        val selectedGender = uiState.selectedGenderByCategory[categoryId] ?: GenderFilter.ALL
                        val selectedSub = uiState.selectedSubFilterByCategory[categoryId] ?: SubFilter.ALL

                        CategoryScreen(
                            categoryId = categoryId,
                            uiState = uiState,
                            poses = poses,
                            selectedGender = selectedGender,
                            selectedSubFilter = selectedSub,
                            columns = gridColumns,
                            onEnsureLoaded = { viewModel.ensureCategoryPhotosLoaded(categoryId) },
                            onRetryBucket = { bucket -> viewModel.ensureBucketLoaded(bucket, forceRefresh = true) },
                            onBack = { navController.popBackStack() },
                            onGenderSelected = { viewModel.setGenderFilter(categoryId, it) },
                            onSubFilterSelected = { viewModel.setSubFilter(categoryId, it) },
                            onPoseClick = { poseId ->
                                navController.navigate(ShutterRoutes.poseDetailRoute(poseId))
                            },
                            onToggleSave = { poseId -> viewModel.toggleFavorite(poseId) }
                        )
                    }

                    composable(
                        route = ShutterRoutes.POSE_DETAIL,
                        arguments = listOf(navArgument("poseId") { type = NavType.StringType }),
                        enterTransition = {
                            slideInHorizontally(animationSpec = tween(240)) { it / 4 } + fadeIn(tween(220))
                        },
                        exitTransition = { fadeOut(tween(160)) },
                        popEnterTransition = { fadeIn(tween(200)) },
                        popExitTransition = {
                            slideOutHorizontally(animationSpec = tween(220)) { it / 4 } + fadeOut(tween(180))
                        }
                    ) { backStackEntry ->
                        val poseId = backStackEntry.arguments?.getString("poseId") ?: return@composable
                        val pose = PoseCatalog.getPoseById(poseId) ?: return@composable
                        val (prevId, nextId) = viewModel.getAdjacentPoseIds(poseId)

                        PoseDetailScreen(
                            pose = pose,
                            galleryPhotos = uiState.galleryForPose(pose),
                            isGalleryLoading = pose.id in uiState.loadingPoseIds,
                            isSaved = pose.id in uiState.savedIds,
                            showViewfinderGrid = uiState.showViewfinderGrid,
                            previousPoseId = prevId,
                            nextPoseId = nextId,
                            onEnsureGalleryLoaded = { force -> viewModel.ensurePoseGalleryLoaded(pose, force) },
                            onBack = { navController.popBackStack() },
                            onToggleSave = {
                                viewModel.toggleFavorite(pose.id) { added ->
                                    scope.launch {
                                        snackbarHostState.currentSnackbarData?.dismiss()
                                        snackbarHostState.showSnackbar(
                                            message = if (added) "Saved to your shoot list" else "Removed from Saved",
                                            duration = SnackbarDuration.Short
                                        )
                                    }
                                }
                            },
                            onToggleGrid = { viewModel.toggleViewfinderGrid() },
                            onNavigateToPose = { targetId ->
                                navController.navigate(ShutterRoutes.poseDetailRoute(targetId)) {
                                    popUpTo(ShutterRoutes.POSE_DETAIL) { inclusive = true }
                                }
                            },
                            onNoBrowserError = {
                                scope.launch {
                                    snackbarHostState.showSnackbar(
                                        message = noBrowserMessage,
                                        duration = SnackbarDuration.Short
                                    )
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun NavTabIcon(
    item: TopNavItem,
    selected: Boolean,
    savedCount: Int
) {
    if (item.route == ShutterRoutes.SAVED && savedCount > 0) {
        BadgedBox(
            badge = {
                Badge(
                    containerColor = MaterialTheme.colorScheme.secondary,
                    contentColor = MaterialTheme.colorScheme.onSecondary
                ) {
                    Text(if (savedCount > 99) "99+" else savedCount.toString())
                }
            }
        ) {
            Icon(
                imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                contentDescription = stringResource(item.labelRes)
            )
        }
    } else {
        Icon(
            imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
            contentDescription = stringResource(item.labelRes)
        )
    }
}
