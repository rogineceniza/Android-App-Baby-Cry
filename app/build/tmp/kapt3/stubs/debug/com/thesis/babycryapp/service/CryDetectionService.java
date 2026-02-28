package com.thesis.babycryapp.service;

import android.app.*;
import android.content.Context;
import android.content.Intent;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioRecord;
import android.media.MediaRecorder;
import android.media.audiofx.AcousticEchoCanceler;
import android.os.IBinder;
import android.os.PowerManager;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.lifecycle.LifecycleService;
import com.thesis.babycryapp.R;
import com.thesis.babycryapp.data.local.RecordingEntity;
import com.thesis.babycryapp.data.local.UploadStatus;
import com.thesis.babycryapp.data.repository.RecordingRepository;
import com.thesis.babycryapp.ui.main.MainActivity;
import com.thesis.babycryapp.ui.annotation.AnnotationActivity;
import com.thesis.babycryapp.util.AudioConstants;
import com.thesis.babycryapp.util.DetectionPrefs;
import com.thesis.babycryapp.worker.UploadWorker;
import dagger.hilt.android.AndroidEntryPoint;
import kotlinx.coroutines.Dispatchers;
import timber.log.Timber;
import java.io.File;
import java.util.UUID;
import javax.inject.Inject;

@dagger.hilt.android.AndroidEntryPoint()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0017\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\n\b\u0007\u0018\u0000 M2\u00020\u0001:\u0002MNB\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010%\u001a\u00020&H\u0002J\u0010\u0010\'\u001a\u00020&2\u0006\u0010(\u001a\u00020\u000bH\u0002J\u0010\u0010)\u001a\u00020&2\u0006\u0010*\u001a\u00020\u000bH\u0002J\u0018\u0010+\u001a\u00020&2\u0006\u0010,\u001a\u00020\r2\u0006\u0010*\u001a\u00020\u000bH\u0002J\u0018\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\rH\u0002J\u0010\u00100\u001a\u00020\u000b2\u0006\u00101\u001a\u000202H\u0002J\u0010\u00103\u001a\u00020\u000b2\u0006\u00101\u001a\u000202H\u0002J\b\u00104\u001a\u00020&H\u0002J\n\u00105\u001a\u0004\u0018\u00010\rH\u0002J\u0012\u00106\u001a\u0004\u0018\u0001072\u0006\u00108\u001a\u000209H\u0016J\b\u0010:\u001a\u00020&H\u0016J\b\u0010;\u001a\u00020&H\u0016J\"\u0010<\u001a\u00020\u00042\b\u00108\u001a\u0004\u0018\u0001092\u0006\u0010=\u001a\u00020\u00042\u0006\u0010>\u001a\u00020\u0004H\u0016J\u0016\u0010?\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\t0@H\u0002J\b\u0010A\u001a\u00020&H\u0002J\u0018\u0010B\u001a\u0002022\u0006\u0010C\u001a\u0002022\u0006\u0010D\u001a\u00020EH\u0002J\u0010\u0010F\u001a\u00020&2\u0006\u0010G\u001a\u00020\rH\u0002J\b\u0010H\u001a\u00020&H\u0002J\b\u0010I\u001a\u00020&H\u0002J\b\u0010J\u001a\u00020&H\u0002J\b\u0010K\u001a\u00020&H\u0002J\u0018\u0010L\u001a\u00020&2\u0006\u0010/\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\rH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001e\u0010\u0018\u001a\u00020\u00198\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010 \u001a\b\u0018\u00010!R\u00020\"X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006O"}, d2 = {"Lcom/thesis/babycryapp/service/CryDetectionService;", "Landroidx/lifecycle/LifecycleService;", "()V", "CONFIRM_WINDOWS", "", "SILENCE_WINDOWS", "audioManager", "Landroid/media/AudioManager;", "audioRecord", "Landroid/media/AudioRecord;", "currentCryScore", "", "currentRecordingId", "", "echoCanceler", "Landroid/media/audiofx/AcousticEchoCanceler;", "isMonitoring", "", "monitoringJob", "Lkotlinx/coroutines/Job;", "preBuffer", "Lcom/thesis/babycryapp/service/CircularAudioBuffer;", "recordingStartTime", "", "repository", "Lcom/thesis/babycryapp/data/repository/RecordingRepository;", "getRepository", "()Lcom/thesis/babycryapp/data/repository/RecordingRepository;", "setRepository", "(Lcom/thesis/babycryapp/data/repository/RecordingRepository;)V", "state", "Lcom/thesis/babycryapp/service/CryDetectionService$State;", "wakeLock", "Landroid/os/PowerManager$WakeLock;", "Landroid/os/PowerManager;", "wavWriter", "Lcom/thesis/babycryapp/service/WavWriter;", "acquireWakeLock", "", "broadcastAmplitude", "amplitude", "broadcastScore", "score", "broadcastState", "stateStr", "buildMonitoringNotification", "Landroid/app/Notification;", "text", "calculateRms", "frame", "", "calculateZeroCrossingRate", "createNotificationChannels", "finalizeCurrentRecording", "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "onCreate", "onDestroy", "onStartCommand", "flags", "startId", "openAudioRecord", "Lkotlin/Pair;", "repairIncompleteRecordings", "resample", "src", "ratio", "", "showAnnotationPromptNotification", "cryId", "showCryDetectedNotification", "startMonitoring", "startNewRecording", "stopMonitoring", "updateMonitoringNotification", "Companion", "State", "app_debug"})
public final class CryDetectionService extends androidx.lifecycle.LifecycleService {
    @javax.inject.Inject()
    public com.thesis.babycryapp.data.repository.RecordingRepository repository;
    @org.jetbrains.annotations.Nullable()
    private android.media.AudioRecord audioRecord;
    @org.jetbrains.annotations.Nullable()
    private android.media.audiofx.AcousticEchoCanceler echoCanceler;
    @org.jetbrains.annotations.Nullable()
    private kotlinx.coroutines.Job monitoringJob;
    private boolean isMonitoring = false;
    private android.media.AudioManager audioManager;
    @org.jetbrains.annotations.NotNull()
    private final com.thesis.babycryapp.service.CircularAudioBuffer preBuffer = null;
    @org.jetbrains.annotations.Nullable()
    private com.thesis.babycryapp.service.WavWriter wavWriter;
    @org.jetbrains.annotations.Nullable()
    private java.lang.String currentRecordingId;
    private long recordingStartTime = 0L;
    private float currentCryScore = 0.0F;
    @org.jetbrains.annotations.NotNull()
    private com.thesis.babycryapp.service.CryDetectionService.State state = com.thesis.babycryapp.service.CryDetectionService.State.WARMING_UP;
    
