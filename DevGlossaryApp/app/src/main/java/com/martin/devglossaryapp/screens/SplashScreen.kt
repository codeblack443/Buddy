package com.martin.devglossaryapp.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.airbnb.lottie.compose.*
import com.martin.devglossaryapp.R
import com.martin.devglossaryapp.navigation.ROOT_LOGIN
import com.martin.devglossaryapp.ui.theme.newBlue
import kotlinx.coroutines.delay

@Composable
fun SplashScreenScreen(navController: NavController) {

    // Navigate safely after delay
    LaunchedEffect(Unit) {
        delay(5000)
        navController.navigate(ROOT_LOGIN) {
            popUpTo("splash") { inclusive = true } // Use your splash route
            launchSingleTop = true
        }
    }

    // Lottie animation
    val composition by rememberLottieComposition(LottieCompositionSpec.RawRes(R.raw.educational))
    val progress by animateLottieCompositionAsState(composition)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(horizontal = 24.dp),
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(40.dp))

        LottieAnimation(
            composition = composition,
            progress = progress,
            modifier = Modifier.size(220.dp)
        )

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "DevGlossary",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = newBlue,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Your Ultimate Developer Reference",
                fontSize = 16.sp,
                color = Color.Gray.copy(alpha = 0.85f),
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = "🔹 1000+ Glossary Terms\n🔹 Easy Search & Filter\n🔹 Clean Offline Access",
                fontSize = 14.sp,
                color = Color.DarkGray,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(20.dp))
            Text(
                text = "👉 If you enter as an Admin, you can add terms, definitions & programming languages.\n\n" +
                        "👉 Developers can view terms, definitions & languages.",
                fontSize = 14.sp,
                color = Color(0xFF444444),
                textAlign = TextAlign.Center
            )
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            CircularProgressIndicator(color = newBlue, strokeWidth = 3.dp, modifier = Modifier.size(32.dp))
            Spacer(modifier = Modifier.height(12.dp))
            Text(text = "Loading the glossary...", fontSize = 13.sp, color = Color.Gray, textAlign = TextAlign.Center)
            Spacer(modifier = Modifier.height(20.dp))
            Text(text = "v1.0.0 • Built for Devs by Devs", fontSize = 12.sp, color = Color.LightGray, textAlign = TextAlign.Center)
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}
