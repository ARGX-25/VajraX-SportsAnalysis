package com.example.vajrax.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import com.example.vajrax.R
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.vajrax.data.SportsData
import com.example.vajrax.ui.theme.Black
import com.example.vajrax.ui.theme.BlueDark
import com.example.vajrax.ui.theme.BlueLight
import com.example.vajrax.ui.theme.BlueMedium
import com.example.vajrax.ui.theme.GradientBlue
import com.example.vajrax.ui.theme.GradientGreen
import com.example.vajrax.ui.theme.GrayDark
import com.example.vajrax.ui.theme.GreenPrimary
import com.example.vajrax.ui.theme.White


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onStartAnalysis: (String) -> Unit,
    onHistoryClick: () -> Unit,
    onDashboardClick: () -> Unit,
    onLoginClick: () -> Unit
) {
    var selectedSport by remember { mutableStateOf("Choose Your Sport") }
    var selectedRole by remember { mutableStateOf("Select Role") }
    var selectedPractice by remember { mutableStateOf("Select Practice") }
    var selectedExercise by remember { mutableStateOf("Select Exercise") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceEvenly,

                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_launcher_foreground),
                            contentDescription = "Logo",
                            tint = GreenPrimary,
                            modifier = Modifier.size(28.dp)
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = "VajraX",
                            style = MaterialTheme.typography.titleLarge,
                            color = White
                        )
                    }
                },
                actions = {
                    Button(
                        onClick = onHistoryClick,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = GreenPrimary,
                            contentColor = Black
                        ),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.padding(end = 42.dp)
                    ) {
                        Text("History")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = BlueDark
                )
            )
        },
        containerColor = BlueDark
    ) { innerPadding ->
        // Gradient background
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
                modifier = Modifier
                    .offset(y = 32.dp)
                    .fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(32.dp)
            ) {
                // Progress Card
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth().padding(start = 36.dp, end = 36.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = BlueDark),
                        elevation = CardDefaults.cardElevation(8.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Text("Check Your Progress", style = MaterialTheme.typography.titleMedium, color = White)
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(120.dp)
                                    .background(Color(0xFF0E1E25), RoundedCornerShape(12.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("📈 Chart preview (placeholder)", color = Color.Gray)
                            }

                        }
                    }
                }

                // Training Card
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth().padding(start = 36.dp, end = 36.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = BlueDark),
                        elevation = CardDefaults.cardElevation(8.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Text("Training", style = MaterialTheme.typography.titleMedium, color = White)

                            DropdownSelector(options = SportsData.sportsList, selected = selectedSport) {
                                selectedSport = it
                            }
                            DropdownSelector(listOf("Striker", "Bowler", "Goalkeeper"), selectedRole) {
                                selectedRole = it
                            }
                            DropdownSelector(listOf("Dribbling", "Batting", "Serving"), selectedPractice) {
                                selectedPractice = it
                            }

                            Row(horizontalArrangement = Arrangement.SpaceBetween,
                                modifier = Modifier
                                    .padding(top = 32.dp, bottom = 24.dp, start = 8.dp, end = 8.dp )
                                    .fillMaxWidth()
                            ) {
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(24.dp)
                                ){
                                    IconButton(onClick = { /* TODO Camera */ },
                                        modifier = Modifier
                                            .size(36.dp)
                                            .background(
                                                color = GreenPrimary,
                                                shape = RoundedCornerShape(10.dp)
                                            )
                                    ) {
                                        Icon(
                                            painter = painterResource(id = R.drawable.lucide_camera),
                                            contentDescription = "Camera",
                                            tint = BlueDark
                                        )
                                    }
                                    IconButton(onClick = { /* TODO Gallery */ },
                                        modifier = Modifier
                                            .size(36.dp)
                                            .background(
                                                color = GreenPrimary,
                                                shape = RoundedCornerShape(10.dp)
                                            )
                                    ) {
                                        Icon(
                                            painter = painterResource(id = R.drawable.photos),
                                            contentDescription = "Photos",
                                            tint = BlueDark
                                        )
                                    }
                                }

                                Button(
                                    onClick = { onStartAnalysis("session_training") },
                                    colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
                                    modifier = Modifier.width(152.dp).height(45.dp).offset(y = (-4).dp),
                                    shape = RoundedCornerShape(10.dp)
                                ) {
                                    Text(
                                        "Start Analysis",
                                        color = BlueDark,
                                        style = TextStyle(
                                            fontSize = 15.sp,
                                            fontWeight = FontWeight.Bold,
                                            letterSpacing = 0.5.sp
                                        )
                                    )
                                }
                            }
                        }
                    }
                }

                // Fitness Card
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth().padding(start = 36.dp, end = 36.dp),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = BlueDark),
                        elevation = CardDefaults.cardElevation(8.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Text("Fitness", style = MaterialTheme.typography.titleMedium, color = White)

                            DropdownSelector(
                                listOf("Pushups", "Pullups", "Situps", "Jumping Jacks"),
                                selectedExercise
                            ) {
                                selectedExercise = it
                            }

                            Row(horizontalArrangement = Arrangement.SpaceBetween,
                                modifier = Modifier
                                    .padding(top = 32.dp, bottom = 24.dp, start = 8.dp, end = 8.dp )
                                    .fillMaxWidth()
                            ) {
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(24.dp)
                                ){
                                    IconButton(onClick = { /* TODO Camera */ },
                                        modifier = Modifier
                                            .size(36.dp)
                                            .background(
                                                color = GreenPrimary,
                                                shape = RoundedCornerShape(10.dp)
                                            )
                                    ) {
                                        Icon(
                                            painter = painterResource(id = R.drawable.lucide_camera),
                                            contentDescription = "Camera",
                                            tint = BlueDark
                                        )
                                    }
                                    IconButton(onClick = { /* TODO Gallery */ },
                                        modifier = Modifier
                                            .size(36.dp)
                                            .background(
                                                color = GreenPrimary,
                                                shape = RoundedCornerShape(10.dp)
                                            )
                                    ) {
                                        Icon(
                                            painter = painterResource(id = R.drawable.photos),
                                            contentDescription = "Photos",
                                            tint = BlueDark
                                        )
                                    }
                                }

                                Button(
                                    onClick = { onStartAnalysis("session_training") },
                                    colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
                                    modifier = Modifier.width(152.dp).height(45.dp).offset(y = (-4).dp),
                                    shape = RoundedCornerShape(10.dp)
                                ) {
                                    Text(
                                        "Start Analysis",
                                        color = BlueDark,
                                        style = TextStyle(
                                            fontSize = 15.sp,
                                            fontWeight = FontWeight.Bold,
                                            letterSpacing = 0.5.sp
                                        )
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DropdownSelector(
    options: List<String>,
    selected: String,
    onSelected: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded }
    ) {
        OutlinedTextField(
            value = selected,
            onValueChange = {},
            readOnly = true,
            trailingIcon = {
                Icon(
                    painter = painterResource(id = R.drawable.arrow_down),
                    contentDescription = "Dropdown Arrow",
                    tint = White
                )
            },
            modifier = Modifier
                .menuAnchor()
                .height(42.dp)
                .fillMaxWidth(),
            shape = RoundedCornerShape(15.dp),
            colors =TextFieldDefaults.colors(
                focusedTextColor = White,
                unfocusedTextColor = White,

                focusedContainerColor = Color.Transparent,
                unfocusedContainerColor = Color.Transparent,

                focusedIndicatorColor = GrayDark, // border when focused
                unfocusedIndicatorColor = GrayDark,   // border when idle

                focusedTrailingIconColor = White,
                unfocusedTrailingIconColor = White,

                ),
            textStyle = TextStyle(
                fontSize = 10.sp,
                color = White
            )
        )
        ExposedDropdownMenu(expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier
                .background(color = BlueMedium)
                .clip(RoundedCornerShape(20.dp))
        ) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = { Text(option, color = White) },

                    onClick = {
                        onSelected(option)
                        expanded = false
                    },
                    modifier = Modifier
                        .background(color = Color.Transparent)
                )
            }
        }
    }
}

