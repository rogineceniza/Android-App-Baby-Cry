package com.thesis.babycryapp.data.local

import android.content.Context
import android.content.SharedPreferences
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Persistent counter for the total number of recordings successfully uploaded to Google Drive.
 *
 * Because DB records are deleted after upload, we cannot rely on the DB count.
 * This store keeps a cumulative total in SharedPreferences so the count survives
 * both the delete-after-upload and app restarts.
 */
@Singleton
class UploadCountStore @Inject constructor(
    @ApplicationContext private val context: Context
) {
    companion object {
        private const val PREFS_NAME = "upload_count_prefs"
        private const val KEY_TOTAL_UPLOADED = "total_uploaded_count"
    }

    private val prefs: SharedPreferences =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    // Seed from persisted value at startup
    private val _count = MutableStateFlow(prefs.getInt(KEY_TOTAL_UPLOADED, 0))
    val count: StateFlow<Int> = _count.asStateFlow()

    /** Call once after each successful upload to Drive. */
    fun increment() {
        val next = (_count.value + 1).coerceAtLeast(0)
        prefs.edit().putInt(KEY_TOTAL_UPLOADED, next).apply()
        _count.value = next
        Timber.d("UploadCountStore: total uploaded = $next")
    }

    /** Exposed for debugging / test resets only. */
    fun reset() {
        prefs.edit().putInt(KEY_TOTAL_UPLOADED, 0).apply()
        _count.value = 0
    }
}
