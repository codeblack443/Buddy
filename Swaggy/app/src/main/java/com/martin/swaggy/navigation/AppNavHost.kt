package com.martin.swaggy.navigation

import DashboardScreen
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.martin.swaggy.data.UserDatabase
import com.martin.swaggy.navigation.ROOT_CATEGORY
import com.martin.swaggy.navigation.ROOT_SPLASH
import com.martin.swaggy.repository.UserRepository
import com.martin.swaggy.ui.screens.auth.LoginScreen
import com.martin.swaggy.ui.screens.auth.RegisterScreen
import com.martin.swaggy.ui.screens.contact.ContactScreen
import com.martin.swaggy.ui.screens.dashboard.DashboardScreen2
import com.martin.swaggy.ui.screens.detail.DetailScreen
import com.martin.swaggy.ui.screens.form.FormScreen
import com.martin.swaggy.ui.screens.home.HomeScreen
import com.martin.swaggy.ui.screens.intent.IntentScreen
import com.martin.swaggy.ui.screens.item.ItemScreen
import com.martin.swaggy.ui.screens.products.AddProductScreen
import com.martin.swaggy.ui.screens.products.ProductListScreen
import com.martin.swaggy.ui.screens.scalfold.Scaffoldscreen
import com.martin.swaggy.ui.screens.scalfold.Scaffoldscreen
import com.martin.swaggy.ui.screens.splash.SplashScreenScreen
import com.martin.swaggy.viewmodel.AuthViewModel
import com.martin.swaggy.viewmodel.ProductViewModel
import com.peter.swaggy.ui.screens.about.AboutScreen
import com.peter.swaggy.ui.screens.category.CategoryScreen

@RequiresApi(Build.VERSION_CODES.Q)
@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = ROOT_SPLASH,
    productViewModel: ProductViewModel = viewModel(),
) {
    val context = LocalContext.current

    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(ROOT_HOME) {
            HomeScreen(navController)
        }
        composable(ROOT_ABOUT) {
            AboutScreen(navController)
        }

        composable(ROOT_CONTACT) {
            ContactScreen(navController)
        }
        composable(ROOT_ITEM) {
            ItemScreen(navController)
        }
        composable(ROOT_CATEGORY) {
            CategoryScreen(navController)
        }

        composable(ROOT_SPLASH) {
            SplashScreenScreen(navController)
        }
        composable(ROOT_SCAFFOLD) {
            Scaffoldscreen(navController)
        }
        composable(ROOT_DETAIL) {
            DetailScreen(navController)
        }
        composable(ROOT_INTENT) {
            IntentScreen(navController)
        }
        composable(ROOT_DASHBOARD) {
            DashboardScreen(navController)
        }
        composable(ROOT_DASHBOARD2) {
            DashboardScreen2(navController)
        }
        composable(ROOT_Form) {
            FormScreen(navController)
        }

        //AUTHENTICATION

        // Initialize Room Database and Repository for Authentication
        val appDatabase = UserDatabase.getDatabase(context)
        val authRepository = UserRepository(appDatabase.userDao())
        val authViewModel: AuthViewModel = AuthViewModel(authRepository)
        composable(ROUT_REGISTER) {
            RegisterScreen(authViewModel, navController) {
                navController.navigate(ROUT_LOGIN) {
                    popUpTo(ROUT_REGISTER) { inclusive = true }
                }
            }
        }

        composable(ROUT_LOGIN) {
            LoginScreen(authViewModel, navController) {
                navController.navigate(ROOT_HOME) {
                    popUpTo(ROUT_LOGIN) { inclusive = true }
                }
            }
        }

        //End

        //Products
        composable(ROUT_ADD_PRODUCT) {
            AddProductScreen(navController, productViewModel)
        }

        composable(ROUT_PRODUCT_LIST) {
            ProductListScreen(navController, productViewModel)
        }

        composable(
            route = ROUT_EDIT_PRODUCT,
            arguments = listOf(navArgument("productId") { type = NavType.IntType })
        ) { backStackEntry ->
            val productId = backStackEntry.arguments?.getInt("productId")
            if (productId != null) {
                EditProductScreen(productId, navController, productViewModel)
            }
        }

        //End of Products





    }
}

@Composable
fun EditProductScreen(x0: Int, x1: NavHostController, x2: ProductViewModel) {
    TODO("Not yet implemented")
}

@Composable
fun ROOT_CATEGORY(x0: NavHostController) {
    TODO("Not yet implemented")
}