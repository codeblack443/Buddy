package com.martin.swaggy.ui.screens.splash

import android.annotation.SuppressLint
import android.window.SplashScreen
import android.window.SplashScreenView
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.airbnb.lottie.LottieComposition
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionResult
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.animateLottieCompositionAsState
import com.airbnb.lottie.compose.rememberLottieComposition
import com.martin.swaggy.R
import com.martin.swaggy.navigation.ROOT_HOME
import com.martin.swaggy.navigation.ROUT_LOGIN
import com.martin.swaggy.ui.theme.newblue
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@SuppressLint("CoroutineCreationDuringComposition")
@Composable
fun SplashScreenScreen(navController: NavController){


    val coroutine= rememberCoroutineScope()
    coroutine.launch {
        delay(2000)
        navController.navigate(ROUT_LOGIN)
    }



    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        //Lottie Animation
        val composition by  rememberLottieComposition(spec = LottieCompositionSpec.RawRes(R.raw.lego))
        val progress by animateLottieCompositionAsState(composition)

        LottieAnimation(composition, progress,
            modifier = Modifier.size(300.dp)
        )

        //End of animation


        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = "Shop smart live better",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Blue,
            textAlign = TextAlign.Center

        )






        Spacer(modifier = Modifier.height(10.dp))


        Text(
            text = "Thousands of Products At your fingertips.Great Deals.Fast Delivery",
            fontSize = 18.sp,
            color = Color.Magenta,
            textAlign = TextAlign.Center

        )

        Spacer(modifier = Modifier.height(10.dp))

        CircularProgressIndicator(
            color = newblue
        )

    }


}

@Preview(showBackground = true)
@Composable
fun SplashScreenPreview(){
    SplashScreenScreen(rememberNavController())

}