    /**
     * How many consecutive 30ms frames must look like a cry before we start recording.
     * 8 * 30ms = 240ms — requires a sustained cry, not a brief clap/door slam.
     */
    private final int CONFIRM_WINDOWS = 8;
    
    /**
     * How many consecutive non-cry frames must pass before we stop recording.
     * 100 * 30ms = 3 seconds of silence ends the recording.
     */
    private final int SILENCE_WINDOWS = 100;
    @org.jetbrains.annotations.Nullable()
    private android.os.PowerManager.WakeLock wakeLock;
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ACTION_START = "com.thesis.babycryapp.START_MONITORING";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ACTION_STOP = "com.thesis.babycryapp.STOP_MONITORING";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ACTION_STATE_CHANGED = "com.thesis.babycryapp.STATE_CHANGED";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_STATE = "state";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_NOISE_DB = "noise_db";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_CRY_SCORE = "cry_score";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_AMPLITUDE = "amplitude";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_RECORDING_ID = "recording_id";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String STATE_CALIBRATING = "CALIBRATING";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String STATE_MONITORING = "MONITORING";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String STATE_RECORDING = "RECORDING";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String CHANNEL_MONITORING = "cry_monitoring_channel";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String CHANNEL_ALERT = "cry_alert_channel";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String CHANNEL_UPLOAD = "upload_success_channel";
    public static final int NOTIF_MONITORING = 1001;
    public static final int NOTIF_CRY_ALERT = 1002;
    public static final int NOTIF_UPLOAD_SUCCESS = 1003;
    
    /**
     * WAV recording sample rate — 16 kHz is standard for speech/cry research
     */
    public static final int WAV_SAMPLE_RATE = 16000;
    
    /**
     * Candidate sample rates to try when opening AudioRecord.
     * We prefer 16 kHz directly (no resampling needed).
     */
    @org.jetbrains.annotations.NotNull()
    private static final int[] CANDIDATE_SAMPLE_RATES = {16000, 44100, 22050, 48000};
    public static final float RMS_THRESHOLD = 0.025F;
    public static final float ZCR_MIN = 0.08F;
    public static final float ZCR_MAX = 0.45F;
    @org.jetbrains.annotations.NotNull()
    public static final com.thesis.babycryapp.service.CryDetectionService.Companion Companion = null;
    
    public CryDetectionService() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.thesis.babycryapp.data.repository.RecordingRepository getRepository() {
        return null;
    }
    
