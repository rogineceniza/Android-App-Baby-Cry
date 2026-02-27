package com.thesis.babycryapp.ui.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.thesis.babycryapp.data.repository.RecordingRepository
import com.thesis.babycryapp.service.CryDetectionService
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class MonitoringUiState(
    val serviceState: String = CryDetectionService.STATE_MONITORING,
    val noiseDb: Float = -60f,
    val cryScore: Float = 0f,
    val amplitude: Float = 0f,
    val totalRecordings: Int = 0,
    val uploadedRecordings: Int = 0,
    val isServiceRunning: Boolean = false
)

@HiltViewModel
class MainViewModel @Inject constructor(
    private val repository: RecordingRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(MonitoringUiState())
    val uiState: StateFlow<MonitoringUiState> = _uiState.asStateFlow()

    val serviceState: StateFlow<String> get() = MutableStateFlow(_uiState.value.serviceState)

    init {
        observeCounts()
    }

    private fun observeCounts() {
        viewModelScope.launch {
            repository.getTotalCount().collect { count ->
                _uiState.value = _uiState.value.copy(totalRecordings = count)
            }
        }
        // Use the persistent counter (SharedPreferences) because DB records are deleted
        // after upload, which would make the DB-based count always return 0.
        viewModelScope.launch {
            repository.getUploadedCountPersistent().collect { count ->
                _uiState.value = _uiState.value.copy(uploadedRecordings = count)
            }
        }
    }

    fun updateServiceState(state: String, noiseDb: Float, cryScore: Float = 0f) {
        _uiState.value = _uiState.value.copy(
            serviceState = state,
            noiseDb = noiseDb,
            cryScore = cryScore
        )
    }

    fun updateAmplitude(amplitude: Float) {
        _uiState.value = _uiState.value.copy(amplitude = amplitude)
    }

    fun setServiceRunning(running: Boolean) {
        _uiState.value = _uiState.value.copy(isServiceRunning = running)
    }
}
