package com.example.vajrax

import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.OptIn
import androidx.camera.core.ExperimentalGetImage
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.vajrax.ui.theme.VajraXTheme
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.vajrax.ui.screens.CameraPermissionWrapper
import com.example.vajrax.ui.screens.CameraRecorderScreen
import com.example.vajrax.ui.screens.HomeScreen
import com.example.vajrax.viewmodel.VajraXViewModel
import androidx.compose.runtime.getValue //MAKE SURE TO IMPORT THIS DAMN GET VALUE
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.example.vajrax.ui.screens.AnalysisScreen
import java.io.File


//import com.example.vajrax.ui.screens.AnalysisScreen
//import com.example.vajrax.ui.screens.HistoryScreen
//import com.example.vajrax.ui.screens.DashboardScreen
//import com.example.vajrax.ui.screens.LoginScreen


class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalGetImage::class)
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
                                navController = navController,
                                onStartAnalysis = { sessionId ->
                                    navController.navigate("analysis/Pushups/$sessionId")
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
                        composable(
                            "analysis/{exerciseName}/{sessionId}?videoPath={videoPath}",
                            arguments = listOf(
                                navArgument("exerciseName") { type = NavType.StringType },
                                navArgument("sessionId") { type = NavType.StringType },
                                navArgument("videoPath") { type = NavType.StringType; nullable = true }
                            )
                        ) { backStackEntry ->
                            val exerciseName = backStackEntry.arguments?.getString("exerciseName") ?: "Unknown"
                            val sessionId = backStackEntry.arguments?.getString("sessionId") ?: "0"
                            val videoPath = backStackEntry.arguments?.getString("videoPath")

                            AnalysisScreen(
                                exerciseName = exerciseName,
                                sessionId = sessionId,
                                videoPath = videoPath,
                                onBackClick = { navController.popBackStack() },
                                viewModel = androidx.lifecycle.viewmodel.compose.viewModel()
                            )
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

                        composable("camera") {
                            val vm: VajraXViewModel = viewModel()
                            val uploadResponse by vm.uploadResponse.observeAsState()

                            // 🔹 Store the last recorded file across recompositions
                            var lastRecordedFile by remember { mutableStateOf<File?>(null) }

                            CameraPermissionWrapper(
                                navController = navController,
                                onBackClick = { navController.popBackStack() },
                                onVideoRecorded = { file ->
                                    lastRecordedFile = file              // keep reference
                                    vm.setLastVideoPath(file.absolutePath) // 👈 now it's used
                                    vm.uploadAndAnalyze(file) // uploads & sets uploadResponse
                                }
                            )

                            // ✅ When backend returns sessionId, navigate to analysis
                            uploadResponse?.let { response ->
                                val sessionId = response.session_id
                                val file = lastRecordedFile             // get stored file
                                if (sessionId.isNotBlank()) {
                                    navController.navigate(
                                        "analysis/Pushups/$sessionId?videoPath=${Uri.encode(file?.absolutePath)}"

                                    ) {
                                        launchSingleTop = true
                                    }
                                    vm.clearUploadResponse() // 🔹 Add this function in your ViewModel
                                    lastRecordedFile = null             // clear after use


                                }
                            }
                        }



                    }
                }
            }
        }
    }
}

@Composable fun HistoryScreen(onSessionClick: (String) -> Unit) { Text("📜 History Screen") }
@Composable fun DashboardScreen() { Text("📈 Dashboard Screen") }
@Composable fun LoginScreen() { Text("🔐 Login Screen") }


