package com.example.vajrax.ui.screens

import android.widget.MediaController
import android.widget.VideoView
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.vajrax.ui.theme.*
import com.example.vajrax.viewmodel.VajraXViewModel
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.viewinterop.AndroidView
import com.example.vajrax.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AnalysisScreen(
    exerciseName: String,
    sessionId: String,
    onBackClick: () -> Unit,
    videoPath: String?,   // ✅ new
    viewModel: VajraXViewModel = viewModel()
) {
    val metrics by viewModel.metrics.observeAsState()
    val insights by viewModel.insights.observeAsState()
    var userPrompt by remember { mutableStateOf("") }

    val previewUri by viewModel.previewUri.observeAsState()


    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(exerciseName, color = White) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(painter = painterResource(id = R.drawable.backarrow),
                            contentDescription = "Back",
                            tint = White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = BlueDark)
            )
        },
        containerColor = BlueDark
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(GradientGreen, GradientBlue),
                        startY = 100f,
                        endY = 700f
                    )
                )
                .padding(innerPadding)
        ) {
            LazyColumn(
                modifier = Modifier.padding(start = 42.dp, end = 42.dp, top = 42.dp),
                verticalArrangement = Arrangement.spacedBy(32.dp)
            ) {

                // Video Playback Placeholder
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = BlueDark),
                        elevation = CardDefaults.cardElevation(8.dp)
                    ) {
                        if (!videoPath.isNullOrBlank()) {
                            AndroidView(
                                modifier = Modifier.fillMaxSize(),
                                factory = { ctx ->
                                    VideoView(ctx).apply {
                                        setVideoURI(previewUri) //To play Video from Gallary
                                        setMediaController(MediaController(ctx).also {
                                            it.setAnchorView(this)
                                        })
                                        start()
                                    }
                                }
                            )
                        } else {
                            Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                                Text("📹 No video available", color = Color.Gray)
                            }
                        }
                    }
                }

                // Live Evaluation
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = BlueDark),
                        elevation = CardDefaults.cardElevation(8.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("Live Evaluation", color = White, fontSize = 18.sp)

                            Spacer(Modifier.height(12.dp))
                            Text("Reps/Time: ${metrics?.count ?: 0}", color = White)
                            Text("Elbow Angle: ${metrics?.elbow_angle ?: 0}", color = White)
                            Text("Hip Angle: ${metrics?.hip_angle ?: 0}", color = White)
                            Text("Feedback: ${metrics?.feedback ?: ""}", color = White)
                        }
                    }
                }

                // Overall Performance (Radar Chart placeholder)
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = BlueDark),
                        elevation = CardDefaults.cardElevation(8.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text("Overall Performance", color = White, fontSize = 18.sp)
                            Spacer(Modifier.height(16.dp))

                            // TODO: Insert RadarChart Composable
                            Box(
                                modifier = Modifier
                                    .size(200.dp)
                                    .background(Color(0xFF0E1E25), RoundedCornerShape(100.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("Radar Chart", color = Color.Gray)
                            }
                        }
                    }
                }

                // AI Insights
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = BlueDark),
                        elevation = CardDefaults.cardElevation(8.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("AI Insights", color = White, fontSize = 18.sp)
                            Spacer(Modifier.height(12.dp))

                            Text(insights ?: "Waiting for insights...", color = White)

                            Spacer(Modifier.height(16.dp))

                            OutlinedTextField(
                                value = userPrompt,
                                onValueChange = { userPrompt = it },
                                modifier = Modifier.fillMaxWidth(),
                                placeholder = { Text("Ask AI...", color = GrayDark) },
                                colors = TextFieldDefaults.colors(
                                    focusedTextColor = White,
                                    unfocusedTextColor = White,
                                    focusedContainerColor = Color.Transparent,
                                    unfocusedContainerColor = Color.Transparent,
                                    focusedIndicatorColor = GrayDark,
                                    unfocusedIndicatorColor = GrayDark
                                )
                            )

                            Spacer(Modifier.height(8.dp))

                            Button(
                                onClick = { viewModel.fetchInsights(sessionId, userPrompt) },
                                colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
                                modifier = Modifier.align(Alignment.End),
                                shape = RoundedCornerShape(10.dp)
                            ) {
                                Text("Send", color = BlueDark)
                            }
                        }
                    }
                }
            }
        }
    }
}


