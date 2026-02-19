package com.thesis.babycryapp.data.local

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface RecordingDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(recording: RecordingEntity)

    @Update
    suspend fun update(recording: RecordingEntity)

    @Delete
    suspend fun delete(recording: RecordingEntity)

    @Query("SELECT * FROM recordings ORDER BY timestamp DESC")
    fun getAllRecordings(): Flow<List<RecordingEntity>>

    @Query("SELECT * FROM recordings WHERE uploadStatus = 'PENDING' OR uploadStatus = 'FAILED' ORDER BY timestamp ASC")
    suspend fun getPendingUploads(): List<RecordingEntity>

    @Query("SELECT * FROM recordings WHERE cryId = :id")
    suspend fun getById(id: String): RecordingEntity?

    @Query("UPDATE recordings SET uploadStatus = :status, driveFileId = :fileId WHERE cryId = :id")
    suspend fun updateUploadStatus(id: String, status: UploadStatus, fileId: String?)

    @Query("UPDATE recordings SET uploadStatus = :status WHERE cryId = :id")
    suspend fun updateUploadStatusOnly(id: String, status: UploadStatus)

    @Query("UPDATE recordings SET retryCount = retryCount + 1 WHERE cryId = :id")
    suspend fun incrementRetryCount(id: String)

    @Query("UPDATE recordings SET annotation = :annotation, customNote = :customNote WHERE cryId = :id")
    suspend fun updateAnnotation(id: String, annotation: CryType, customNote: String?)

    @Query("SELECT COUNT(*) FROM recordings")
    fun getTotalCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM recordings WHERE uploadStatus = 'UPLOADED'")
    fun getUploadedCount(): Flow<Int>

    @Query("SELECT * FROM recordings WHERE annotation IS NULL ORDER BY timestamp DESC LIMIT 1")
    suspend fun getLatestUnannotated(): RecordingEntity?

    @Query("DELETE FROM recordings WHERE uploadStatus = 'UPLOADED' AND filePath IS NOT NULL")
    suspend fun deleteUploadedLocalFiles(): Int
}
