package com.example.voltadriver

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForwardIos
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.voltadriver.ui.theme.VoltaDriverTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            VoltaDriverTheme {

                val navController = rememberNavController()
                val licenseViewModel: LicenseViewModel = viewModel()

                NavHost(
                    navController = navController,
                    startDestination = "FirstScreen"
                ) {

                    composable("FirstScreen") {
                        FirstScreen(navController)
                    }

                    composable("SecondScreen") {
                        SecondScreen(
                            navController = navController,
                            viewModel = licenseViewModel
                        )
                    }

                    composable("ThirdScreen") {
                        ThirdScreen(
                            viewModel = licenseViewModel,
                            navController = navController
                        )
                    }
                }
            }
        }
    }
}
@Composable
fun FirstScreen(navcontroller:NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 100.dp)
    ) {
        Text(
            text = "Upload Your Documents to Get Started!",
            modifier = Modifier.padding(start = 20.dp, end = 30.dp),
           style = androidx.compose.ui.text.TextStyle(
                fontSize = 24.sp, fontWeight = FontWeight.Bold
            )
       )
        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "We need to check that you're really you. It helps us fight fraud and Keep your business secure.",
            modifier = Modifier.padding(start = 20.dp, end = 20.dp)
        )
        Spacer(modifier = Modifier.height(40.dp))

        Card(modifier = Modifier.fillMaxWidth()
            .height(150.dp).
            padding(start = 20.dp, end = 20.dp).clickable{navcontroller.navigate("SecondScreen")} ,  colors = CardDefaults.cardColors(
            containerColor = Color.White)
            , shape = RoundedCornerShape(16.dp)
            ,elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)

        ) {
            Row( modifier = Modifier
                .fillMaxSize()
                .padding(10.dp),
                verticalAlignment = Alignment.CenterVertically){
                Image(painterResource(id = R.drawable.license), contentDescription = "Upload Document" , modifier = Modifier.size(50.dp))

                Column( modifier = Modifier
                    .weight(1f)
                    .padding(start = 10.dp)) {
                Text(text = "Driving License", fontWeight = FontWeight.Bold, fontSize = 18.sp)

                    Text(text = "Please upload a copy of your driver License for Verification" , fontSize = 13.sp, modifier = Modifier.padding(end = 40.dp))



                }
                Icon(
                    imageVector = Icons.Filled.ArrowForwardIos,
                    contentDescription = "Go",
                    tint = Color.Gray,
                    modifier = Modifier.size(28.dp))
            }
         }


    }
}
@Preview(showBackground = true)
@Composable
fun PlainScreenPreview(){
       VoltaDriverTheme {
       FirstScreen(navcontroller = rememberNavController())
    }
}