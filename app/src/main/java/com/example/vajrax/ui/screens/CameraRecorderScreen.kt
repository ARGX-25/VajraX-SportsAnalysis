package com.example.vajrax.ui.screens

import androidx.camera.core.CameraSelector
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.video.FileOutputOptions
import androidx.camera.video.Quality
import androidx.camera.video.QualitySelector
import androidx.camera.video.Recorder
import androidx.camera.video.Recording
import androidx.camera.video.VideoCapture
import androidx.camera.video.VideoRecordEvent
import androidx.camera.view.PreviewView
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.example.vajrax.R
import com.example.vajrax.ui.theme.BlueDark
import com.example.vajrax.ui.theme.GreenPrimary
import com.example.vajrax.ui.theme.White
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState
import java.io.File
import android.Manifest
import android.net.Uri
import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.TextButton
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.vajrax.ui.theme.Black
import com.google.accompanist.permissions.*


@OptIn(ExperimentalMaterial3Api::class)
@androidx.camera.core.ExperimentalGetImage
@Composable
fun CameraRecorderScreen(
    navController: NavController,
    onBackClick: () -> Unit,
    onVideoRecorded: (File) -> Unit
) {
    var recording: Recording? by remember { mutableStateOf(null) }

    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current

    var isRecording by remember { mutableStateOf(false) }

    var videoCapture: VideoCapture<Recorder>? by remember { mutableStateOf(null) }

    val outputDirectory = context.cacheDir // or custom app folder
    val fileName = "session_${System.currentTimeMillis()}.mp4"
    val videoFile = File(outputDirectory, fileName)

    // Camera preview setup
    val previewView = remember { PreviewView(context) }

    var lastRecordedFile by remember { mutableStateOf<File?>(null) }


    LaunchedEffect(Unit) {
        val cameraProvider = ProcessCameraProvider.getInstance(context).get()
        val preview = Preview.Builder().build().also {
            it.setSurfaceProvider(previewView.surfaceProvider)
        }

        val recorder = Recorder.Builder()
            .setQualitySelector(QualitySelector.from(Quality.HD))
            .build()

        videoCapture = VideoCapture.withOutput(recorder)

        try {
            cameraProvider.unbindAll()
            cameraProvider.bindToLifecycle(
                lifecycleOwner,
                CameraSelector.DEFAULT_BACK_CAMERA,
                preview,
                videoCapture
            )

            Log.d("VAJRAX_DEBUG", "Camera: Successfully initialized and bound to lifecycle")

        } catch (exc: Exception) {
            exc.printStackTrace()

            Log.e("VAJRAX_DEBUG", "Camera: Failed to initialize", exc)

        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(
                    text = "Record",
                    color = White,
                    fontSize = 20.sp,                // ✅ change text size
                    fontWeight = FontWeight.Bold     // ✅ change text weight
                ) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(painter = painterResource(id = R.drawable.backarrow),
                            contentDescription = "Back",
                            tint = White
                        )
                    }
                },
                actions = {
                    Button(
                        onClick = {
                            navController.navigate(
                                "analysis/Pushups/123?videoPath=${Uri.encode("")}" // sample params
                            )
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = GreenPrimary,
                            contentColor = Black
                        ),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.padding(end = 42.dp).height(32.dp)
                    ) {
                        Text(
                            text = "Analysis",
                            fontSize = 12.sp
                        )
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
                .padding(innerPadding)
        ) {
            AndroidView(
                factory = { previewView },
                modifier = Modifier.fillMaxSize()
            )


            // Record button
            Button(
                onClick = {

                    if (isRecording) {
                        // Stop recording

                        Log.d("VAJRAX_DEBUG", "Camera: Stopping recording…")

                        recording?.stop()
                        isRecording = false
                        lastRecordedFile = videoFile   // ✅ update after stopping
                    } else {
                        // Start recording

                        Log.d("VAJRAX_DEBUG", "Camera: Starting recording to ${videoFile.name}")

                        val outputOptions = FileOutputOptions.Builder(videoFile).build()

                        recording = videoCapture?.output
                            ?.prepareRecording(context, outputOptions)
                            ?.start(ContextCompat.getMainExecutor(context)) { event ->
                                if (event is VideoRecordEvent.Finalize) {
                                    isRecording = false

                                    Log.d("VAJRAX_DEBUG", "Camera: Recording finalized, file=${videoFile.name}")

                                    lastRecordedFile = videoFile  // ✅ update after finalize
                                    onVideoRecorded(videoFile)    // send to AnalysisScreen
                                }
                            }

                        isRecording = true
                    }
                },
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 32.dp)
                    .size(80.dp),
                shape = CircleShape,
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isRecording) Color.Red else GreenPrimary
                )
            ) {}
        }
    }
}

@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun CameraPermissionWrapper(
    navController: NavController,
    onBackClick: () -> Unit,
    onVideoRecorded: (File) -> Unit
) {
    val cameraPermission = rememberPermissionState(Manifest.permission.CAMERA)

    LaunchedEffect(Unit) {
        if (!cameraPermission.status.isGranted) {
            cameraPermission.launchPermissionRequest()
        }
    }

    when {
        cameraPermission.status.isGranted -> {
            // ✅ Permission granted → show the camera screen
            CameraRecorderScreen(
                navController = navController,
                onBackClick = onBackClick,
                onVideoRecorded = onVideoRecorded
            )
        }
        cameraPermission.status.shouldShowRationale -> {
            // ❌ User denied before → show rationale
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("Camera permission is needed to record exercise videos.", color = Color.White)
            }
        }
        else -> {
            // ❌ Waiting for user action → fallback message
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("Requesting camera permission...", color = Color.White)
            }
        }
    }
}

