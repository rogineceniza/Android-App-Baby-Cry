package com.thesis.babycryapp.util;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00020\u0004X\u0086D\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\nX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\u00020\u0004X\u0086D\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u000fR\u000e\u0010\u001c\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0017X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006 "}, d2 = {"Lcom/thesis/babycryapp/util/AudioConstants;", "", "()V", "AUDIO_FORMAT", "", "BITS_PER_SAMPLE", "CHANNEL_CONFIG", "CRY_FREQ_HIGH", "CRY_FREQ_LOW", "ENERGY_MULTIPLIER", "", "FFT_SIZE", "FRAME_DURATION_MS", "FRAME_SIZE", "getFRAME_SIZE", "()I", "MAX_RECORDING_DURATION_MS", "", "MAX_UPLOAD_RETRIES", "MIN_CRY_DURATION_MS", "MIN_SPECTRAL_RATIO", "NOISE_CALIBRATION_MS", "NOTIFICATION_CHANNEL_ID", "", "NOTIFICATION_ID", "NUM_CHANNELS", "PRE_BUFFER_FRAMES", "getPRE_BUFFER_FRAMES", "PRE_BUFFER_SECONDS", "SAMPLE_RATE", "SILENCE_TIMEOUT_MS", "UPLOAD_WORK_NAME", "app_debug"})
public final class AudioConstants {
    public static final int SAMPLE_RATE = 16000;
    public static final int CHANNEL_CONFIG = android.media.AudioFormat.CHANNEL_IN_MONO;
    public static final int AUDIO_FORMAT = android.media.AudioFormat.ENCODING_PCM_16BIT;
    public static final int BITS_PER_SAMPLE = 16;
    public static final int NUM_CHANNELS = 1;
    public static final int FRAME_DURATION_MS = 30;
    private static final int FRAME_SIZE = 480;
    public static final int PRE_BUFFER_SECONDS = 2;
    private static final int PRE_BUFFER_FRAMES = 66;
    public static final float ENERGY_MULTIPLIER = 8.0F;
    public static final int MIN_CRY_DURATION_MS = 300;
    public static final int SILENCE_TIMEOUT_MS = 8000;
    public static final int NOISE_CALIBRATION_MS = 3000;
    public static final int CRY_FREQ_LOW = 300;
    public static final int CRY_FREQ_HIGH = 2000;
    public static final float MIN_SPECTRAL_RATIO = 0.35F;
    public static final int FFT_SIZE = 512;
    public static final long MAX_RECORDING_DURATION_MS = 60000L;
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String NOTIFICATION_CHANNEL_ID = "cry_detection_channel";
    public static final int NOTIFICATION_ID = 1001;
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String UPLOAD_WORK_NAME = "upload_recordings";
    public static final int MAX_UPLOAD_RETRIES = 5;
    @org.jetbrains.annotations.NotNull()
    public static final com.thesis.babycryapp.util.AudioConstants INSTANCE = null;
    
    private AudioConstants() {
        super();
    }
    
    public final int getFRAME_SIZE() {
        return 0;
    }
    
    public final int getPRE_BUFFER_FRAMES() {
        return 0;
    }
}