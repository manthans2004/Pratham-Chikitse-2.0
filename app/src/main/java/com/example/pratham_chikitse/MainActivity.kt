package com.example.pratham_chikitse

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.pratham_chikitse.ui.DetailScreen
import com.example.pratham_chikitse.ui.HomeScreen
import com.example.pratham_chikitse.ui.HospitalFinderScreen
import com.example.pratham_chikitse.ui.theme.PrathamchikitseTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PrathamchikitseTheme {
                val navController = rememberNavController()
                NavHost(navController = navController, startDestination = "home") {
                    composable("home") { HomeScreen(navController) }
                    composable(
                        "detail/{emergencyId}",
                        arguments = listOf(navArgument("emergencyId") { defaultValue = "" })
                    ) { backStackEntry ->
                        val id = backStackEntry.arguments?.getString("emergencyId") ?: ""
                        DetailScreen(id, navController)
                    }
                    composable("hospitals") { HospitalFinderScreen(navController) }
                }
            }
        }
    }
}
