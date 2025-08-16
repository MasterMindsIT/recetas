package com.nutriweek.app.app.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.nutriweek.app.feature_auth.iu.LoginScreen
import com.nutriweek.app.feature_auth.iu.RecoverScreen
import com.nutriweek.app.feature_auth.iu.RegisterScreen
import com.nutriweek.app.feature_menu.iu.MenuScreen
import com.nutriweek.app.feature_recipe.iu.RecipeScreen

/**
 * Gráfico de navegación principal.
 * Start: LOGIN. Incluye destinos para register, recover, menu y recipe/{id}.
 */
@Composable
fun AppNavHost(
    navController: NavHostController = rememberNavController(),
    startDestination: String = Routes.LOGIN
) {
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {

        // LOGIN
        composable(Routes.LOGIN) {
            LoginScreen(
                onNavigateToRegister = { navController.navigate(Routes.REGISTER) },
                onNavigateToRecover = { navController.navigate(Routes.RECOVER) },
                onLoginSuccess = {
                    navController.navigate(Routes.MENU) {
                        launchSingleTop = true
                        popUpTo(Routes.LOGIN) { inclusive = true }
                    }
                }
            )
        }

// REGISTER
        composable(Routes.REGISTER) {
            RegisterScreen(onBackToLogin = { navController.popBackStack() })
        }

// RECOVER
        composable(Routes.RECOVER) {
            RecoverScreen(onBackToLogin = { navController.popBackStack() })
        }


        // MENU (Minuta)
        composable(Routes.MENU) {
            // TODO: Reemplazar por feature_menu/ui/MenuScreen
            MenuScreen(
                onNavigateToRecipe = { id -> navController.navigate(Routes.recipe(id)) },
                onLogout = {
                    navController.navigate(Routes.LOGIN) {
                        launchSingleTop = true
                        popUpTo(Routes.MENU) { inclusive = true }
                    }
                }
            )
        }

        // RECIPE/{id}
        composable(
            route = Routes.RECIPE,
            arguments = listOf(navArgument(Routes.RECIPE_ARG_ID) { type = NavType.StringType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getString(Routes.RECIPE_ARG_ID).orEmpty()
            RecipeScreen(
                id = id,
                onBack = { navController.popBackStack() }
            )
        }

    }
}
