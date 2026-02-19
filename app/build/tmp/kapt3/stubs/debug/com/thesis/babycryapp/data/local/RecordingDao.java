package com.thesis.babycryapp.data.local;

import androidx.room.*;
import kotlinx.coroutines.flow.Flow;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\bH\u00a7@\u00a2\u0006\u0002\u0010\tJ\u0014\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\f0\u000bH\'J\u0018\u0010\r\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u00a7@\u00a2\u0006\u0002\u0010\u0010J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u00a7@\u00a2\u0006\u0002\u0010\tJ\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\fH\u00a7@\u00a2\u0006\u0002\u0010\tJ\u000e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u000bH\'J\u000e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u000bH\'J\u0016\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH\u00a7@\u00a2\u0006\u0002\u0010\u0010J\u0016\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J(\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000fH\u00a7@\u00a2\u0006\u0002\u0010\u001cJ(\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u000fH\u00a7@\u00a2\u0006\u0002\u0010!J\u001e\u0010\"\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001fH\u00a7@\u00a2\u0006\u0002\u0010#\u00a8\u0006$"}, d2 = {"Lcom/thesis/babycryapp/data/local/RecordingDao;", "", "delete", "", "recording", "Lcom/thesis/babycryapp/data/local/RecordingEntity;", "(Lcom/thesis/babycryapp/data/local/RecordingEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteUploadedLocalFiles", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllRecordings", "Lkotlinx/coroutines/flow/Flow;", "", "getById", "id", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLatestUnannotated", "getPendingUploads", "getTotalCount", "getUploadedCount", "incrementRetryCount", "insert", "update", "updateAnnotation", "annotation", "Lcom/thesis/babycryapp/data/local/CryType;", "customNote", "(Ljava/lang/String;Lcom/thesis/babycryapp/data/local/CryType;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateUploadStatus", "status", "Lcom/thesis/babycryapp/data/local/UploadStatus;", "fileId", "(Ljava/lang/String;Lcom/thesis/babycryapp/data/local/UploadStatus;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateUploadStatusOnly", "(Ljava/lang/String;Lcom/thesis/babycryapp/data/local/UploadStatus;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
@androidx.room.Dao()
public abstract interface RecordingDao {
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insert(@org.jetbrains.annotations.NotNull()
    com.thesis.babycryapp.data.local.RecordingEntity recording, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Update()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object update(@org.jetbrains.annotations.NotNull()
    com.thesis.babycryapp.data.local.RecordingEntity recording, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Delete()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object delete(@org.jetbrains.annotations.NotNull()
    com.thesis.babycryapp.data.local.RecordingEntity recording, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM recordings ORDER BY timestamp DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.thesis.babycryapp.data.local.RecordingEntity>> getAllRecordings();
    
    @androidx.room.Query(value = "SELECT * FROM recordings WHERE uploadStatus = \'PENDING\' OR uploadStatus = \'FAILED\' ORDER BY timestamp ASC")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getPendingUploads(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.thesis.babycryapp.data.local.RecordingEntity>> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM recordings WHERE cryId = :id")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getById(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.thesis.babycryapp.data.local.RecordingEntity> $completion);
    
    @androidx.room.Query(value = "UPDATE recordings SET uploadStatus = :status, driveFileId = :fileId WHERE cryId = :id")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateUploadStatus(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    com.thesis.babycryapp.data.local.UploadStatus status, @org.jetbrains.annotations.Nullable()
    java.lang.String fileId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "UPDATE recordings SET uploadStatus = :status WHERE cryId = :id")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateUploadStatusOnly(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    com.thesis.babycryapp.data.local.UploadStatus status, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "UPDATE recordings SET retryCount = retryCount + 1 WHERE cryId = :id")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object incrementRetryCount(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "UPDATE recordings SET annotation = :annotation, customNote = :customNote WHERE cryId = :id")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateAnnotation(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    com.thesis.babycryapp.data.local.CryType annotation, @org.jetbrains.annotations.Nullable()
    java.lang.String customNote, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT COUNT(*) FROM recordings")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.lang.Integer> getTotalCount();
    
    @androidx.room.Query(value = "SELECT COUNT(*) FROM recordings WHERE uploadStatus = \'UPLOADED\'")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.lang.Integer> getUploadedCount();
    
    @androidx.room.Query(value = "SELECT * FROM recordings WHERE annotation IS NULL ORDER BY timestamp DESC LIMIT 1")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getLatestUnannotated(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.thesis.babycryapp.data.local.RecordingEntity> $completion);
    
    @androidx.room.Query(value = "DELETE FROM recordings WHERE uploadStatus = \'UPLOADED\' AND filePath IS NOT NULL")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteUploadedLocalFiles(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
}