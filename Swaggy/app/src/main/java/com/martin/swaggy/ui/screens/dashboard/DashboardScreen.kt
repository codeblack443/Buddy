import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.MailOutline
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FabPosition
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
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
import com.martin.swaggy.navigation.ROOT_INTENT
import com.martin.swaggy.ui.theme.newVelvet
import com.martin.swaggy.ui.theme.newblue

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(navController: NavController) {

    //Scaffold

    var selectedIndex by remember { mutableStateOf(1) }

    Scaffold(
        //TopBar
        topBar = {

        },

        //BottomBar
        bottomBar = {
            NavigationBar(
                containerColor = newblue
            ) {
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                    label = { Text("Homepage") },
                    selected = selectedIndex == 0,
                    onClick = {
                        selectedIndex = 0
                        //navController.navigate(ROUT_HOME)
                    }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Favorite, contentDescription = "Favorites") },
                    label = { Text("Favorites") },
                    selected = selectedIndex == 1,
                    onClick = {
                        selectedIndex = 1
                        // navController.navigate(ROUT_HOME)
                    }
                )


            }
        },

        //FloatingActionButton
        floatingActionButton = {
            FloatingActionButton(
                onClick = { /* Add action */ },
                containerColor = newblue,
                modifier = Modifier.offset(y = 40.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add")
            }
        },
        floatingActionButtonPosition = FabPosition.Center,
        content = { paddingValues ->
            Column(
                modifier = Modifier
                    .padding(paddingValues)
                    .fillMaxSize()
            ) {


                Spacer(modifier = Modifier.height(10.dp))










                Spacer(modifier = Modifier.height(10.dp))


                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Hi Samantha",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(start = 16.dp),

                    )
                Spacer(modifier = Modifier.height(10.dp))
                Text(text = "Here are your projects")

                Spacer(modifier = Modifier.height(10.dp))

                //Row
                Row(
                    modifier = Modifier
                        .padding(start = 20.dp)
                        .horizontalScroll(rememberScrollState())
                ) {

                }

                //Card

                Card(
                    onClick = {},
                    modifier = Modifier.width(200.dp).height(250.dp),
                    elevation = CardDefaults.elevatedCardElevation(5.dp),
                    //colors = CardDefaults.cardColors(newVelvet)
                ) {
                    Column {

                        Image(
                            painter = painterResource(R.drawable.btc),
                            contentDescription = "black",
                            modifier = Modifier.fillMaxWidth().height(150.dp),
                            contentScale = ContentScale.FillWidth

                        )


                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = "Crypto Currency landing page",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold

                        )
                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = "12 ticks",
                            fontSize = 15.sp,


                            )

                    }

                }


                //End of Card
                Spacer(modifier = Modifier.width(10.dp))

                //Card


                Card(
                    onClick = {},
                    modifier = Modifier.width(200.dp).height(250.dp),
                    elevation = CardDefaults.elevatedCardElevation(5.dp),
                    //colors = CardDefaults.cardColors(newVelvet)
                ) {
                    Column {

                        Image(
                            painter = painterResource(R.drawable.money),
                            contentDescription = "black",
                            modifier = Modifier.fillMaxWidth().height(150.dp),
                            contentScale = ContentScale.FillWidth

                        )
                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = "Statistics Dashboard",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold

                        )
                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = "12 ticks",
                            fontSize = 15.sp,


                            )

                    }

                }


                //End of Card
                Spacer(modifier = Modifier.width(10.dp))
                //Card

                Card(
                    onClick = {},
                    modifier = Modifier.width(200.dp).height(250.dp),
                    elevation = CardDefaults.elevatedCardElevation(5.dp),
                    //colors = CardDefaults.cardColors(newVelvet)
                ) {
                    Column {

                        Image(
                            painter = painterResource(R.drawable.itm),
                            contentDescription = "black",
                            modifier = Modifier.fillMaxWidth().height(150.dp),
                            contentScale = ContentScale.FillWidth

                        )
                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = "Money printing page ",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold

                        )
                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = "foreseer",
                            fontSize = 15.sp,


                            )

                    }

                }


                //End of Card


            }


            //End of Row

            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = "Personal Tasks",
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp

            )


            Button(
                onClick = {


                },
                colors = ButtonDefaults.buttonColors(newVelvet),
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp)

            ) {
                Icon(
                    imageVector = Icons.Default.MailOutline,
                    contentDescription = "Search Icon"
                )
                Spacer(modifier = Modifier.width(18.dp))

                Text(text = "NDA Review for website project")


            }
            Spacer(modifier = Modifier.width(18.dp))

            Button(
                onClick = {},
                colors = ButtonDefaults.buttonColors(containerColor = newblue),
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp)

            ) {

                Icon(
                    imageVector = Icons.Default.AccountBox,
                    contentDescription = ""
                )
                Spacer(modifier = Modifier.width(18.dp))

                Text(text = "Email Reply for Green Project")


            }


        },

        )

    //End of scaffold


}

@Preview
@Composable
fun DashboardScreenPreview(){
    DashboardScreen(rememberNavController())

}