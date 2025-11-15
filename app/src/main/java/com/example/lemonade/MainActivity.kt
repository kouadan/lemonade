package com.example.lemonade

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.lemonade.ui.theme.LemonadeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LemonadeTheme {

                //gestion de la navigation
                val navigation = rememberNavController()

                NavHost(navController = navigation, startDestination = "firstStep") {
                    composable("firstStep") { FirstScreen(navigation) }
                    composable("secondStep") { SecondScreen(navigation) }
                    composable("thirdStep") { ThirdScreen(navigation) }
                    composable("fourthStep") { FourthScreen(navigation) }
                }
            }
        }
    }
}