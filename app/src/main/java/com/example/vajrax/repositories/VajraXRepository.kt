package com.example.vajrax.repositories

import android.util.Log
import com.example.vajrax.models.InsightsResponse
import com.example.vajrax.models.MetricsResponse
import com.example.vajrax.models.PromptRequest
import com.example.vajrax.models.UploadResponse
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.ResponseBody
import java.io.File

class VajraXRepository(api1: VajraXApi) {
    private val api = RetrofitClient.api

    suspend fun uploadVideo(video: File): UploadResponse? {
        return try {
            val requestFile = video.asRequestBody("video/mp4".toMediaTypeOrNull())
            val body = MultipartBody.Part.createFormData("video", video.name, requestFile)

            Log.d("VAJRAX_DEBUG", "Repository: Uploading ${video.name}")

            val response = api.uploadVideo(body) // ✅ now sending MultipartBody.Part

            Log.d("VAJRAX_DEBUG", "Repository: Raw upload response=${response.code()} ${response.message()}")

            if (response.isSuccessful) {
                val result = response.body()

                Log.d("VAJRAX_DEBUG", "Repository: Upload succeeded -> $result")
                result

            } else {

                Log.e("VAJRAX_DEBUG", "Repository: Upload failed with code=${response.code()} body=${response.errorBody()?.string()}")

                null
            }
        } catch (e: Exception) {
            e.printStackTrace()

            Log.e("VAJRAX_DEBUG", "Repository: Exception during upload", e)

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