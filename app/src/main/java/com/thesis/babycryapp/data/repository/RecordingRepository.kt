package com.thesis.babycryapp.data.repository

import android.content.Context
import com.google.gson.Gson
import com.thesis.babycryapp.data.local.CryType
import com.thesis.babycryapp.data.local.RecordingDao
import com.thesis.babycryapp.data.local.RecordingEntity
import com.thesis.babycryapp.data.local.UploadCountStore
import com.thesis.babycryapp.data.local.UploadStatus
import com.thesis.babycryapp.data.remote.GoogleDriveHelper
import com.thesis.babycryapp.service.CryDetectionService
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import timber.log.Timber
import java.io.File
import java.text.SimpleDateFormat
import java.util.*
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class RecordingRepository @Inject constructor(
    @ApplicationContext private val context: Context,
    private val recordingDao: RecordingDao,
    private val driveHelper: GoogleDriveHelper,
    private val gson: Gson,
    private val uploadCountStore: UploadCountStore
) {
    fun getAllRecordings(): Flow<List<RecordingEntity>> = recordingDao.getAllRecordings()

    fun getTotalCount(): Flow<Int> = recordingDao.getTotalCount()

    fun getUploadedCount(): Flow<Int> = recordingDao.getUploadedCount()

    /** Persistent count of recordings uploaded to Drive (survives auto-delete). */
    fun getUploadedCountPersistent(): kotlinx.coroutines.flow.StateFlow<Int> =
        uploadCountStore.count

    suspend fun saveRecording(recording: RecordingEntity) {
        recordingDao.insert(recording)
        Timber.d("Saved recording: ${recording.cryId}")
    }

    suspend fun updateAnnotation(cryId: String, annotation: CryType, customNote: String? = null) {
        recordingDao.updateAnnotation(cryId, annotation, customNote)
    }

    suspend fun getRecordingById(cryId: String): RecordingEntity? {
        return recordingDao.getById(cryId)
    }

    suspend fun deleteRecording(recording: RecordingEntity) {
        // Delete local file safely — don't crash if file is already gone
        try {
            val file = File(recording.filePath)
            if (file.exists()) file.delete()
        } catch (e: Exception) {
            Timber.w(e, "Could not delete file: ${recording.filePath}")
        }
        // Always remove the DB record
        try {
            recordingDao.delete(recording)
        } catch (e: Exception) {
            Timber.e(e, "Failed to delete recording from DB: ${recording.cryId}")
        }
    }

    suspend fun getPendingUploads(): List<RecordingEntity> = recordingDao.getPendingUploads()

    suspend fun uploadRecording(recording: RecordingEntity): Boolean {
        return try {
            recordingDao.updateUploadStatusOnly(recording.cryId, UploadStatus.UPLOADING)

            val folderId = driveHelper.getOrCreateResearchFolder()

            // Upload WAV file
            val wavFile = File(recording.filePath)
            if (!wavFile.exists()) {
                Timber.e("WAV file not found: ${recording.filePath}")
                recordingDao.updateUploadStatusOnly(recording.cryId, UploadStatus.FAILED)
                return false
            }

            // Build a human-readable filename: label_YYYYMMDD_HHmmss
            val labelPart = when {
                recording.customNote?.isNotBlank() == true ->
                    recording.customNote!!.take(20).replace(Regex("[^a-zA-Z0-9_-]"), "_").lowercase()
                recording.annotation != null ->
                    recording.annotation.name.lowercase()   // e.g. "hunger", "sleepy"
                else -> "unlabeled"
            }
            val dateTag = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(Date(recording.timestamp))
            val baseName = "${labelPart}_${dateTag}"

            val wavFileName = "${baseName}.wav"
            val driveFileId = driveHelper.uploadWavFile(folderId, wavFileName, wavFile)

            // Upload metadata JSON
            val metadataJson = buildMetadataJson(recording)
            val jsonFileName = "${baseName}_metadata.json"
            driveHelper.uploadMetadataJson(folderId, jsonFileName, metadataJson)

            // Mark as uploaded
            recordingDao.updateUploadStatus(recording.cryId, UploadStatus.UPLOADED, driveFileId)
            Timber.d("Successfully uploaded: ${recording.cryId}")

            // Increment the persistent upload counter BEFORE auto-deleting the DB record
            uploadCountStore.increment()

            // Build a human-readable label for the notification
            val notifLabel = when {
                recording.customNote?.isNotBlank() == true ->
                    recording.customNote!!
                recording.annotation != null ->
                    recording.annotation.displayName
                else -> "Unlabeled cry"
            }
            CryDetectionService.showUploadSuccessNotification(context, notifLabel)

            // Auto-delete local WAV file + DB record after successful upload.
            // This ensures the recording disappears from the list for ALL upload paths
            // (Label/AnnotationActivity and background UploadWorker).
            try {
                if (wavFile.exists()) wavFile.delete()
                recordingDao.delete(recording)
                Timber.d("Auto-deleted local file and DB record after upload: ${recording.cryId}")
            } catch (e: Exception) {
                Timber.w(e, "Could not fully auto-clean after upload: ${recording.cryId}")
            }

            true
        } catch (e: Exception) {
            Timber.e(e, "Upload failed for: ${recording.cryId}")
            recordingDao.incrementRetryCount(recording.cryId)
            recordingDao.updateUploadStatusOnly(recording.cryId, UploadStatus.FAILED)
            false
        }
    }

    private fun buildMetadataJson(recording: RecordingEntity): String {
        val utcFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US).apply {
            timeZone = TimeZone.getTimeZone("UTC")
        }
        val localFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSXXX", Locale.US)

        val date = Date(recording.timestamp)

        val metadata = mapOf(
            "cry_id" to recording.cryId,
            "timestamp_utc" to utcFormat.format(date),
            "timestamp_local" to localFormat.format(date),
            "duration_seconds" to recording.durationSeconds,
            "device_model" to recording.deviceModel,
            "android_version" to recording.androidVersion,
            "app_version" to "1.0.0",
            "sample_rate" to recording.sampleRate,
            "channels" to 1,
            "bit_depth" to 16,
            "format" to "WAV",
            "background_noise_db" to recording.backgroundNoiseDb,
            "annotation" to (recording.annotation?.name ?: "UNLABELED"),
            "custom_note" to (recording.customNote ?: ""),
            "annotation_confidence" to "parent_labeled",
            "detection_method" to "energy_threshold_with_frequency_check",
            "energy_threshold_used" to recording.energyThresholdUsed,
            "pre_buffer_seconds" to recording.preBufferSeconds,
            "silence_timeout_seconds" to 2.5,
            "dataset" to "Filipino_Infant_Cry_Research_2026"
        )

        return gson.toJson(metadata)
    }

    fun getRecordingsDir(): File {
        val dir = File(context.filesDir, "recordings")
        if (!dir.exists()) dir.mkdirs()
        return dir
    }

    fun generateRecordingFilePath(cryId: String): String {
        return File(getRecordingsDir(), "$cryId.wav").absolutePath
    }
}
