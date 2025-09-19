package com.example.vajrax

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.vajrax.ui.theme.VajraXTheme
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.vajrax.ui.screens.HomeScreen
//import com.example.vajrax.ui.screens.AnalysisScreen
//import com.example.vajrax.ui.screens.HistoryScreen
//import com.example.vajrax.ui.screens.DashboardScreen
//import com.example.vajrax.ui.screens.LoginScreen


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            VajraXTheme(

            ) {
                val navController = rememberNavController()

                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = "home",
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        // Home Screen
                        composable("home") {
                            HomeScreen(
                                onStartAnalysis = { sessionId ->
                                    navController.navigate("analysis/$sessionId")
                                },
                                onHistoryClick = {
                                    navController.navigate("history")
                                },
                                onDashboardClick = {
                                    navController.navigate("dashboard")
                                },
                                onLoginClick = {
                                    navController.navigate("login")
                                }
                            )
                        }

                        // Analysis Screen
                        composable("analysis/{sessionId}") { backStackEntry ->
                            val sessionId = backStackEntry.arguments?.getString("sessionId") ?: "0"
                            AnalysisScreen(sessionId = sessionId)
                        }

                        // History Screen
                        composable("history") {
                            HistoryScreen(onSessionClick = { sessionId ->
                                navController.navigate("analysis/$sessionId")
                            })
                        }

                        // Dashboard Screen
                        composable("dashboard") {
                            DashboardScreen()
                        }

                        // Login Screen
                        composable("login") {
                            LoginScreen()
                        }
                    }
                }
            }
        }
    }
}

@Composable fun AnalysisScreen(sessionId: String) { Text("📊 Analysis Screen for $sessionId") }
@Composable fun HistoryScreen(onSessionClick: (String) -> Unit) { Text("📜 History Screen") }
@Composable fun DashboardScreen() { Text("📈 Dashboard Screen") }
@Composable fun LoginScreen() { Text("🔐 Login Screen") }


