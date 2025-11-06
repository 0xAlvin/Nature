package com.example.nature.ui.screens

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.navArgument
import com.example.nature.ui.components.AmphibiansTopAppBar
import com.example.nature.ui.components.ScreenProgressLoader
import com.example.nature.ui.screens.error.ErrorScreen
import com.example.nature.ui.screens.home.HomeScreen
import com.example.nature.ui.screens.splash.SplashScreen
import com.example.nature.R
import com.example.nature.ui.components.BottomBar
import com.example.nature.ui.screens.details.DetailsScreen
import com.example.nature.ui.screens.favourites.FavouritesScreen
import com.example.nature.ui.screens.search.SearchScreen
import java.net.URLDecoder
import java.nio.charset.StandardCharsets

@Composable
fun AmphibiansNavHost(
    navController: NavHostController,
    amphibiansViewModel: AmphibianViewModel,
    modifier: Modifier = Modifier
) {
    val uiState by amphibiansViewModel.uiState.collectAsState()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    NavHost(
        navController = navController,
        startDestination = NavigationRoutes.SPLASH.name,
        modifier = modifier
    ) {
        composable(NavigationRoutes.SPLASH.name) {
            SplashScreen(
                nextOnClick = {
                    navController.navigate(NavigationRoutes.HOME.name) {
                        popUpTo(NavigationRoutes.SPLASH.name) { inclusive = true }
                    }
                }
            )
        }
        composable(NavigationRoutes.HOME.name) {
            Scaffold(
                topBar = {
                    AmphibiansTopAppBar(title = stringResource(R.string.hometitle))
                },
                bottomBar = {
                    BottomBar(
                        currentRoute = currentRoute,
                        onTabSelected = { item ->
                            navController.navigate(item.route) {
                                popUpTo(NavigationRoutes.HOME.name)
                                launchSingleTop = true
                            }
                        }
                    )
                }
            ) { innerPadding ->
                Surface(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    when (val state = uiState) {
                        is AppUiState.Error -> ErrorScreen(onRetry = { amphibiansViewModel.getAmphibians() })
                        AppUiState.Loading -> ScreenProgressLoader(size = 30.dp)
                        is AppUiState.Success -> HomeScreen(
                            data = state.amphibianData,
                            navController = navController
                        )
                    }
                }
            }
        }


        composable(
            route = "${NavigationRoutes.DETAILS.name}/{animalName}",
            arguments = listOf(
                navArgument("animalName") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val encodedName = backStackEntry.arguments?.getString("animalName") ?: ""
            val animalName = URLDecoder.decode(encodedName, StandardCharsets.UTF_8.toString())

            Scaffold(
                topBar = {
                    AmphibiansTopAppBar(
                        title = animalName,
                        canNavigateBack = true,
                        navigateUp = { navController.navigateUp() }
                    )
                }
            ) { innerPadding ->
                Surface(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    when (val state = uiState) {
                        is AppUiState.Error -> ErrorScreen(onRetry = { amphibiansViewModel.getAmphibians() })
                        AppUiState.Loading -> ScreenProgressLoader(size = 30.dp)
                        is AppUiState.Success -> {
                            val amphibianData = state.amphibianData
                            val selectedAnimal = amphibianData.find { it.name == animalName }

                            if (selectedAnimal != null) {
                                DetailsScreen(amphibian = selectedAnimal, onFavoriteClick = { amphibiansViewModel.toggleFavorite(it) })
                            } else {
                                ErrorScreen(onRetry = { navController.navigateUp() })
                            }
                        }
                    }
                }
            }
        }


        composable(NavigationRoutes.SEARCH.name) {
            Scaffold(
                topBar = {
                    AmphibiansTopAppBar(title = stringResource(R.string.search_screen_title))
                },
                bottomBar = {
                    BottomBar(
                        currentRoute = currentRoute,
                        onTabSelected = { item ->
                            navController.navigate(item.route) {
                                popUpTo(NavigationRoutes.SEARCH.name)
                                launchSingleTop = true
                            }
                        }
                    )
                }
            ) { innerPadding ->
                Surface(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    when (val state = uiState) {
                        is AppUiState.Error -> ErrorScreen(onRetry = { amphibiansViewModel.getAmphibians() })
                        AppUiState.Loading -> ScreenProgressLoader(size = 30.dp)
                        is AppUiState.Success -> SearchScreen(
                            amphibians = state.amphibianData,
                            amphibiansViewModel = amphibiansViewModel,
                            navController = navController
                        )
                    }
                }
            }
        }

        composable(NavigationRoutes.FAVOURITES.name) {
            Scaffold(
                topBar = {
                    AmphibiansTopAppBar(title = stringResource(R.string.favourites_title))
                },
                bottomBar = {
                    BottomBar(
                        currentRoute = currentRoute,
                        onTabSelected = { item ->
                            navController.navigate(item.route) {
                                popUpTo(NavigationRoutes.FAVOURITES.name)
                                launchSingleTop = true
                            }
                        }
                    )
                }
            ) { innerPadding ->
                Surface(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    when (val state = uiState) {
                        is AppUiState.Error -> ErrorScreen(onRetry = { amphibiansViewModel.getAmphibians() })
                        AppUiState.Loading -> ScreenProgressLoader(size = 30.dp)
                        is AppUiState.Success -> FavouritesScreen(
                            amphibians = state.amphibianData,
                            navController = navController
                        )
                    }
                }
            }
        }
    }
}
