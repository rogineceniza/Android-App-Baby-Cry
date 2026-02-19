package com.thesis.babycryapp.data.local;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import java.util.UUID;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u00ab\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\n\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\u0018J\t\u0010/\u001a\u00020\u0003H\u00c6\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0010H\u00c6\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u00102\u001a\u00020\u0013H\u00c6\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u00104\u001a\u00020\nH\u00c6\u0003J\t\u00105\u001a\u00020\u0007H\u00c6\u0003J\t\u00106\u001a\u00020\u0007H\u00c6\u0003J\t\u00107\u001a\u00020\u0005H\u00c6\u0003J\t\u00108\u001a\u00020\u0007H\u00c6\u0003J\t\u00109\u001a\u00020\u0003H\u00c6\u0003J\t\u0010:\u001a\u00020\nH\u00c6\u0003J\t\u0010;\u001a\u00020\nH\u00c6\u0003J\t\u0010<\u001a\u00020\u0007H\u00c6\u0003J\t\u0010=\u001a\u00020\u0003H\u00c6\u0003J\t\u0010>\u001a\u00020\u0005H\u00c6\u0003J\u00af\u0001\u0010?\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0015\u001a\u00020\n2\b\b\u0002\u0010\u0016\u001a\u00020\u00072\b\b\u0002\u0010\u0017\u001a\u00020\u0007H\u00c6\u0001J\u0013\u0010@\u001a\u00020A2\b\u0010B\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010C\u001a\u00020\nH\u00d6\u0001J\t\u0010D\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\f\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010 R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010 R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001eR\u0011\u0010\u0016\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001eR\u0011\u0010\r\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010 R\u0011\u0010\u000e\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\'\u0010(R\u0011\u0010\u0017\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001eR\u0011\u0010\u0015\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010(R\u0011\u0010\u0012\u001a\u00020\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010.\u00a8\u0006E"}, d2 = {"Lcom/thesis/babycryapp/data/local/RecordingEntity;", "", "cryId", "", "timestamp", "", "durationSeconds", "", "deviceModel", "androidVersion", "", "sampleRate", "backgroundNoiseDb", "filePath", "fileSize", "annotation", "Lcom/thesis/babycryapp/data/local/CryType;", "customNote", "uploadStatus", "Lcom/thesis/babycryapp/data/local/UploadStatus;", "driveFileId", "retryCount", "energyThresholdUsed", "preBufferSeconds", "(Ljava/lang/String;JFLjava/lang/String;IIFLjava/lang/String;JLcom/thesis/babycryapp/data/local/CryType;Ljava/lang/String;Lcom/thesis/babycryapp/data/local/UploadStatus;Ljava/lang/String;IFF)V", "getAndroidVersion", "()I", "getAnnotation", "()Lcom/thesis/babycryapp/data/local/CryType;", "getBackgroundNoiseDb", "()F", "getCryId", "()Ljava/lang/String;", "getCustomNote", "getDeviceModel", "getDriveFileId", "getDurationSeconds", "getEnergyThresholdUsed", "getFilePath", "getFileSize", "()J", "getPreBufferSeconds", "getRetryCount", "getSampleRate", "getTimestamp", "getUploadStatus", "()Lcom/thesis/babycryapp/data/local/UploadStatus;", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"})
@androidx.room.Entity(tableName = "recordings")
public final class RecordingEntity {
    @androidx.room.PrimaryKey()
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String cryId = null;
    private final long timestamp = 0L;
    private final float durationSeconds = 0.0F;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String deviceModel = null;
    private final int androidVersion = 0;
    private final int sampleRate = 0;
    private final float backgroundNoiseDb = 0.0F;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String filePath = null;
    private final long fileSize = 0L;
    @org.jetbrains.annotations.Nullable()
    private final com.thesis.babycryapp.data.local.CryType annotation = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String customNote = null;
    @org.jetbrains.annotations.NotNull()
    private final com.thesis.babycryapp.data.local.UploadStatus uploadStatus = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String driveFileId = null;
    private final int retryCount = 0;
    private final float energyThresholdUsed = 0.0F;
    private final float preBufferSeconds = 0.0F;
    
    public RecordingEntity(@org.jetbrains.annotations.NotNull()
    java.lang.String cryId, long timestamp, float durationSeconds, @org.jetbrains.annotations.NotNull()
    java.lang.String deviceModel, int androidVersion, int sampleRate, float backgroundNoiseDb, @org.jetbrains.annotations.NotNull()
    java.lang.String filePath, long fileSize, @org.jetbrains.annotations.Nullable()
    com.thesis.babycryapp.data.local.CryType annotation, @org.jetbrains.annotations.Nullable()
    java.lang.String customNote, @org.jetbrains.annotations.NotNull()
    com.thesis.babycryapp.data.local.UploadStatus uploadStatus, @org.jetbrains.annotations.Nullable()
    java.lang.String driveFileId, int retryCount, float energyThresholdUsed, float preBufferSeconds) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getCryId() {
        return null;
    }
    
    public final long getTimestamp() {
        return 0L;
    }
    
    public final float getDurationSeconds() {
        return 0.0F;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getDeviceModel() {
        return null;
    }
    
    public final int getAndroidVersion() {
        return 0;
    }
    
    public final int getSampleRate() {
        return 0;
    }
    
    public final float getBackgroundNoiseDb() {
        return 0.0F;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getFilePath() {
        return null;
    }
    
    public final long getFileSize() {
        return 0L;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.thesis.babycryapp.data.local.CryType getAnnotation() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getCustomNote() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.thesis.babycryapp.data.local.UploadStatus getUploadStatus() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getDriveFileId() {
        return null;
    }
    
    public final int getRetryCount() {
        return 0;
    }
    
    public final float getEnergyThresholdUsed() {
        return 0.0F;
    }
    
    public final float getPreBufferSeconds() {
        return 0.0F;
    }
    
    public RecordingEntity() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component1() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.thesis.babycryapp.data.local.CryType component10() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component11() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.thesis.babycryapp.data.local.UploadStatus component12() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component13() {
        return null;
    }
    
    public final int component14() {
        return 0;
    }
    
    public final float component15() {
        return 0.0F;
    }
    
    public final float component16() {
        return 0.0F;
    }
    
    public final long component2() {
        return 0L;
    }
    
    public final float component3() {
        return 0.0F;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component4() {
        return null;
    }
    
    public final int component5() {
        return 0;
    }
    
    public final int component6() {
        return 0;
    }
    
    public final float component7() {
        return 0.0F;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component8() {
        return null;
    }
    
    public final long component9() {
        return 0L;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.thesis.babycryapp.data.local.RecordingEntity copy(@org.jetbrains.annotations.NotNull()
    java.lang.String cryId, long timestamp, float durationSeconds, @org.jetbrains.annotations.NotNull()
    java.lang.String deviceModel, int androidVersion, int sampleRate, float backgroundNoiseDb, @org.jetbrains.annotations.NotNull()
    java.lang.String filePath, long fileSize, @org.jetbrains.annotations.Nullable()
    com.thesis.babycryapp.data.local.CryType annotation, @org.jetbrains.annotations.Nullable()
    java.lang.String customNote, @org.jetbrains.annotations.NotNull()
    com.thesis.babycryapp.data.local.UploadStatus uploadStatus, @org.jetbrains.annotations.Nullable()
    java.lang.String driveFileId, int retryCount, float energyThresholdUsed, float preBufferSeconds) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}