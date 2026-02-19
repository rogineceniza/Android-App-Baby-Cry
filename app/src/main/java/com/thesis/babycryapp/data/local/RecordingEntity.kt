package com.thesis.babycryapp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.UUID

enum class CryType(val displayName: String) {
    HUNGER("Hunger"),
    SLEEPY("Sleepy"),
    PAIN("Pain"),
    DISCOMFORT("Discomfort"),
    GAS("Gas"),
    UNKNOWN("Unknown")
}

enum class UploadStatus {
    PENDING, UPLOADING, UPLOADED, FAILED
}

@Entity(tableName = "recordings")
data class RecordingEntity(
    @PrimaryKey
    val cryId: String = UUID.randomUUID().toString(),
    val timestamp: Long = System.currentTimeMillis(),
    val durationSeconds: Float = 0f,
    val deviceModel: String = android.os.Build.MODEL,
    val androidVersion: Int = android.os.Build.VERSION.SDK_INT,
    val sampleRate: Int = 0,   // Set at recording time from model's required format
    val backgroundNoiseDb: Float = 0f,
    val filePath: String = "",
    val fileSize: Long = 0L,
    val annotation: CryType? = null,
    val customNote: String? = null,          // Free-text annotation from parent
    val uploadStatus: UploadStatus = UploadStatus.PENDING,
    val driveFileId: String? = null,
    val retryCount: Int = 0,
    val energyThresholdUsed: Float = 0f,
    val preBufferSeconds: Float = 2f
)
