package com.thesis.babycryapp.util;

import android.content.Context;
import android.content.SharedPreferences;

/**
 * Reads and writes cry-detection tuning parameters to SharedPreferences.
 * Every getter falls back to the compile-time default in [AudioConstants] so
 * the service always has a safe value, even on first run.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u0014J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u000e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0013\u001a\u00020\u0014J\u0016\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u0004J\u0016\u0010!\u001a\u00020\u001e2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u001aJ\u0016\u0010#\u001a\u00020\u001e2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u0006J\u0016\u0010$\u001a\u00020\u001e2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u0004J\u0016\u0010%\u001a\u00020\u001e2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u0006J\u0016\u0010&\u001a\u00020\u001e2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000bX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000bX\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\'"}, d2 = {"Lcom/thesis/babycryapp/util/DetectionPrefs;", "", "()V", "DEFAULT_CONFIRM_WINDOWS", "", "DEFAULT_RMS_THRESHOLD", "", "DEFAULT_SILENCE_WINDOWS", "DEFAULT_ZCR_MAX", "DEFAULT_ZCR_MIN", "KEY_CONFIRM_WINDOWS", "", "KEY_DEV_UNLOCKED", "KEY_RMS_THRESHOLD", "KEY_SILENCE_WINDOWS", "KEY_ZCR_MAX", "KEY_ZCR_MIN", "PREFS_NAME", "getConfirmWindows", "ctx", "Landroid/content/Context;", "getRmsThreshold", "getSilenceWindows", "getZcrMax", "getZcrMin", "isDevUnlocked", "", "prefs", "Landroid/content/SharedPreferences;", "resetToDefaults", "", "setConfirmWindows", "value", "setDevUnlocked", "unlocked", "setRmsThreshold", "setSilenceWindows", "setZcrMax", "setZcrMin", "app_debug"})
public final class DetectionPrefs {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String PREFS_NAME = "detection_prefs";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String KEY_RMS_THRESHOLD = "rms_threshold";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String KEY_ZCR_MIN = "zcr_min";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String KEY_ZCR_MAX = "zcr_max";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String KEY_CONFIRM_WINDOWS = "confirm_windows";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String KEY_SILENCE_WINDOWS = "silence_windows";
    public static final float DEFAULT_RMS_THRESHOLD = 0.025F;
    public static final float DEFAULT_ZCR_MIN = 0.08F;
    public static final float DEFAULT_ZCR_MAX = 0.45F;
    public static final int DEFAULT_CONFIRM_WINDOWS = 8;
    public static final int DEFAULT_SILENCE_WINDOWS = 100;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String KEY_DEV_UNLOCKED = "dev_unlocked";
    @org.jetbrains.annotations.NotNull()
    public static final com.thesis.babycryapp.util.DetectionPrefs INSTANCE = null;
    
    private DetectionPrefs() {
        super();
    }
    
    private final android.content.SharedPreferences prefs(android.content.Context ctx) {
        return null;
    }
    
    public final float getRmsThreshold(@org.jetbrains.annotations.NotNull()
    android.content.Context ctx) {
        return 0.0F;
    }
    
    public final float getZcrMin(@org.jetbrains.annotations.NotNull()
    android.content.Context ctx) {
        return 0.0F;
    }
    
    public final float getZcrMax(@org.jetbrains.annotations.NotNull()
    android.content.Context ctx) {
        return 0.0F;
    }
    
    public final int getConfirmWindows(@org.jetbrains.annotations.NotNull()
    android.content.Context ctx) {
        return 0;
    }
    
    public final int getSilenceWindows(@org.jetbrains.annotations.NotNull()
    android.content.Context ctx) {
        return 0;
    }
    
    public final void setRmsThreshold(@org.jetbrains.annotations.NotNull()
    android.content.Context ctx, float value) {
    }
    
    public final void setZcrMin(@org.jetbrains.annotations.NotNull()
    android.content.Context ctx, float value) {
    }
    
    public final void setZcrMax(@org.jetbrains.annotations.NotNull()
    android.content.Context ctx, float value) {
    }
    
    public final void setConfirmWindows(@org.jetbrains.annotations.NotNull()
    android.content.Context ctx, int value) {
    }
    
    public final void setSilenceWindows(@org.jetbrains.annotations.NotNull()
    android.content.Context ctx, int value) {
    }
    
    /**
     * Clears all saved values so the next read falls back to defaults.
     * It is safe to call this at any time.
     */
    public final void resetToDefaults(@org.jetbrains.annotations.NotNull()
    android.content.Context ctx) {
    }
    
    public final boolean isDevUnlocked(@org.jetbrains.annotations.NotNull()
    android.content.Context ctx) {
        return false;
    }
    
    public final void setDevUnlocked(@org.jetbrains.annotations.NotNull()
    android.content.Context ctx, boolean unlocked) {
    }
}