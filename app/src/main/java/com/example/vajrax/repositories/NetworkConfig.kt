package com.example.vajrax.repositories

object NetworkConfig {
    // Local backend (PC’s IP, replace with your own before demo)
    const val LOCAL_BASE_URL = "http://192.168.1.5:5000/"

    // Future cloud backend (AWS, Render, etc.)
    const val CLOUD_BASE_URL = "https://vajrax-api.example.com/"

    // Current mode (switch here easily)
    var useLocal = true

    fun getBaseUrl(): String {
        return if (useLocal) LOCAL_BASE_URL else CLOUD_BASE_URL
    }
}
