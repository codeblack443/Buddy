package com.martin.devglossaryapp

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.annotation.RequiresApi
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.compose.rememberNavController
import com.martin.devglossaryapp.navigation.AppNavHost
import com.martin.devglossaryapp.ui.theme.GlossaryAppTheme

class MainActivity : ComponentActivity() {
    @RequiresApi(Build.VERSION_CODES.Q)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            var darkTheme by remember { mutableStateOf(false) }

            GlossaryAppTheme(darkTheme = darkTheme) {   // ✅ fixed name
                val navController = rememberNavController()
                AppNavHost(
                    navController = navController,
                    onToggleTheme = { darkTheme = !darkTheme }
                )
            }
        }
    }
}

