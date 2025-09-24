package com.example.it_storm_city

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.it_storm_city.ui.Navigation
import com.example.it_storm_city.ui.theme.IT_Storm_CityTheme
import com.example.it_storm_city.ui.WeatherScreen

class MainActivity : ComponentActivity() {
    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Surface(color = Color.Black) {
                val navController = rememberNavController()
                Scaffold(bottomBar = {
                    Navigation(navController)
                }) {
                    NavHost(navController = navController, startDestination = "Погода") {
                        composable("Погода") {
                            WeatherScreen()
                        }
                        composable("Новости") {
                            Text("Новости")
                        }
                        composable("Избранное") {
                            Text("Избранное")
                        }
                    }
                }
            }
        }
    }
}

