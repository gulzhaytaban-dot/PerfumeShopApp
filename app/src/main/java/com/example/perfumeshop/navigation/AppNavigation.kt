package com.example.perfumeshop.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.perfumeshop.data.FavoritesRepository
import com.example.perfumeshop.data.ProfileRepository
import com.example.perfumeshop.data.local.AppDatabase
import com.example.perfumeshop.data.repository.CartRepository
import com.example.perfumeshop.ui.screens.AccountScreen
import com.example.perfumeshop.ui.screens.CartScreen
import com.example.perfumeshop.ui.screens.DetailScreen
import com.example.perfumeshop.ui.screens.FavoritesScreen
import com.example.perfumeshop.ui.screens.HomeScreen
import com.example.perfumeshop.ui.state.PerfumeUiState
import com.example.perfumeshop.viewmodel.CartViewModel
import com.example.perfumeshop.viewmodel.FavoritesViewModel
import com.example.perfumeshop.viewmodel.PerfumeViewModel
import com.example.perfumeshop.viewmodel.ProfileViewModel

object Routes {
    const val HOME = "home"
    const val FAVORITES = "favorites"
    const val CART = "cart"
    const val ACCOUNT = "account"
    const val DETAIL = "detail/{perfumeId}"

    fun detail(id: Int) = "detail/$id"
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavigation(
    darkMode: Boolean,
    onDarkModeChange: (Boolean) -> Unit
) {
    val navController = rememberNavController()
    val perfumeVm: PerfumeViewModel = viewModel()
    val appContext = LocalContext.current.applicationContext

    val cartRepository = remember(appContext) {
        CartRepository(AppDatabase.getInstance(appContext).cartDao())
    }

    val cartVm: CartViewModel = viewModel(
        factory = CartViewModel.factory(cartRepository)
    )
    val cartState by cartVm.uiState.collectAsStateWithLifecycle()

    val favoritesRepository = remember(appContext) {
        FavoritesRepository(appContext)
    }
    val favoritesVm: FavoritesViewModel = viewModel(
        factory = FavoritesViewModel.factory(favoritesRepository)
    )
    val favoriteIds by favoritesVm.favoriteIds.collectAsStateWithLifecycle()
    val perfumeState by perfumeVm.uiState.collectAsStateWithLifecycle()

    val profileRepository = remember(appContext) {
        ProfileRepository(appContext)
    }
    val profileVm: ProfileViewModel = viewModel(
        factory = ProfileViewModel.factory(profileRepository)
    )
    val profile by profileVm.profile.collectAsStateWithLifecycle()

    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text("Perfume Shop") },
                actions = {
                    Text("Dark mode")
                    Switch(
                        checked = darkMode,
                        onCheckedChange = onDarkModeChange,
                        modifier = Modifier.semantics {
                            contentDescription = "Dark mode"
                        }
                    )
                }
            )
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = currentRoute == Routes.HOME ||
                            currentRoute == Routes.DETAIL,
                    onClick = { navController.navigateToTab(Routes.HOME) },
                    icon = {
                        Icon(Icons.Default.Home, contentDescription = "Home")
                    },
                    label = { Text("Home") }
                )

                NavigationBarItem(
                    selected = currentRoute == Routes.FAVORITES,
                    onClick = { navController.navigateToTab(Routes.FAVORITES) },
                    icon = {
                        BadgedBox(
                            badge = {
                                if (favoriteIds.isNotEmpty()) {
                                    Badge { Text(favoriteIds.size.toString()) }
                                }
                            }
                        ) {
                            Icon(Icons.Default.Favorite, contentDescription = "Favourites")
                        }
                    },
                    label = { Text("Favourites") }
                )

                NavigationBarItem(
                    selected = currentRoute == Routes.CART,
                    onClick = { navController.navigateToTab(Routes.CART) },
                    icon = {
                        BadgedBox(
                            badge = {
                                if (cartState.totalCount > 0) {
                                    Badge {
                                        Text(cartState.totalCount.toString())
                                    }
                                }
                            }
                        ) {
                            Icon(Icons.Default.ShoppingCart, contentDescription = "Cart")
                        }
                    },
                    label = { Text("Cart") }
                )

                NavigationBarItem(
                    selected = currentRoute == Routes.ACCOUNT,
                    onClick = { navController.navigateToTab(Routes.ACCOUNT) },
                    icon = {
                        Icon(Icons.Default.Person, contentDescription = "Account")
                    },
                    label = { Text("Account") }
                )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Routes.HOME,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Routes.HOME) {
                HomeScreen(
                    onPerfumeClick = { id ->
                        navController.navigate(Routes.detail(id))
                    },
                    favoriteIds = favoriteIds,
                    onToggleFavorite = favoritesVm::toggleFavorite
                )
            }

            composable(Routes.FAVORITES) {
                FavoritesScreen(
                    perfumeState = perfumeState,
                    favoriteIds = favoriteIds,
                    onPerfumeClick = { id ->
                        navController.navigate(Routes.detail(id))
                    },
                    onToggleFavorite = favoritesVm::toggleFavorite
                )
            }

            composable(Routes.CART) {
                CartScreen(cartViewModel = cartVm)
            }

            composable(Routes.ACCOUNT) {
                AccountScreen(
                    name = profile.name,
                    email = profile.email,
                    onSaveProfile = profileVm::saveProfile,
                    onResetProfile = profileVm::resetProfile,
                    darkMode = darkMode,
                    onDarkModeChange = onDarkModeChange,
                    cartCount = cartState.totalCount,
                    favoritesCount = favoriteIds.size
                )
            }

            composable(
                route = Routes.DETAIL,
                arguments = listOf(
                    navArgument("perfumeId") { type = NavType.IntType }
                )
            ) { entry ->
                val perfumeId = entry.arguments?.getInt("perfumeId") ?: -1

                DetailScreen(
                    perfumeId = perfumeId,
                    viewModel = perfumeVm,
                    onBack = { navController.popBackStack() },
                    isFavorite = perfumeId in favoriteIds,
                    onToggleFavorite = { favoritesVm.toggleFavorite(perfumeId) },
                    onAddToCart = {
                        val state = perfumeVm.uiState.value
                        (state as? PerfumeUiState.Success)
                            ?.perfumes
                            ?.find { it.id == perfumeId }
                            ?.let { perfume -> cartVm.addToCart(perfume) }
                    }
                )
            }
        }
    }
}

// Same tab-switching behaviour you already had for Home and Cart
private fun NavHostController.navigateToTab(route: String) {
    navigate(route) {
        popUpTo(Routes.HOME) { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}