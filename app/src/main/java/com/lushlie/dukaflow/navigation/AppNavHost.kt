package com.lushlie.dukaflow.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.lushlie.dukaflow.ui.screens.auth.LoginScreen
import com.lushlie.dukaflow.ui.screens.auth.RegistrationScreen
import com.lushlie.dukaflow.ui.screens.dashboard.HomeScreen1
import com.lushlie.dukaflow.ui.screens.dashboard.HomeScreen2
import com.lushlie.dukaflow.ui.screens.intent.IntentScreen
import com.lushlie.dukaflow.ui.screens.onboarding.OnboardScreen1
import com.lushlie.dukaflow.ui.screens.onboarding.OnboardScreen2
import com.lushlie.dukaflow.ui.screens.onboarding.OnboardScreen3
import com.lushlie.dukaflow.ui.screens.orders.OrderUploadScreen
import com.lushlie.dukaflow.ui.screens.orders.ViewOrdersScreen
import com.lushlie.dukaflow.ui.screens.products.AddProductScreen
import com.lushlie.dukaflow.ui.screens.products.UpdateProductScreen
import com.lushlie.dukaflow.ui.screens.products.ViewProductScreen
import com.lushlie.dukaflow.ui.screens.splash.SplashScreen

@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = ROUTE_SPLASH
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(ROUTE_SPLASH) {
            SplashScreen(navController)
        }
        composable(ROUTE_ONBOARD1) {
            OnboardScreen1(navController)
        }
        composable(ROUTE_ONBOARD2) {
            OnboardScreen2(navController)
        }
        composable(ROUTE_ONBOARD3) {
            OnboardScreen3(navController)
        }
        composable(ROUTE_LOGIN) {
            LoginScreen(navController)
        }
        composable(ROUTE_REGISTRATION) {
            RegistrationScreen(navController)
        }
        composable(ROUTE_HOME1) {
            HomeScreen1(navController)
        }
        composable(ROUTE_HOME2) {
            HomeScreen2(navController)
        }
        composable(ROUTE_UPLOAD_ORDER) {
            OrderUploadScreen(navController)
        }
        composable(ROUTE_VIEW_ORDER) {
            ViewOrdersScreen(navController)
        }
        composable(ROUTE_ADD_PRODUCT) {
            AddProductScreen(navController)
        }
        composable(ROUTE_VIEW_PRODUCTS) {
            ViewProductScreen(navController)
        }
        composable(
            ROUTE_UPDATE_PRODUCT,
            arguments = listOf(navArgument("productId") { type = NavType.StringType })
        ) { backStackEntry ->
            val productId = backStackEntry.arguments?.getString("productId") ?: ""
            UpdateProductScreen(navController, productId)
        }
        composable(ROUTE_INTENT) {
            IntentScreen(navController)
        }
    }
}
