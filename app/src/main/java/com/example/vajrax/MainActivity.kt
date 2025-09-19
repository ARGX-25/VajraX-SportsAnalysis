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
import com.example.vajrax.ui.screens.AnalysisScreen
import com.example.vajrax.ui.screens.HistoryScreen
import com.example.vajrax.ui.screens.DashboardScreen
import com.example.vajrax.ui.screens.LoginScreen


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            VajraXTheme {


                }
            }
        }
    }
}

