package com.thesis.babycryapp.ui.recordings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.thesis.babycryapp.data.local.RecordingEntity
import com.thesis.babycryapp.data.local.UploadStatus
import com.thesis.babycryapp.data.repository.RecordingRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RecordingsViewModel @Inject constructor(
    private val repository: RecordingRepository
) : ViewModel() {

    val recordings: StateFlow<List<RecordingEntity>> = repository.getAllRecordings()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun deleteRecording(recording: RecordingEntity) {
        viewModelScope.launch {
            repository.deleteRecording(recording)
        }
    }

    /**
     * Immediately upload recording to Drive (updates status in DB).
     */
    fun uploadRecordingNow(recording: RecordingEntity) {
        viewModelScope.launch {
            // Set status to UPLOADING so UI reflects it immediately
            // (Assumes repository.uploadRecording handles final success/failure status update)
            repository.uploadRecording(recording)
        }
    }
}
