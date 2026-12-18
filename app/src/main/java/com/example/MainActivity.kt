package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.outlined.Build
import androidx.compose.material.icons.outlined.Inventory2
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.ShoppingBag
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.model.CategoryActionType
import com.example.navigation.CartRoute
import com.example.navigation.ForgotPasswordRoute
import com.example.navigation.HomeRoute
import com.example.navigation.LoginRoute
import com.example.navigation.RegisterRoute
import com.example.navigation.RepairBookingRoute
import com.example.navigation.ResetPasswordRoute
import com.example.ui.components.TopStoreBar
import com.example.ui.screens.CartScreen
import com.example.ui.screens.ForgotPasswordScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LoginScreen
import com.example.ui.screens.RegisterScreen
import com.example.ui.screens.RepairBookingScreen
import com.example.ui.screens.ResetPasswordScreen
import com.example.ui.theme.BorderHairline
import com.example.ui.theme.HomeTownGeatesTheme
import com.example.ui.theme.InkDark
import com.example.ui.theme.InkMuted
import com.example.ui.theme.SurfaceCanvasWhite
import com.example.ui.theme.TealMintTint
import com.example.ui.theme.TealPrimary
import com.example.viewmodel.StoreViewModel
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HomeTownGeatesTheme {
                HomeTownGeatesApp()
            }
        }
    }
}