    public final void setRepository(@org.jetbrains.annotations.NotNull()
    com.thesis.babycryapp.data.repository.RecordingRepository p0) {
    }
    
    @java.lang.Override()
    public void onCreate() {
    }
    
    @java.lang.Override()
    public int onStartCommand(@org.jetbrains.annotations.Nullable()
    android.content.Intent intent, int flags, int startId) {
        return 0;
    }
    
    private final void startMonitoring() {
    }
    
    private final float calculateZeroCrossingRate(short[] frame) {
        return 0.0F;
    }
    
    /**
     * Try to open an AudioRecord at 16 kHz (preferred), then fall back to other common
     * rates if the hardware doesn't support it.
     *
     * Uses [MediaRecorder.AudioSource.MIC] — the raw physical microphone only.
     * This ensures we do NOT capture audio playback from other apps.
     *
     * @return Pair(actualSampleRate, AudioRecord) or Pair(0, null) on failure.
     */
    private final kotlin.Pair<java.lang.Integer, android.media.AudioRecord> openAudioRecord() {
        return null;
    }
    
    private final void stopMonitoring() {
    }
    
    /**
     * Calculate RMS energy of a frame (normalized 0–1).
     */
    private final float calculateRms(short[] frame) {
        return 0.0F;
    }
    
    /**
     * Resample [src] by [ratio] (src_rate / dst_rate) using linear interpolation.
     * ratio > 1 = downsample, ratio < 1 = upsample.
     */
    private final short[] resample(short[] src, double ratio) {
        return null;
    }
    
    private final void startNewRecording() {
    }
    
    /**
     * Returns the saved cryId, or null if the recording was too short to keep.
     */
    private final java.lang.String finalizeCurrentRecording() {
        return null;
    }
    
    private final void repairIncompleteRecordings() {
    }
    
    private final void createNotificationChannels() {
    }
    
    private final android.app.Notification buildMonitoringNotification(java.lang.String text, java.lang.String state) {
        return null;
    }
    
    private final void updateMonitoringNotification(java.lang.String text, java.lang.String state) {
    }
    
    private final void showCryDetectedNotification() {
    }
    
    private final void showAnnotationPromptNotification(java.lang.String cryId) {
    }
    
    private final void broadcastState(java.lang.String stateStr, float score) {
    }
    
    private final void broadcastScore(float score) {
    }
    
    private final void broadcastAmplitude(float amplitude) {
    }
    
    private final void acquireWakeLock() {
    }
    
    @java.lang.Override()
    public void onDestroy() {
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public android.os.IBinder onBind(@org.jetbrains.annotations.NotNull()
    android.content.Intent intent) {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0012X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0012X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0016X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0016X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\""}, d2 = {"Lcom/thesis/babycryapp/service/CryDetectionService$Companion;", "", "()V", "ACTION_START", "", "ACTION_STATE_CHANGED", "ACTION_STOP", "CANDIDATE_SAMPLE_RATES", "", "CHANNEL_ALERT", "CHANNEL_MONITORING", "CHANNEL_UPLOAD", "EXTRA_AMPLITUDE", "EXTRA_CRY_SCORE", "EXTRA_NOISE_DB", "EXTRA_RECORDING_ID", "EXTRA_STATE", "NOTIF_CRY_ALERT", "", "NOTIF_MONITORING", "NOTIF_UPLOAD_SUCCESS", "RMS_THRESHOLD", "", "STATE_CALIBRATING", "STATE_MONITORING", "STATE_RECORDING", "WAV_SAMPLE_RATE", "ZCR_MAX", "ZCR_MIN", "showUploadSuccessNotification", "", "context", "Landroid/content/Context;", "label", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        /**
         * Post an "Uploaded to Drive" notification from any context.
         */
        public final void showUploadSuccessNotification(@org.jetbrains.annotations.NotNull()
        android.content.Context context, @org.jetbrains.annotations.NotNull()
        java.lang.String label) {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/thesis/babycryapp/service/CryDetectionService$State;", "", "(Ljava/lang/String;I)V", "WARMING_UP", "MONITORING", "RECORDING", "app_debug"})
    static enum State {
        /*public static final*/ WARMING_UP /* = new WARMING_UP() */,
        /*public static final*/ MONITORING /* = new MONITORING() */,
        /*public static final*/ RECORDING /* = new RECORDING() */;
        
        State() {
        }
        
        @org.jetbrains.annotations.NotNull()
        public static kotlin.enums.EnumEntries<com.thesis.babycryapp.service.CryDetectionService.State> getEntries() {
            return null;
        }
    }
}