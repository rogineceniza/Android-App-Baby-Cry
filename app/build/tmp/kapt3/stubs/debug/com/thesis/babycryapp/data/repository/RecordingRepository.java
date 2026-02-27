package com.thesis.babycryapp.data.repository;

import android.content.Context;
import com.google.gson.Gson;
import com.thesis.babycryapp.data.local.CryType;
import com.thesis.babycryapp.data.local.RecordingDao;
import com.thesis.babycryapp.data.local.RecordingEntity;
import com.thesis.babycryapp.data.local.UploadCountStore;
import com.thesis.babycryapp.data.local.UploadStatus;
import com.thesis.babycryapp.data.remote.GoogleDriveHelper;
import com.thesis.babycryapp.service.CryDetectionService;
import dagger.hilt.android.qualifiers.ApplicationContext;
import kotlinx.coroutines.flow.Flow;
import timber.log.Timber;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.*;
import javax.inject.Inject;
import javax.inject.Singleton;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0010H\u0086@\u00a2\u0006\u0002\u0010\u0013J\u000e\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000eJ\u0012\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00180\u0017J\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00100\u0018H\u0086@\u00a2\u0006\u0002\u0010\u001aJ\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0015\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u0010\u001cJ\u0006\u0010\u001d\u001a\u00020\u001eJ\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u0017J\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u0017J\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020 0#J\u0016\u0010$\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0010H\u0086@\u00a2\u0006\u0002\u0010\u0013J*\u0010%\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020\'2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u000eH\u0086@\u00a2\u0006\u0002\u0010)J\u0016\u0010*\u001a\u00020+2\u0006\u0010\u000f\u001a\u00020\u0010H\u0086@\u00a2\u0006\u0002\u0010\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006,"}, d2 = {"Lcom/thesis/babycryapp/data/repository/RecordingRepository;", "", "context", "Landroid/content/Context;", "recordingDao", "Lcom/thesis/babycryapp/data/local/RecordingDao;", "driveHelper", "Lcom/thesis/babycryapp/data/remote/GoogleDriveHelper;", "gson", "Lcom/google/gson/Gson;", "uploadCountStore", "Lcom/thesis/babycryapp/data/local/UploadCountStore;", "(Landroid/content/Context;Lcom/thesis/babycryapp/data/local/RecordingDao;Lcom/thesis/babycryapp/data/remote/GoogleDriveHelper;Lcom/google/gson/Gson;Lcom/thesis/babycryapp/data/local/UploadCountStore;)V", "buildMetadataJson", "", "recording", "Lcom/thesis/babycryapp/data/local/RecordingEntity;", "deleteRecording", "", "(Lcom/thesis/babycryapp/data/local/RecordingEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateRecordingFilePath", "cryId", "getAllRecordings", "Lkotlinx/coroutines/flow/Flow;", "", "getPendingUploads", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRecordingById", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRecordingsDir", "Ljava/io/File;", "getTotalCount", "", "getUploadedCount", "getUploadedCountPersistent", "Lkotlinx/coroutines/flow/StateFlow;", "saveRecording", "updateAnnotation", "annotation", "Lcom/thesis/babycryapp/data/local/CryType;", "customNote", "(Ljava/lang/String;Lcom/thesis/babycryapp/data/local/CryType;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uploadRecording", "", "app_debug"})
public final class RecordingRepository {
    @org.jetbrains.annotations.NotNull()
    private final android.content.Context context = null;
    @org.jetbrains.annotations.NotNull()
    private final com.thesis.babycryapp.data.local.RecordingDao recordingDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.thesis.babycryapp.data.remote.GoogleDriveHelper driveHelper = null;
    @org.jetbrains.annotations.NotNull()
    private final com.google.gson.Gson gson = null;
    @org.jetbrains.annotations.NotNull()
    private final com.thesis.babycryapp.data.local.UploadCountStore uploadCountStore = null;
    
    @javax.inject.Inject()
    public RecordingRepository(@dagger.hilt.android.qualifiers.ApplicationContext()
    @org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    com.thesis.babycryapp.data.local.RecordingDao recordingDao, @org.jetbrains.annotations.NotNull()
    com.thesis.babycryapp.data.remote.GoogleDriveHelper driveHelper, @org.jetbrains.annotations.NotNull()
    com.google.gson.Gson gson, @org.jetbrains.annotations.NotNull()
    com.thesis.babycryapp.data.local.UploadCountStore uploadCountStore) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.thesis.babycryapp.data.local.RecordingEntity>> getAllRecordings() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.lang.Integer> getTotalCount() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.lang.Integer> getUploadedCount() {
        return null;
    }
    
    /**
     * Persistent count of recordings uploaded to Drive (survives auto-delete).
     */
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Integer> getUploadedCountPersistent() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object saveRecording(@org.jetbrains.annotations.NotNull()
    com.thesis.babycryapp.data.local.RecordingEntity recording, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updateAnnotation(@org.jetbrains.annotations.NotNull()
    java.lang.String cryId, @org.jetbrains.annotations.NotNull()
    com.thesis.babycryapp.data.local.CryType annotation, @org.jetbrains.annotations.Nullable()
    java.lang.String customNote, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getRecordingById(@org.jetbrains.annotations.NotNull()
    java.lang.String cryId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.thesis.babycryapp.data.local.RecordingEntity> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object deleteRecording(@org.jetbrains.annotations.NotNull()
    com.thesis.babycryapp.data.local.RecordingEntity recording, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getPendingUploads(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.thesis.babycryapp.data.local.RecordingEntity>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object uploadRecording(@org.jetbrains.annotations.NotNull()
    com.thesis.babycryapp.data.local.RecordingEntity recording, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Boolean> $completion) {
        return null;
    }
    
    private final java.lang.String buildMetadataJson(com.thesis.babycryapp.data.local.RecordingEntity recording) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.io.File getRecordingsDir() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String generateRecordingFilePath(@org.jetbrains.annotations.NotNull()
    java.lang.String cryId) {
        return null;
    }
}