@Composable
fun HomeTownGeatesApp(
    viewModel: StoreViewModel = viewModel()
) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination
    val homeListState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
    val selectedFilter by viewModel.selectedFilter.collectAsStateWithLifecycle()
    val selectedPriceRange by viewModel.selectedPriceRange.collectAsStateWithLifecycle()
    val selectedColor by viewModel.selectedColor.collectAsStateWithLifecycle()
    val minRating by viewModel.minRating.collectAsStateWithLifecycle()
    val sortOption by viewModel.sortOption.collectAsStateWithLifecycle()
    val wishlistIds by viewModel.wishlistIds.collectAsStateWithLifecycle()
    val filteredProducts by viewModel.filteredProducts.collectAsStateWithLifecycle()
    val cartItems by viewModel.cartItems.collectAsStateWithLifecycle()
    val totalCartItems by viewModel.totalCartItems.collectAsStateWithLifecycle()
    val totalCartPrice by viewModel.totalCartPriceUgx.collectAsStateWithLifecycle()
    val repairBookingState by viewModel.repairBooking.collectAsStateWithLifecycle()
    val authState by viewModel.authState.collectAsStateWithLifecycle()

    val isOnHome = currentDestination?.hasRoute<HomeRoute>() == true
    val isOnRepairs = currentDestination?.hasRoute<RepairBookingRoute>() == true
    val isOnCart = currentDestination?.hasRoute<CartRoute>() == true
    val isOnAuth = currentDestination?.hasRoute<LoginRoute>() == true ||
        currentDestination?.hasRoute<RegisterRoute>() == true ||
        currentDestination?.hasRoute<ForgotPasswordRoute>() == true ||
        currentDestination?.hasRoute<ResetPasswordRoute>() == true

    val currentBreadcrumb = when {
        isOnRepairs -> stringResource(R.string.nav_repairs)
        isOnCart -> stringResource(R.string.nav_cart)
        isOnAuth -> stringResource(R.string.nav_account)
        else -> stringResource(R.string.breadcrumb_products)
    }

    fun navigateTopLevel(route: Any) {
        navController.navigate(route) {
            popUpTo(HomeRoute) { saveState = true }
            launchSingleTop = true
            restoreState = true
        }
    }

    fun navigateAndFilter(filter: String?) {
        viewModel.setExplicitFilter(filter)
        navigateTopLevel(HomeRoute)
        coroutineScope.launch {
            homeListState.animateScrollToItem(0)
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavigationRail = maxWidth >= 840.dp

        Scaffold(
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            containerColor = SurfaceCanvasWhite,
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            topBar = {
                TopStoreBar(
                    currentBreadcrumb = currentBreadcrumb,
                    searchQuery = searchQuery,
                    totalCartItems = totalCartItems,
                    isLoggedIn = authState.currentUserEmail != null,
                    showSearchBar = isOnHome,
                    onSearchQueryChange = viewModel::updateSearchQuery,
                    onSearchSubmit = {
                        coroutineScope.launch {
                            homeListState.animateScrollToItem(0)
                        }
                    },
                    onLogoClick = {
                        viewModel.clearAllFilters()
                        navigateTopLevel(HomeRoute)
                        coroutineScope.launch { homeListState.animateScrollToItem(0) }
                    },
                    onNavHome = {
                        viewModel.clearAllFilters()
                        navigateTopLevel(HomeRoute)
                        coroutineScope.launch { homeListState.animateScrollToItem(0) }
                    },
                    onNavPhones = { navigateAndFilter("Phones") },
                    onNavAccessories = { navigateAndFilter("Accessories") },
                    onNavRepairs = { navigateTopLevel(RepairBookingRoute) },
                    onAccountClick = {
                        viewModel.clearAuthMessage()
                        navigateTopLevel(LoginRoute)
                    },
                    onCartClick = { navigateTopLevel(CartRoute) }
                )
            },
            bottomBar = {
                if (!useNavigationRail) {
                    NavigationBar(
                        containerColor = SurfaceCanvasWhite,
                        windowInsets = WindowInsets.navigationBars
                    ) {
                        NavigationBarItem(
                            selected = isOnHome,
                            onClick = {
                                viewModel.setExplicitFilter(null)
                                navigateTopLevel(HomeRoute)
                            },
                            icon = {
                                Icon(
                                    imageVector = if (isOnHome) Icons.Filled.Inventory2 else Icons.Outlined.Inventory2,
                                    contentDescription = stringResource(R.string.nav_home)
                                )
                            },
                            label = { Text(stringResource(R.string.nav_home)) },
                            colors = bottomNavColors(),
                            modifier = Modifier.testTag("bottom_nav_home")
                        )
                        NavigationBarItem(
                            selected = isOnRepairs,
                            onClick = { navigateTopLevel(RepairBookingRoute) },
                            icon = {
                                Icon(
                                    imageVector = if (isOnRepairs) Icons.Filled.Build else Icons.Outlined.Build,
                                    contentDescription = stringResource(R.string.nav_repairs)
                                )
                            },
                            label = { Text(stringResource(R.string.nav_repairs)) },
                            colors = bottomNavColors(),
                            modifier = Modifier.testTag("bottom_nav_repairs")
                        )
                        NavigationBarItem(
                            selected = isOnCart,
                            onClick = { navigateTopLevel(CartRoute) },
                            icon = {
                                BadgedBox(
                                    badge = {
                                        if (totalCartItems > 0) {
                                            Badge(
                                                containerColor = TealPrimary,
                                                contentColor = Color.White
                                            ) {
                                                Text(totalCartItems.toString())
                                            }
                                        }
                                    }
                                ) {
                                    Icon(
                                        imageVector = if (isOnCart) Icons.Filled.ShoppingBag else Icons.Outlined.ShoppingBag,
                                        contentDescription = stringResource(R.string.nav_cart)
                                    )
                                }
                            },
                            label = { Text(stringResource(R.string.nav_cart)) },
                            colors = bottomNavColors(),
                            modifier = Modifier.testTag("bottom_nav_cart")
                        )
                        NavigationBarItem(
                            selected = isOnAuth,
                            onClick = {
                                viewModel.clearAuthMessage()
                                navigateTopLevel(LoginRoute)
                            },
                            icon = {
                                Icon(
                                    imageVector = if (isOnAuth) Icons.Filled.Person else Icons.Outlined.Person,
                                    contentDescription = stringResource(R.string.nav_account)
                                )
                            },
                            label = { Text(stringResource(R.string.nav_account)) },
                            colors = bottomNavColors(),
                            modifier = Modifier.testTag("bottom_nav_account")
                        )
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
                        containerColor = SurfaceCanvasWhite,
                        header = {
                            Spacer(modifier = Modifier.height(8.dp))
                            FloatingActionButton(
                                onClick = { navigateTopLevel(RepairBookingRoute) },
                                containerColor = TealPrimary,
                                contentColor = Color.White,
                                shape = RoundedCornerShape(12.dp),
                                elevation = FloatingActionButtonDefaults.elevation(0.dp),
                                modifier = Modifier
                                    .size(44.dp)
                                    .testTag("rail_quick_repair_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Add,
                                    contentDescription = stringResource(R.string.hero_repair_phone)
                                )
                            }
                        }
                    ) {
                        Spacer(modifier = Modifier.height(12.dp))
                        NavigationRailItem(
                            selected = isOnHome,
                            onClick = {
                                viewModel.setExplicitFilter(null)
                                navigateTopLevel(HomeRoute)
                            },
                            icon = {
                                Icon(
                                    imageVector = if (isOnHome) Icons.Filled.Inventory2 else Icons.Outlined.Inventory2,
                                    contentDescription = stringResource(R.string.nav_home)
                                )
                            },
                            colors = railColors()
                        )
                        NavigationRailItem(
                            selected = isOnRepairs,
                            onClick = { navigateTopLevel(RepairBookingRoute) },
                            icon = {
                                Icon(
                                    imageVector = if (isOnRepairs) Icons.Filled.Build else Icons.Outlined.Build,
                                    contentDescription = stringResource(R.string.nav_repairs)
                                )
                            },
                            colors = railColors()
                        )
                        NavigationRailItem(
                            selected = isOnCart,
                            onClick = { navigateTopLevel(CartRoute) },
                            icon = {
                                BadgedBox(
                                    badge = {
                                        if (totalCartItems > 0) {
                                            Badge(
                                                containerColor = TealPrimary,
                                                contentColor = Color.White
                                            ) {
                                                Text(totalCartItems.toString())
                                            }
                                        }
                                    }
                                ) {
                                    Icon(
                                        imageVector = if (isOnCart) Icons.Filled.ShoppingBag else Icons.Outlined.ShoppingBag,
                                        contentDescription = stringResource(R.string.nav_cart)
                                    )
                                }
                            },
                            colors = railColors()
                        )
                        NavigationRailItem(
                            selected = isOnAuth,
                            onClick = {
                                viewModel.clearAuthMessage()
                                navigateTopLevel(LoginRoute)
                            },
                            icon = {
                                Icon(
                                    imageVector = if (isOnAuth) Icons.Filled.Person else Icons.Outlined.Person,
                                    contentDescription = stringResource(R.string.nav_account)
                                )
                            },
                            colors = railColors()
                        )
                    }
                    VerticalDivider(
                        color = BorderHairline,
                        thickness = 1.dp,
                        modifier = Modifier.fillMaxHeight()
                    )
                }

                Box(modifier = Modifier.weight(1f).fillMaxSize()) {
                    NavHost(
                        navController = navController,
                        startDestination = HomeRoute
                    ) {
                        composable<HomeRoute> {
                            HomeScreen(
                                listState = homeListState,
                                categories = viewModel.categories,
                                availableColors = viewModel.availableColors,
                                products = filteredProducts,
                                repairServices = viewModel.repairServices,
                                selectedFilter = selectedFilter,
                                selectedPriceRange = selectedPriceRange,
                                selectedColor = selectedColor,
                                minRating = minRating,
                                sortOption = sortOption,
                                wishlistIds = wishlistIds,
                                searchQuery = searchQuery,
                                onCategoryClick = { category ->
                                    if (category.actionType == CategoryActionType.OPEN_REPAIRS) {
                                        navigateTopLevel(RepairBookingRoute)
                                    } else {
                                        viewModel.selectCategoryFilter(category.name)
                                    }
                                },
                                onPriceRangeClick = viewModel::togglePriceRange,
                                onColorClick = viewModel::toggleColorFilter,
                                onRatingClick = viewModel::toggleMinRating,
                                onSortOptionSelect = viewModel::setSortOption,
                                onClearAllFilters = viewModel::clearAllFilters,
                                onToggleWishlist = viewModel::toggleWishlist,
                                onAddToCart = { product ->
                                    viewModel.addToCart(product)
                                    coroutineScope.launch {
                                        snackbarHostState.currentSnackbarData?.dismiss()
                                        snackbarHostState.showSnackbar("${product.name} added to cart")
                                    }
                                },
                                onRepairPhoneClick = { navigateTopLevel(RepairBookingRoute) },
                                onRequestRepairService = { service ->
                                    viewModel.preselectRepairType(service.name)
                                    navigateTopLevel(RepairBookingRoute)
                                }
                            )
                        }

                        composable<CartRoute> {
                            CartScreen(
                                cartItems = cartItems,
                                totalItems = totalCartItems,
                                totalPriceUgx = totalCartPrice,
                                onRemoveFromCart = viewModel::removeFromCart,
                                onClearCart = viewModel::clearCart,
                                onExploreStore = { navigateAndFilter(null) }
                            )
                        }

                        composable<RepairBookingRoute> {
                            RepairBookingScreen(
                                formState = repairBookingState,
                                phoneBrands = viewModel.phoneBrands,
                                repairTypes = viewModel.repairTypeOptions,
                                onUpdateForm = viewModel::updateRepairForm,
                                onSubmit = viewModel::submitRepairRequest,
                                onDismissMessage = viewModel::dismissRepairMessage
                            )
                        }

                        composable<LoginRoute> {
                            LoginScreen(
                                authState = authState,
                                onLogin = viewModel::login,
                                onLogout = viewModel::logout,
                                onForgotPasswordClick = {
                                    viewModel.clearAuthMessage()
                                    navController.navigate(ForgotPasswordRoute)
                                },
                                onCreateAccountClick = {
                                    viewModel.clearAuthMessage()
                                    navController.navigate(RegisterRoute)
                                },
                                onBackHomeClick = { navigateTopLevel(HomeRoute) }
                            )
                        }

                        composable<RegisterRoute> {
                            RegisterScreen(
                                authState = authState,
                                onRegister = viewModel::register,
                                onLoginClick = {
                                    viewModel.clearAuthMessage()
                                    navController.navigate(LoginRoute) {
                                        popUpTo(LoginRoute) { inclusive = true }
                                    }
                                },
                                onBackHomeClick = { navigateTopLevel(HomeRoute) }
                            )
                        }

                        composable<ForgotPasswordRoute> {
                            ForgotPasswordScreen(
                                authState = authState,
                                onSendResetLink = viewModel::sendPasswordReset,
                                onProceedToReset = {
                                    viewModel.clearAuthMessage()
                                    navController.navigate(ResetPasswordRoute)
                                },
                                onLoginClick = {
                                    viewModel.clearAuthMessage()
                                    navController.navigate(LoginRoute) {
                                        popUpTo(LoginRoute) { inclusive = true }
                                    }
                                }
                            )
                        }

                        composable<ResetPasswordRoute> {
                            ResetPasswordScreen(
                                authState = authState,
                                onResetPassword = viewModel::resetPassword,
                                onLoginClick = {
                                    viewModel.clearAuthMessage()
                                    navController.navigate(LoginRoute) {
                                        popUpTo(LoginRoute) { inclusive = true }
                                    }
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun bottomNavColors() = NavigationBarItemDefaults.colors(
    selectedIconColor = TealPrimary,
    selectedTextColor = TealPrimary,
    indicatorColor = TealMintTint,
    unselectedIconColor = InkMuted,
    unselectedTextColor = InkDark
)

@Composable
private fun railColors() = NavigationRailItemDefaults.colors(
    selectedIconColor = TealPrimary,
    selectedTextColor = TealPrimary,
    indicatorColor = TealMintTint,
    unselectedIconColor = InkMuted,
    unselectedTextColor = InkDark
)
