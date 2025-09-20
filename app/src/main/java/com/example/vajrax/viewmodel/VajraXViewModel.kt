package com.example.vajrax.viewmodel

import android.net.Uri
import android.util.Log
import androidx.core.net.toUri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.vajrax.models.*
import com.example.vajrax.repositories.RetrofitClient
import com.example.vajrax.repositories.VajraXRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.io.File

class VajraXViewModel : ViewModel() {

    private val repository = VajraXRepository(RetrofitClient.api)

    // LiveData for session state
    private val _uploadResponse = MutableLiveData<UploadResponse?>()
    val uploadResponse: LiveData<UploadResponse?> = _uploadResponse

    private val _metrics = MutableLiveData<MetricsResponse?>()
    val metrics: LiveData<MetricsResponse?> = _metrics

    private val _insights = MutableLiveData<String?>()
    val insights: LiveData<String?> = _insights

    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> = _loading

    private val _lastVideoPath = MutableLiveData<String?>()
    val lastVideoPath: LiveData<String?> = _lastVideoPath

    private val _previewUri = MutableLiveData<Uri?>()
    val previewUri: LiveData<Uri?> = _previewUri



    // Upload video and start polling metrics
    fun uploadAndAnalyze(file: File) {
        viewModelScope.launch {
            try {
                Log.d("VAJRAX_DEBUG", "ViewModel: Starting upload for file=${file.name}")
                _loading.postValue(true)

                val upload = repository.uploadVideo(file)
                Log.d("VAJRAX_DEBUG", "ViewModel: Upload response=$upload")

                _uploadResponse.postValue(upload)

                upload?.let { response ->
                    val sessionId = response.session_id
                    Log.d("VAJRAX_DEBUG", "ViewModel: Upload success, sessionId=$sessionId")

                    // Start polling metrics until analysis is done
                    pollMetrics(sessionId)
                } ?: run {
                    Log.e("VAJRAX_DEBUG", "ViewModel: Upload failed (null response)")
                }

            } catch (e: Exception) {
                Log.e("VAJRAX_DEBUG", "ViewModel: Upload crashed", e)
            } finally {
                _loading.postValue(false)
                Log.d("VAJRAX_DEBUG", "ViewModel: Upload flow finished")
            }
        }
    }


    // Poll backend for metrics until is_done = true
    private fun pollMetrics(sessionId: String) {
        viewModelScope.launch {
            var done = false
            while (!done) {
                val metricsResponse = repository.getMetrics(sessionId)
                _metrics.postValue(metricsResponse)

                if (metricsResponse?.is_done == true) {
                    done = true
                } else {
                    delay(2000) // wait 2s before polling again
                }
            }
        }
    }

    // Fetch AI insights
    fun fetchInsights(sessionId: String, prompt: String = "") {
        viewModelScope.launch {
            val insightsResponse = repository.getInsights(sessionId, prompt)
            _insights.postValue(insightsResponse?.insights)
        }
    }

    fun clearUploadResponse() {
        _uploadResponse.postValue(null)
    }

    fun setLastVideoPath(path: String) {
        _lastVideoPath.postValue(path)
    }

    fun setPreviewUri(uri: Uri) {
        _previewUri.postValue(uri)
    }

}
