package com.martin.backbuddy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.martin.backbuddy.ui.theme.BackBuddyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent{
            Demo()


        }
    }
}

@Composable
fun Demo(){

   Column(
       modifier = Modifier
           .fillMaxSize()
           .padding(top = 20.dp, start = 20.dp)


   ){
       Text(
           text = "BarkBuddy",
           fontSize = 40.sp,
           color = Color.Blue,
           fontFamily = FontFamily.Cursive,
           fontWeight = FontWeight.Bold,
           textDecoration = TextDecoration.Underline,
           textAlign = TextAlign.Center,
           modifier = Modifier.fillMaxWidth()

       )

       Text(
           text = "Your best online pet store",
           fontSize = 15.sp
       )

       Spacer(modifier = Modifier.height(10.dp))




       Text(
           text = "Petsasa is your number one pet store in Kenya for all your pet supplies needs. You can purchase pet food, pet toys and much more under one roof at the Petsasa pet shop"

       )
       Spacer(modifier = Modifier.height(10.dp))
       Text(
           text = "Bread of Dogs",
           fontSize = 20.sp,
           fontWeight = FontWeight.Bold,
           textAlign = TextAlign.Center,
           modifier = Modifier.fillMaxWidth()

       )
       Spacer(modifier = Modifier.height(10.dp))
       Text(
           text = "1 . German Shepherd",
           fontSize = 15.sp
       )
       Spacer(modifier = Modifier.height(10.dp))
       Text(text = "The German Shepherd, also known in Britain as an Alsatian, is a German breed of working dog of medium to large size. The breed was developed by Max von Stephanitz using various traditional German herding dogs from 1988",
           fontSize = 18.sp

           )
       Spacer(modifier = Modifier.height(10.dp))

     Image(
         painterResource(R.drawable.img_1),
         contentDescription = "dog",
         Modifier
             .size(300.dp)
             .clip(shape = CircleShape),
         contentScale = ContentScale.Crop
     )
     Spacer(modifier = Modifier.height(10.dp))
       Button(
           onClick = {},
           colors = ButtonDefaults.buttonColors(Color.Magenta),
           shape = RoundedCornerShape(10.dp)

       ) {
           Text(text = "Add To Cart")
       }








   }

}


@Preview(showBackground = true)
@Composable
fun DemoPreview(){
    Demo()

}