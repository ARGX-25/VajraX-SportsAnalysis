package com.example.vajrax.repositories

import com.example.vajrax.models.InsightsResponse
import com.example.vajrax.models.MetricsResponse
import com.example.vajrax.models.PromptRequest
import com.example.vajrax.models.UploadResponse
import okhttp3.ResponseBody
import java.io.File

class VajraXRepository(api1: VajraXApi) {
    private val api = RetrofitClient.api

    suspend fun uploadVideo(video: File): UploadResponse? {
        return try {
            val response = api.uploadVideo(video)
            if (response.isSuccessful) {
                response.body()
            } else {
                null
            }
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    suspend fun getMetrics(sessionId: String): MetricsResponse? {
        return try {
            val response = api.getMetrics(sessionId)
            if (response.isSuccessful) {
                response.body()
            } else {
                null
            }
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    suspend fun downloadCsv(sessionId: String): ResponseBody? {
        return try {
            val response = api.downloadCsv(sessionId)
            if (response.isSuccessful) {
                response.body()
            } else {
                null
            }
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    suspend fun getInsights(sessionId: String, prompt: String): InsightsResponse? {
        return try {
            val response = api.getInsights(sessionId, PromptRequest(prompt))
            if (response.isSuccessful) {
                response.body()
            } else {
                null
            }
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

}