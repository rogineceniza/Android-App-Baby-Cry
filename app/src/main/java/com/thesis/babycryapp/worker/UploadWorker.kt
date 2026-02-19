package com.thesis.babycryapp.worker

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.*
import com.thesis.babycryapp.data.repository.RecordingRepository
import com.thesis.babycryapp.util.AudioConstants
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import timber.log.Timber
import java.util.concurrent.TimeUnit

@HiltWorker
class UploadWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted params: WorkerParameters,
    private val repository: RecordingRepository
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        Timber.d("UploadWorker started")

        val pendingRecordings = repository.getPendingUploads()
        if (pendingRecordings.isEmpty()) {
            Timber.d("No pending uploads")
            return Result.success()
        }

        Timber.d("Found ${pendingRecordings.size} pending uploads")
        var allSucceeded = true

        for (recording in pendingRecordings) {
            if (recording.retryCount >= AudioConstants.MAX_UPLOAD_RETRIES) {
                Timber.w("Max retries reached for: ${recording.cryId}, skipping")
                continue
            }

            val success = repository.uploadRecording(recording)
            if (!success) {
                allSucceeded = false
                Timber.w("Upload failed for: ${recording.cryId} (retry ${recording.retryCount})")
            }
        }

        return if (allSucceeded) {
            Timber.d("All uploads completed successfully")
            Result.success()
        } else {
            Timber.d("Some uploads failed, will retry")
            Result.retry()
        }
    }

    companion object {
        fun enqueue(context: Context) {
            val constraints = Constraints.Builder()
                .setRequiredNetworkType(NetworkType.CONNECTED)
                .build()

            val uploadWork = OneTimeWorkRequestBuilder<UploadWorker>()
                .setConstraints(constraints)
                .setBackoffCriteria(BackoffPolicy.EXPONENTIAL, 1, TimeUnit.MINUTES)
                .build()

            WorkManager.getInstance(context)
                .enqueueUniqueWork(
                    AudioConstants.UPLOAD_WORK_NAME,
                    ExistingWorkPolicy.KEEP,
                    uploadWork
                )
        }

        fun enqueuePeriodicUpload(context: Context) {
            val constraints = Constraints.Builder()
                .setRequiredNetworkType(NetworkType.CONNECTED)
                .setRequiresBatteryNotLow(true)
                .build()

            val periodicWork = PeriodicWorkRequestBuilder<UploadWorker>(15, TimeUnit.MINUTES)
                .setConstraints(constraints)
                .setBackoffCriteria(BackoffPolicy.EXPONENTIAL, 1, TimeUnit.MINUTES)
                .build()

            WorkManager.getInstance(context)
                .enqueueUniquePeriodicWork(
                    "${AudioConstants.UPLOAD_WORK_NAME}_periodic",
                    ExistingPeriodicWorkPolicy.KEEP,
                    periodicWork
                )
        }
    }
}
