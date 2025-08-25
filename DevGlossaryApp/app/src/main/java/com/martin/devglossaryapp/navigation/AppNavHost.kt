package com.martin.devglossaryapp.navigation

import android.app.Application
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.martin.devglossaryapp.screens.*
import com.martin.devglossaryapp.viewmodel.TermViewModel
import com.martin.devglossaryapp.viewmodel.TermViewModelFactory



@RequiresApi(Build.VERSION_CODES.Q)
@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = ROOT_SPLASH,
    onToggleTheme: () -> Unit
) {
    val context = LocalContext.current.applicationContext as Application

    // --- Shared TermViewModel ---
    val termViewModel: TermViewModel = viewModel(
        factory = TermViewModelFactory(context)
    )

    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        // --- MAIN SCREENS ---
        composable(ROOT_HOME) {
            HomeScreen(navController)
        }

        composable(ROOT_SPLASH) {
            SplashScreenScreen(navController)
        }

        composable(ROOT_UPLOADTERMS) {
            UploadTermScreen(navController, termViewModel)
        }

        composable(ROOT_VIEWTERMS) {
            ViewTermsScreen(navController, termViewModel)
        }

        composable(ROOT_SETTINGS) {
            SettingsScreen(navController, onToggleTheme)
        }
    }
}
