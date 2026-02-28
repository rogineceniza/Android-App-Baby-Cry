package com.thesis.babycryapp.util

import android.content.Context
import android.content.SharedPreferences

/**
 * Reads and writes cry-detection tuning parameters to SharedPreferences.
 * Every getter falls back to the compile-time default in [AudioConstants] so
 * the service always has a safe value, even on first run.
 */
object DetectionPrefs {

    private const val PREFS_NAME = "detection_prefs"

    // ── Keys ───────────────────────────────────────────────────────────────────
    const val KEY_RMS_THRESHOLD      = "rms_threshold"
    const val KEY_ZCR_MIN            = "zcr_min"
    const val KEY_ZCR_MAX            = "zcr_max"
    const val KEY_CONFIRM_WINDOWS    = "confirm_windows"
    const val KEY_SILENCE_WINDOWS    = "silence_windows"

    // ── Defaults (mirror public constants in CryDetectionService companion) ────
    const val DEFAULT_RMS_THRESHOLD   = 0.025f
    const val DEFAULT_ZCR_MIN         = 0.08f
    const val DEFAULT_ZCR_MAX         = 0.45f
    const val DEFAULT_CONFIRM_WINDOWS = 8
    const val DEFAULT_SILENCE_WINDOWS = 100

    // ─────────────────────────────────────────────────────────────────────────
    // Helpers
    // ─────────────────────────────────────────────────────────────────────────

    private fun prefs(ctx: Context): SharedPreferences =
        ctx.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    // ── Getters ───────────────────────────────────────────────────────────────

    fun getRmsThreshold(ctx: Context): Float =
        prefs(ctx).getFloat(KEY_RMS_THRESHOLD, DEFAULT_RMS_THRESHOLD)

    fun getZcrMin(ctx: Context): Float =
        prefs(ctx).getFloat(KEY_ZCR_MIN, DEFAULT_ZCR_MIN)

    fun getZcrMax(ctx: Context): Float =
        prefs(ctx).getFloat(KEY_ZCR_MAX, DEFAULT_ZCR_MAX)

    fun getConfirmWindows(ctx: Context): Int =
        prefs(ctx).getInt(KEY_CONFIRM_WINDOWS, DEFAULT_CONFIRM_WINDOWS)

    fun getSilenceWindows(ctx: Context): Int =
        prefs(ctx).getInt(KEY_SILENCE_WINDOWS, DEFAULT_SILENCE_WINDOWS)

    // ── Setters ───────────────────────────────────────────────────────────────

    fun setRmsThreshold(ctx: Context, value: Float) =
        prefs(ctx).edit().putFloat(KEY_RMS_THRESHOLD, value).apply()

    fun setZcrMin(ctx: Context, value: Float) =
        prefs(ctx).edit().putFloat(KEY_ZCR_MIN, value).apply()

    fun setZcrMax(ctx: Context, value: Float) =
        prefs(ctx).edit().putFloat(KEY_ZCR_MAX, value).apply()

    fun setConfirmWindows(ctx: Context, value: Int) =
        prefs(ctx).edit().putInt(KEY_CONFIRM_WINDOWS, value).apply()

    fun setSilenceWindows(ctx: Context, value: Int) =
        prefs(ctx).edit().putInt(KEY_SILENCE_WINDOWS, value).apply()

    // ── Reset ─────────────────────────────────────────────────────────────────

    /**
     * Clears all saved values so the next read falls back to defaults.
     * It is safe to call this at any time.
     */
    fun resetToDefaults(ctx: Context) =
        prefs(ctx).edit().clear().apply()

    // ── Developer unlock ──────────────────────────────────────────────────────

    private const val KEY_DEV_UNLOCKED = "dev_unlocked"

    fun isDevUnlocked(ctx: Context): Boolean =
        prefs(ctx).getBoolean(KEY_DEV_UNLOCKED, false)

    fun setDevUnlocked(ctx: Context, unlocked: Boolean) =
        prefs(ctx).edit().putBoolean(KEY_DEV_UNLOCKED, unlocked).apply()
}
