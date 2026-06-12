package edu.uph.m24si1.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import edu.uph.m24si1.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                val navController = rememberNavController()
                Scaffold() { innerPadding ->
                AppNavigation(
                    navController = navController,
                    modifier = Modifier.padding(innerPadding)
                )
                }
            }
        }
    }
}

@Composable
fun AppNavigation(
    navController: NavHostController,
    modifier: Modifier = Modifier
){
    NavHost(
        navController = navController,
        startDestination = "home",
        modifier = modifier
    ) {
        composable("home") {
            HomePage(navController, modifier)
        }
        composable("lingkaran") {
            HalamanLingkaran(navController)
        }
        composable("segitiga") {
            HalamanSegitiga()
        }
        composable("persegi") {
            HalamanPersegi(navController)
        }
    }
}

@Composable
fun HomePage(navController: NavHostController, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
        ) {
//            Box(
//                modifier = Modifier
//                    .fillMaxSize(),
//                    contentAlignment = Alignment.Center
//            ) {
//                Text("Aplikasi Hitung Luas")
//            }
            Image(
                painter = painterResource(id = R.drawable.banner),
                contentDescription = "Banner",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop

            )
        }
        Spacer(
            modifier = Modifier
                .height(24.dp)
        )
        Button(
            modifier = Modifier
                .fillMaxWidth(),
            onClick = {
                navController.navigate("lingkaran")
            }
        ) {
            Text("Lingkaran")
        }
        Button (
            modifier = Modifier
                .fillMaxWidth(),
            onClick = {
                navController.navigate("segitiga")
            }
        ) {
            Text("Segitiga")
        }
        Button(
            modifier = Modifier
                .fillMaxWidth(),
            onClick = {
                navController.navigate("persegi")
            }
        ) {
            Text("Persegi")
        }
        Button(
            modifier = Modifier
                .fillMaxWidth(),
            onClick = {}
        ) {
            Text("Keluar")
        }

        Spacer(modifier = Modifier.weight(1f))
        Text("Created By Qiura")
    }

}