package com.thesis.babycryapp.ui.annotation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.thesis.babycryapp.data.local.CryType
import com.thesis.babycryapp.data.local.RecordingEntity
import com.thesis.babycryapp.data.repository.RecordingRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import timber.log.Timber
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import javax.inject.Inject

@HiltViewModel
class AnnotationViewModel @Inject constructor(
    private val repository: RecordingRepository
) : ViewModel() {

    private val _recording = MutableStateFlow<RecordingEntity?>(null)
    val recording: StateFlow<RecordingEntity?> = _recording

    fun loadRecording(cryId: String) {
        viewModelScope.launch {
            _recording.value = repository.getRecordingById(cryId)
        }
    }

    // Suspend so caller waits for DB write
    suspend fun saveAnnotation(cryId: String, type: CryType, customNote: String?) {
        repository.updateAnnotation(cryId, type, customNote)
        // Reload to update UI state
        _recording.value = repository.getRecordingById(cryId)
    }

    // Direct upload (bypassing WorkManager queue for immediate feedback)
    suspend fun uploadNow(cryId: String): Boolean {
        // 1. Get fresh copy with latest annotation
        val currentRecording = repository.getRecordingById(cryId) ?: return false

        // 2. Upload
        return try {
            val success = repository.uploadRecording(currentRecording)
            // 3. Update local state
            if (success) {
                _recording.value = repository.getRecordingById(cryId)
            }
            success
        } catch (e: Exception) {
            Timber.e(e, "Upload immediate failed")
            false
        }
    }

    /**
     * Delete the local WAV file and DB record after a successful upload.
     * Keeps Drive clean (already uploaded) and phone storage free.
     */
    suspend fun deleteAfterUpload(cryId: String) {
        val recording = repository.getRecordingById(cryId) ?: return
        repository.deleteRecording(recording)
        _recording.value = null
        Timber.d("Auto-deleted local recording after upload: $cryId")
    }

    fun formatTimestamp(timestamp: Long): String {
        val sdf = SimpleDateFormat("MMM dd, yyyy  hh:mm:ss a", Locale.getDefault())
        return sdf.format(Date(timestamp))
    }
}
