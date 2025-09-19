package com.example.vajrax.models

data class MetricsResponse(
    val count: Int,
    val feedback: String,
    val elbow_angle: Int,
    val hip_angle: Int,
    val is_done: Boolean
)
