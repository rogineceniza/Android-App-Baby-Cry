package com.thesis.babycryapp.util

object AudioConstants {
    // Audio configuration
    const val SAMPLE_RATE = 16000
    const val CHANNEL_CONFIG = android.media.AudioFormat.CHANNEL_IN_MONO
    const val AUDIO_FORMAT = android.media.AudioFormat.ENCODING_PCM_16BIT
    const val BITS_PER_SAMPLE = 16
    const val NUM_CHANNELS = 1

    // Frame analysis
    const val FRAME_DURATION_MS = 30
    val FRAME_SIZE = SAMPLE_RATE * FRAME_DURATION_MS / 1000  // 480 samples

    // Pre-buffer (circular buffer for capturing cry onset)
    const val PRE_BUFFER_SECONDS = 2
    val PRE_BUFFER_FRAMES = PRE_BUFFER_SECONDS * 1000 / FRAME_DURATION_MS  // ~66 frames

    // Detection thresholds
    const val ENERGY_MULTIPLIER = 8.0f         // threshold = noise_floor * multiplier
    const val MIN_CRY_DURATION_MS = 300        // Minimum duration to confirm cry
    const val SILENCE_TIMEOUT_MS = 8000        // 8s silence = stop recording (allows pauses in cry)
    const val NOISE_CALIBRATION_MS = 3000      // 3s initial calibration period

    // Frequency check (300–2000 Hz is infant cry range)
    const val CRY_FREQ_LOW = 300
    const val CRY_FREQ_HIGH = 2000
    const val MIN_SPECTRAL_RATIO = 0.35f       // Min energy ratio in cry band

    // FFT
    const val FFT_SIZE = 512

    // Recording limits
    const val MAX_RECORDING_DURATION_MS = 60_000L  // Max 60 seconds per recording

    // Notification
    const val NOTIFICATION_CHANNEL_ID = "cry_detection_channel"
    const val NOTIFICATION_ID = 1001

    // WorkManager
    const val UPLOAD_WORK_NAME = "upload_recordings"
    const val MAX_UPLOAD_RETRIES = 5
}
