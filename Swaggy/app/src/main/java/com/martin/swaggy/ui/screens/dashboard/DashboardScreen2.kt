package com.martin.swaggy.ui.screens.dashboard

import androidx.compose.foundation.Image
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.martin.swaggy.R
import com.martin.swaggy.ui.theme.newbrown

@Composable
fun DashboardScreen2(navController: NavController) {

    Column(
        modifier = Modifier.fillMaxSize()

    ) {

        //Card

        Card(
            modifier = Modifier.fillMaxWidth().height(300.dp),
            shape = RoundedCornerShape(bottomStart = 60.dp),
            colors = CardDefaults.cardColors(containerColor = newbrown)
        ) {

            Column(
                modifier = Modifier.padding(20.dp)
            ) {

            }
            IconButton(onClick = {}) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "",
                    tint = Color.White
                )
            }



            Spacer(modifier = Modifier.height(10.dp))
            Text(text = "Cryptocurrency",)
            Text(text = "LandingPage",)

            //Row
            Row(
                horizontalArrangement = Arrangement.Center

            ) {
                Image(
                    painter = painterResource(R.drawable.samantha),
                    contentDescription = "black",
                    modifier = Modifier.width(70.dp).height(70.dp),
                    contentScale = ContentScale.Crop

                )
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "Samantha",
                    fontSize = 20.sp,
                    modifier = Modifier.padding(start = 20.dp)
                )

            }

            //End Row
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = "The first cryptocurrency was bitcoin, which was first released as open-source software in 2009. As of June 2023, there were more than 25,000 other cryptocurrencies in the marketplace, of which more than 40 had a market capitalization exceeding \$1 billion.[10] As of April 2025, the cryptocurrency market capitalization was already estimated at \$2.76 trillion.[11]",
                fontSize = 20.sp,
                modifier = Modifier.padding(start = 20.dp)
            )


        }
        Spacer(modifier = Modifier.height(20.dp))


        //Row
        Row(
            modifier = Modifier.verticalScroll(rememberScrollState()),
        ) {
            Column() {
                Image(
                    painter = painterResource(R.drawable.pdf1),
                    contentDescription = "",
                    modifier = Modifier
                        .height(60.dp)
                        .width(60.dp),

                    )

                Text(
                    text = "Layout Docs",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                )
                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = "PDF . 15MB",
                    fontSize = 13.sp,

                    )
            }

            Spacer(modifier = Modifier.width(20.dp))

            Column() {
                Image(
                    painter = painterResource(R.drawable.pdf2),
                    contentDescription = "",
                    modifier = Modifier
                        .height(60.dp)
                        .width(60.dp),

                    )

                Text(
                    text = "Presentation",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Left
                )
                Spacer(modifier = Modifier.height(5.dp))
                Text(
                    text = "MOV . 4GB",
                    fontSize = 13.sp,
                    textAlign = TextAlign.Right

                )

            }

            Spacer(modifier = Modifier.width(20.dp))

            Column() {
                Image(
                    painter = painterResource(R.drawable.pdf3),
                    contentDescription = "",
                    modifier = Modifier
                        .height(60.dp)
                        .width(60.dp),

                    )

                Text(
                    text = "All Assets",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                )
                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = "ZIP . 10MB",
                    fontSize = 13.sp,

                    )


            }


        }
        //End of 1st Row


        Spacer(modifier = Modifier.height(20.dp))



        Row(
            modifier = Modifier.verticalScroll(rememberScrollState()),
        ) {
            Column() {
                Image(
                    painter = painterResource(R.drawable.pdfm1),
                    contentDescription = "",
                    modifier = Modifier
                        .height(60.dp)
                        .width(60.dp),

                    )

                Text(
                    text = "Layout Docs",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                )
                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = "WAV . 10MB",
                    fontSize = 13.sp,

                    )
            }

            Spacer(modifier = Modifier.width(20.dp))

            Column() {
                Image(
                    painter = painterResource(R.drawable.pdfm2),
                    contentDescription = "",
                    modifier = Modifier
                        .height(60.dp)
                        .width(60.dp),

                    )

                Text(
                    text = "Presentation",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Left
                )
                Spacer(modifier = Modifier.height(5.dp))
                Text(
                    text = "XLS . 10MB",
                    fontSize = 13.sp,
                    textAlign = TextAlign.Right

                )

            }

            Spacer(modifier = Modifier.width(20.dp))

            Column() {
                Image(
                    painter = painterResource(R.drawable.pdfm3),
                    contentDescription = "",
                    modifier = Modifier
                        .height(60.dp)
                        .width(60.dp),

                    )

                Text(
                    text = "All Assets",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                )
                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = "DOCX . 10MB",
                    fontSize = 13.sp,

                    )


            }


        }
        //End of 2nd Row

    }
}



@Preview(showBackground = true)
@Composable
fun DashboardScreen2Preview(){
    DashboardScreen2(rememberNavController())

}