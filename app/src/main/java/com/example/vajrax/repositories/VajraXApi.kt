package com.example.vajrax.repositories

import com.example.vajrax.models.*
import okhttp3.MultipartBody
import okhttp3.ResponseBody
import retrofit2.Response
import retrofit2.http.*
import java.io.File

interface VajraXApi {
    @Multipart
    @POST("/analyze")
    suspend fun uploadVideo(
        @Part video: MultipartBody.Part //Make sure the key matches (Video)
    ): Response<UploadResponse>

    @GET("/metrics/{sessionId}")
    suspend fun getMetrics(
        @Path("sessionId") sessionId: String
    ): Response<MetricsResponse>

    @GET("/download/{sessionId}")
    suspend fun downloadCsv(
        @Path("sessionId") sessionId: String
    ): Response<ResponseBody>

    @POST("/insights/{sessionId}")
    suspend fun getInsights(
        @Path("sessionId") sessionId: String,
        @Body prompt: PromptRequest
    ): Response<InsightsResponse>
}
