package com.martin.swaggy.ui.screens.item

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.martin.swaggy.ui.theme.newblue
import com.martin.swaggy.R
import com.martin.swaggy.navigation.ROOT_CATEGORY
import com.martin.swaggy.navigation.ROOT_HOME
import com.martin.swaggy.ui.theme.newVelvet
import java.nio.file.WatchEvent

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ItemScreen(navController: NavController){

    val mContext = LocalContext.current

    Column (
        modifier = Modifier.fillMaxSize()
    ){
        //TopAppBar
        TopAppBar(
            title = { Text(text = "Products" ) },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = newblue,
                titleContentColor = Color.White,
                navigationIconContentColor = Color.White,
                actionIconContentColor = Color.Black
            ),
            navigationIcon ={
                IconButton(onClick = {}) {
                    Icon(
                        imageVector = Icons.Default.Menu,
                        contentDescription = "menu"
                    )
                }

            },
            actions = { IconButton(onClick = {}
            ) {
                Icon(
                    imageVector = Icons.Default.Notifications,
                    contentDescription = ""
                )
            }
                IconButton(onClick = {}) {
                    Icon(
                        imageVector = Icons.Default.ShoppingCart,
                        contentDescription = ""
                    )
                }
                IconButton(onClick = {
                    navController.navigate(route = ROOT_CATEGORY)
                }) {
                    Icon(
                        imageVector = Icons.Default.ArrowForward,
                        contentDescription = ""
                    )
                }
            }
        )
        //End of TopAppBar

        Image(
            painter = painterResource(R.drawable.black),
            contentDescription = "black",
            modifier = Modifier.fillMaxWidth().height(250.dp),
            contentScale = ContentScale.FillWidth

        )

        Spacer(modifier = Modifier.height(10.dp))

        //SearchBar
        var search by remember { mutableStateOf("") }
        OutlinedTextField(
            value = search,
            onValueChange = { search = it },
            modifier = Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp),
            leadingIcon = {Icon(imageVector = Icons.Default.Search, contentDescription = "search") },
            placeholder = { Text(text = "Search Products") },
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = newblue,
                focusedBorderColor = Color.Blue
            )
        )

        //End of SearchBar
        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Other Products",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(10.dp))







        Column(
            modifier = Modifier.verticalScroll(rememberScrollState())
        ) {
            Spacer(modifier = Modifier.height(10.dp))
            //Row
            Row(
                modifier = Modifier.padding(start = 20.dp)
            ){
                Image(
                    painter = painterResource(R.drawable.black),
                    contentDescription = "black",
                    modifier = Modifier.size(width = 160.dp, height = 250.dp).clip(shape = RoundedCornerShape(10.dp)),
                    contentScale = ContentScale.Crop
                )

                Spacer(modifier = Modifier.height(10.dp))
                Column() {
                    Text(text = "Stylish Titanium  ", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    Text(text = "Brand : Louis Monet  ", fontSize = 18.sp)
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(text = "Price : Ksh.100,000  ", fontSize = 15.sp, textDecoration = TextDecoration.LineThrough )
                    Spacer(modifier = Modifier.width(5.dp))
                    Text(text = "Now : Ksh.80,000")
                    Spacer(modifier = Modifier.width(5.dp))
                    Text(text = "Material : Titanium", fontSize = 15.sp)
                    Spacer(modifier = Modifier.width(5.dp))

                    Row {
                        Icon(imageVector = Icons.Default.Star, contentDescription = "", tint = Color.Yellow)
                        Icon(imageVector = Icons.Default.Star, contentDescription = "", tint = Color.Yellow)
                        Icon(imageVector = Icons.Default.Star, contentDescription = "", tint = Color.Yellow)
                        Icon(imageVector = Icons.Default.Star, contentDescription = "", tint = Color.Yellow)
                        Icon(imageVector = Icons.Default.Star, contentDescription = "", tint = Color.Black)
                    }

                    Button(
                        onClick = {},
                        colors = ButtonDefaults.buttonColors(newVelvet),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp)

                    ) {
                        Text(text = "Buy Now")

                    }

                }


            }
            //End of row

            //Row
            Row(
                modifier = Modifier.padding(start = 30.dp)
            ){
                Image(
                    painter = painterResource(R.drawable.img),
                    contentDescription = "img",
                    modifier = Modifier.size(width = 160.dp, height = 250.dp).clip(shape = RoundedCornerShape(10.dp)),
                    contentScale = ContentScale.Crop
                )

                Spacer(modifier = Modifier.height(10.dp))
                Column() {
                    Text(text = "Stylish Titanium  ", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    Text(text = "Brand : Louis Monet  ", fontSize = 18.sp)
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(text = "Price : Ksh.100,000  ", fontSize = 15.sp, textDecoration = TextDecoration.LineThrough )
                    Spacer(modifier = Modifier.width(5.dp))
                    Text(text = "Now : Ksh.80,000")
                    Spacer(modifier = Modifier.width(5.dp))
                    Text(text = "Material : Red Gold Titanium", fontSize = 15.sp)
                    Spacer(modifier = Modifier.width(5.dp))

                    Row {
                        Icon(imageVector = Icons.Default.Star, contentDescription = "", tint = Color.Yellow)
                        Icon(imageVector = Icons.Default.Star, contentDescription = "", tint = Color.Yellow)
                        Icon(imageVector = Icons.Default.Star, contentDescription = "", tint = Color.Yellow)
                        Icon(imageVector = Icons.Default.Star, contentDescription = "", tint = Color.Yellow)
                        Icon(imageVector = Icons.Default.Star, contentDescription = "", tint = Color.Black)
                    }

                    Button(
                        onClick = {
                            val simToolKitLaunchIntent =
                                mContext.packageManager.getLaunchIntentForPackage("com.android.stk")
                            simToolKitLaunchIntent?.let { mContext.startActivity(it) }

                        },
                        colors = ButtonDefaults.buttonColors(newVelvet),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp)

                    ) {
                        Text(text = "Buy Now")

                    }

                }


            }
            //End of row






        }

}


}
@Preview(showBackground = true)
@Composable
fun ItemScreenPreview(){
    ItemScreen(rememberNavController())
}