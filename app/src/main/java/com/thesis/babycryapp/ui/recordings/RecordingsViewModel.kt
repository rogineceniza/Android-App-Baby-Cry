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
            try {
                repository.deleteRecording(recording)
            } catch (e: Exception) {
                // Prevent unhandled exceptions from crashing the app
                timber.log.Timber.e(e, "Failed to delete recording: ${recording.cryId}")
            }
        }
    }
}
