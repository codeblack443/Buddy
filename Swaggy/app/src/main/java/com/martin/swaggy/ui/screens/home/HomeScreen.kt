package com.martin.swaggy.ui.screens.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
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
import com.martin.swaggy.R
import com.martin.swaggy.navigation.ROOT_ITEM
import com.martin.swaggy.ui.theme.newVelvet
import com.martin.swaggy.ui.theme.newblue

@Composable
fun HomeScreen(navController: NavController){

    Column(
        modifier = Modifier.fillMaxSize().background(newblue),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Image(
            painter = painterResource(R.drawable.black),
            contentDescription = "black",
            modifier = Modifier.size(300.dp).clip(shape = CircleShape),
            contentScale = ContentScale.Crop
        )



        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Swaggy",
            fontSize = 40.sp,
            color = Color.Magenta,
            fontFamily = FontFamily.Cursive,
            fontWeight = FontWeight.ExtraBold,
        )
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = "Choose your version",
            fontSize = 15.sp,
            fontWeight = FontWeight.ExtraBold,
        )


        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = "A bold blend of red gold and vibrant blue that, pulsates intensely under the captivating glow of a striking orange! This colour spreads like an elemental life force on the mainplate and on the back of the tourbillon cage, emphasising the power of the chronograph and tourbillon mechanism that drives this IMPULSION. To complement its exclusive design, electric yellow hands spring to life and add sparkle to the dial.",
            fontSize = 15.sp,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = {
                navController.navigate(ROOT_ITEM)
            },
            colors = ButtonDefaults.buttonColors(newVelvet),
            shape = CutCornerShape(10.dp),
            modifier = Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp)

        ) {
            Text(text = "Get Started!")

        }





    }


}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview(){
    HomeScreen(rememberNavController())

}