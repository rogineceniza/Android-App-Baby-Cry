package com.thesis.babycryapp.service

import android.app.*
import android.content.Context
import android.content.Intent
import android.media.AudioFormat
import android.media.AudioManager
import android.media.AudioRecord
import android.media.MediaRecorder
import android.media.audiofx.AcousticEchoCanceler
import android.os.IBinder
import android.os.PowerManager
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.lifecycle.LifecycleService
import androidx.lifecycle.lifecycleScope
import com.thesis.babycryapp.R
import com.thesis.babycryapp.data.local.RecordingEntity
import com.thesis.babycryapp.data.local.UploadStatus
import com.thesis.babycryapp.data.repository.RecordingRepository
import com.thesis.babycryapp.ui.main.MainActivity
import com.thesis.babycryapp.ui.annotation.AnnotationActivity
import com.thesis.babycryapp.util.AudioConstants
import com.thesis.babycryapp.util.DetectionPrefs
import com.thesis.babycryapp.worker.UploadWorker
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import timber.log.Timber
import java.io.File
import java.util.UUID
import javax.inject.Inject
import kotlin.math.sqrt

@AndroidEntryPoint
class CryDetectionService : LifecycleService() {

    @Inject
    lateinit var repository: RecordingRepository

    // ── Audio ─────────────────────────────────────────────────────────────────
    private var audioRecord: AudioRecord? = null
    private var echoCanceler: AcousticEchoCanceler? = null
    private var monitoringJob: Job? = null
    private var isMonitoring = false
    private lateinit var audioManager: AudioManager

    // ── Pre-buffer ────────────────────────────────────────────────────────────
    // Stores the last PRE_BUFFER_SECONDS of 16 kHz audio so we capture the
    // cry onset when recording starts.
    private val preBuffer = CircularAudioBuffer(AudioConstants.PRE_BUFFER_FRAMES)

    // ── Recording ─────────────────────────────────────────────────────────────
    private var wavWriter: WavWriter? = null
    private var currentRecordingId: String? = null
    private var recordingStartTime = 0L
    private var currentCryScore = 0f

    // ── State machine ─────────────────────────────────────────────────────────
    private enum class State { WARMING_UP, MONITORING, RECORDING }
    private var state = State.WARMING_UP

    // ── Consecutive-window counters ───────────────────────────────────────────
    /**
     * How many consecutive 30ms frames must look like a cry before we start recording.
     * 8 * 30ms = 240ms — requires a sustained cry, not a brief clap/door slam.
     */
    private val CONFIRM_WINDOWS = 8

    /**
     * How many consecutive non-cry frames must pass before we stop recording.
     * 100 * 30ms = 3 seconds of silence ends the recording.
     */
    private val SILENCE_WINDOWS = 100

    // ── Wake lock ─────────────────────────────────────────────────────────────
    private var wakeLock: PowerManager.WakeLock? = null

    companion object {
        const val ACTION_START  = "com.thesis.babycryapp.START_MONITORING"
        const val ACTION_STOP   = "com.thesis.babycryapp.STOP_MONITORING"
        const val ACTION_STATE_CHANGED = "com.thesis.babycryapp.STATE_CHANGED"
        const val EXTRA_STATE        = "state"
        const val EXTRA_NOISE_DB     = "noise_db"
        const val EXTRA_CRY_SCORE    = "cry_score"
        const val EXTRA_AMPLITUDE    = "amplitude"
        const val EXTRA_RECORDING_ID = "recording_id"

        const val STATE_CALIBRATING = "CALIBRATING"
        const val STATE_MONITORING  = "MONITORING"
        const val STATE_RECORDING   = "RECORDING"

        const val CHANNEL_MONITORING  = "cry_monitoring_channel"
        const val CHANNEL_ALERT        = "cry_alert_channel"
        const val CHANNEL_UPLOAD       = "upload_success_channel"
        const val NOTIF_MONITORING     = 1001
        const val NOTIF_CRY_ALERT      = 1002
        const val NOTIF_UPLOAD_SUCCESS = 1003

        /** Post an "Uploaded to Drive" notification from any context. */
        fun showUploadSuccessNotification(context: Context, label: String) {
            val openIntent = android.app.PendingIntent.getActivity(
                context, NOTIF_UPLOAD_SUCCESS,
                android.content.Intent(context, com.thesis.babycryapp.ui.main.MainActivity::class.java),
                android.app.PendingIntent.FLAG_IMMUTABLE or android.app.PendingIntent.FLAG_UPDATE_CURRENT
            )
            val notification = androidx.core.app.NotificationCompat.Builder(context, CHANNEL_UPLOAD)
                .setContentTitle("☁️ Recording Uploaded!")
                .setContentText("\"$label\" was successfully uploaded to Google Drive.")
                .setSmallIcon(com.thesis.babycryapp.R.drawable.ic_recordings)
                .setContentIntent(openIntent)
                .setAutoCancel(true)
                .setPriority(androidx.core.app.NotificationCompat.PRIORITY_DEFAULT)
                .build()
            try {
                androidx.core.app.NotificationManagerCompat.from(context).notify(
                    NOTIF_UPLOAD_SUCCESS, notification
                )
            } catch (e: SecurityException) {
                timber.log.Timber.w("Upload notification permission not granted")
            }
        }

        /** WAV recording sample rate — 16 kHz is standard for speech/cry research */
        const val WAV_SAMPLE_RATE = 16000

        /**
         * Candidate sample rates to try when opening AudioRecord.
         * We prefer 16 kHz directly (no resampling needed).
         */
        private val CANDIDATE_SAMPLE_RATES = intArrayOf(16000, 44100, 22050, 48000)

        // ── Detection thresholds (tuned for Filipino home environments) ─────────
        //
        // Baby cry characteristics:
        //   • Fundamental frequency : 250 – 600 Hz
        //   • Harmonics / formants  : up to ~4000 Hz
        //   • Loudness              : typically 70 – 90 dB SPL (energetic signal)
        //
        // Common Filipino home background noise:
        //   • Electric fans         : 60 – 200 Hz (low ZCR, low RMS)
        //   • TV / radio            : broad spectrum but lower RMS when distant
        //   • Traffic / street      : low-frequency rumble
        //   • Aircon                : broadband hiss (high ZCR but very low RMS)
        //
        // Strategy: require BOTH sufficient loudness AND a ZCR in the cry band.
        //
        // RMS_THRESHOLD: 0.025 (~-32 dBFS)
        //   Quiet fans/AC sit well below this; cries are comfortably above it.
        //
        // ZCR_MIN / ZCR_MAX (at 16 kHz recording):
        //   ZCR is approximately 2 × fundamental / sample_rate per zero-crossing.
        //   0.08 → ~640 Hz lower bound  (excludes fans, hum, deep voices)
        //   0.45 → ~3600 Hz upper bound (excludes high-frequency hiss/static)
        //   Baby cry fundamentals + harmonics fall squarely in this window.

        const val RMS_THRESHOLD = 0.025f   // minimum loudness (~-32 dBFS)
        const val ZCR_MIN      = 0.08f    // ~640 Hz lower bound
        const val ZCR_MAX      = 0.45f    // ~3600 Hz upper bound
    }

    // ─────────────────────────────────────────────────────────────────────────
    // Lifecycle
    // ─────────────────────────────────────────────────────────────────────────

    override fun onCreate() {
        super.onCreate()
        createNotificationChannels()
        acquireWakeLock()
        repairIncompleteRecordings()
        audioManager = getSystemService(Context.AUDIO_SERVICE) as AudioManager
        Timber.d("Service created - Ready for monitoring")
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        super.onStartCommand(intent, flags, startId)
        when (intent?.action) {
            ACTION_STOP -> {
                stopMonitoring()
                stopSelf()
                return START_NOT_STICKY
            }
            else -> {
                startForeground(
                    NOTIF_MONITORING,
                    buildMonitoringNotification("Warming up...", STATE_CALIBRATING)
                )
                startMonitoring()
            }
        }
        return START_STICKY
    }

    // ─────────────────────────────────────────────────────────────────────────
    // Monitoring loop
    // ─────────────────────────────────────────────────────────────────────────

    private fun startMonitoring() {
        if (isMonitoring) return
        isMonitoring = true
        state = State.WARMING_UP
        preBuffer.clear()

        // Load detection thresholds from user-adjustable prefs (Dev Settings)
        val rmsThreshold    = DetectionPrefs.getRmsThreshold(applicationContext)
        val zcrMin          = DetectionPrefs.getZcrMin(applicationContext)
        val zcrMax          = DetectionPrefs.getZcrMax(applicationContext)
        val confirmWindows  = DetectionPrefs.getConfirmWindows(applicationContext)
        val silenceWindows  = DetectionPrefs.getSilenceWindows(applicationContext)
        Timber.d("Detection prefs loaded — RMS=%.4f ZCR=[%.2f,%.2f] confirm=%d silence=%d"
            .format(rmsThreshold, zcrMin, zcrMax, confirmWindows, silenceWindows))

        monitoringJob = lifecycleScope.launch(Dispatchers.IO) {
            try {
                // ── AudioRecord setup ─────────────────────────────────────────
                // IMPORTANT: Use MediaRecorder.AudioSource.MIC — this captures only
                // the physical microphone and does NOT route through system audio.
                // CAMCORDER (previously used) can pick up audio being played by
                // other apps on some devices, causing false triggers.
                // VOICE_RECOGNITION applies noise suppression that crushes cry frequencies.
                val (actualSampleRate, audioRecord) = openAudioRecord()
                if (audioRecord == null) {
                    Timber.e("Could not open AudioRecord at any sample rate — monitoring aborted")
                    broadcastState(STATE_MONITORING, 0f)
                    return@launch
                }
                this@CryDetectionService.audioRecord = audioRecord

                // ── Acoustic Echo Cancellation ────────────────────────────────
                // AEC cancels the phone's own speaker sound out of the microphone
                // signal at the hardware / DSP level.  This means the app will
                // always hear the real outside world correctly, even while music,
                // videos, or other apps are playing through the speaker.
                if (AcousticEchoCanceler.isAvailable()) {
                    val aec = AcousticEchoCanceler.create(audioRecord.audioSessionId)
                    if (aec != null) {
                        aec.enabled = true
                        echoCanceler = aec
                        Timber.d("AcousticEchoCanceler enabled (session ${audioRecord.audioSessionId})")
                    } else {
                        Timber.w("AcousticEchoCanceler.create() returned null — proceeding without AEC")
                    }
                } else {
                    Timber.w("AcousticEchoCanceler not available on this device")
                }

                val recordSampleRate = actualSampleRate

                // Read in ~30 ms frames
                val frameSize = recordSampleRate * 30 / 1000
                audioRecord.startRecording()
                Timber.d("AudioRecord started at $recordSampleRate Hz")

                // ── Resampling ratios ─────────────────────────────────────────
                // For WAV file: downsample from recordSampleRate → WAV_SAMPLE_RATE
                val wavResampleRatio = recordSampleRate.toDouble() / WAV_SAMPLE_RATE.toDouble()

                // ── Warm-up ───────────────────────────────────────────────────
                // Skip the first 2 seconds so the mic stabilises
                var warmupSamplesLeft = recordSampleRate * 2

                var consecutiveCryWindows     = 0
                var consecutiveSilenceWindows = 0
                val localConfirmWindows  = confirmWindows
                val localSilenceWindows  = silenceWindows

                val frame = ShortArray(frameSize)

                while (isMonitoring) {
                    val read = audioRecord.read(frame, 0, frameSize)
                    if (read <= 0) continue

                    val frameSlice = if (read == frameSize) frame else frame.copyOf(read)

                    // ── Broadcast live amplitude for waveform visualizer ───────
                    // Use RMS (not peak) for a smoother, more representative level.
                    // Amplify by 4x so quiet sounds are visible on the visualizer.
                    val rms = calculateRms(frameSlice)
                    
                    // DEBUG: Check if mic is actually picking up audio
                    if (rms > 0.01f) {
                        Timber.v("Mic level: %.4f (Signal OK)".format(rms))
                    } else {
                        Timber.v("Mic level: %.4f (Silence?)".format(rms))
                    }

                    val amplifiedLevel = (rms * 4f).coerceIn(0f, 1f)
                    broadcastAmplitude(amplifiedLevel)

                    // ── Warm-up countdown ─────────────────────────────────────
                    if (warmupSamplesLeft > 0) {
                        warmupSamplesLeft -= read
                        if (warmupSamplesLeft <= 0) {
                            state = State.MONITORING
                            updateMonitoringNotification("👂 Monitoring for baby cry...", STATE_MONITORING)
                            broadcastState(STATE_MONITORING, currentCryScore)
                            Timber.d("Warm-up complete — ML monitoring active")
                        }
                    }

                    // ── Downsample & write to WAV (16 kHz) ───────────────────
                    if (state == State.RECORDING) {
                        val downsampled = resample(frameSlice, wavResampleRatio)
                        wavWriter?.write(downsampled)

                        if (System.currentTimeMillis() - recordingStartTime >
                            AudioConstants.MAX_RECORDING_DURATION_MS) {
                            Timber.w("Max recording duration reached")
                            finalizeCurrentRecording()
                            state = State.MONITORING
                            updateMonitoringNotification("👂 Monitoring for baby cry...", STATE_MONITORING)
                            broadcastState(STATE_MONITORING, currentCryScore)
                        }
                    } else {
                        // Always keep pre-buffer fresh with 16 kHz audio
                        val downsampled = resample(frameSlice, wavResampleRatio)
                        preBuffer.write(downsampled)
                    }

                    // ── Skip detection during warm-up ─────────────────────────
                    if (warmupSamplesLeft > 0) continue

                    // ── Phone audio note ──────────────────────────────────────
                    // AcousticEchoCanceler (set up above) cancels the phone's
                    // own speaker output from the microphone stream at the DSP
                    // level.  We no longer skip detection when phone audio is
                    // active — the mic signal already has the speaker sound
                    // subtracted, so only real external sounds (e.g. a baby crying)
                    // reach the detection logic below.
                    if (audioManager.isMusicActive) {
                        Timber.v("Phone audio active — AEC in effect, detection continues normally")
                    }

                    // ── Heuristic Baby-Cry Detection ──────────────────────────
                    // Uses RMS (loudness) + ZCR (frequency proxy) to distinguish
                    // baby cries from typical Filipino home background noise.
                    // See companion object constants for threshold rationale.
                    val zcr = calculateZeroCrossingRate(frameSlice)

                    val isLoud    = rms > rmsThreshold      // loud enough to be a cry
                    val isCryFreq = zcr in zcrMin..zcrMax   // frequency in cry band

                    val isCry = isLoud && isCryFreq

                    Timber.v("RMS=%.4f (>%.3f?%s)  ZCR=%.3f (%.2f-%.2f?%s) → isCry=%s"
                        .format(rms, rmsThreshold, if (isLoud) "✓" else "✗",
                                zcr, zcrMin, zcrMax, if (isCryFreq) "✓" else "✗",
                                isCry))

                    // Broadcast score for UI (RMS as 0–1 score)
                    val displayScore = (rms * 10).coerceIn(0f, 1f)
                    broadcastScore(displayScore)

                    when (state) {
                        State.MONITORING -> {
                            if (isCry) {
                                consecutiveCryWindows++
                                consecutiveSilenceWindows = 0
                                // Timber.d("CRY window ${consecutiveCryWindows}/${CONFIRM_WINDOWS}")
                                if (consecutiveCryWindows >= localConfirmWindows) {
                                    consecutiveCryWindows = 0
                                    state = State.RECORDING
                                    startNewRecording()
                                    showCryDetectedNotification()
                                    updateMonitoringNotification("🔴 Baby cry detected! Recording...", STATE_RECORDING)
                                    broadcastState(STATE_RECORDING, displayScore)
                                    Timber.d("CRY CONFIRMED — recording started (RMS=%.3f, ZCR=%.3f)".format(rms, zcr))
                                }
                            } else {
                                // Decay logic: don't reset immediately to tolerate brief pauses
                                if (consecutiveCryWindows > 0) consecutiveCryWindows--
                            }
                        }
                        State.RECORDING -> {
                            if (isCry) {
                                consecutiveSilenceWindows = 0
                            } else {
                                consecutiveSilenceWindows++
                                // Timber.d("Silence window ${consecutiveSilenceWindows}/${SILENCE_WINDOWS}")
                                
                                // Enforce stop after silence
                                if (consecutiveSilenceWindows >= localSilenceWindows) {
                                    consecutiveSilenceWindows = 0
                                    consecutiveCryWindows     = 0
                                    val savedId = finalizeCurrentRecording()
                                    state = State.MONITORING
                                    updateMonitoringNotification("👂 Monitoring for baby cry...", STATE_MONITORING)
                                    broadcastState(STATE_MONITORING, displayScore)
                                    savedId?.let { showAnnotationPromptNotification(it) }
                                    Timber.d("Silence confirmed — recording stopped")
                                }
                            }
                        }
                        State.WARMING_UP -> { /* skip */ }
                    }
                }

            } catch (e: Exception) {
                Timber.e(e, "Error in monitoring loop")
            } finally {
                audioRecord?.stop()
                audioRecord?.release()
                audioRecord = null
            }
        }
    }

    private fun calculateZeroCrossingRate(frame: ShortArray): Float {
        if (frame.isEmpty()) return 0f
        var crossings = 0
        for (i in 1 until frame.size) {
            if ((frame[i] >= 0 && frame[i-1] < 0) || (frame[i] < 0 && frame[i-1] >= 0)) {
                crossings++
            }
        }
        return crossings.toFloat() / frame.size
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
    private fun openAudioRecord(): Pair<Int, AudioRecord?> {
        // Build the list: prefer WAV_SAMPLE_RATE (16000), then others
        val ratesToTry = (listOf(WAV_SAMPLE_RATE) + CANDIDATE_SAMPLE_RATES.toList()).distinct()

        for (rate in ratesToTry) {
            try {
                val minBuf = AudioRecord.getMinBufferSize(
                    rate,
                    AudioFormat.CHANNEL_IN_MONO,
                    AudioFormat.ENCODING_PCM_16BIT
                )
                if (minBuf == AudioRecord.ERROR || minBuf == AudioRecord.ERROR_BAD_VALUE) {
                    Timber.w("getMinBufferSize failed for $rate Hz — skipping")
                    continue
                }

                val frameSize = rate * 30 / 1000
                val bufferSize = maxOf(minBuf, frameSize * 8)

                val ar = AudioRecord(
                    // ✅ MIC — physical microphone ONLY; does not capture app audio output
                    MediaRecorder.AudioSource.MIC,
                    rate,
                    AudioFormat.CHANNEL_IN_MONO,
                    AudioFormat.ENCODING_PCM_16BIT,
                    bufferSize
                )

                if (ar.state == AudioRecord.STATE_INITIALIZED) {
                    Timber.d("AudioRecord initialized at $rate Hz (buffer=$bufferSize) using MIC source")
                    return Pair(rate, ar)
                } else {
                    ar.release()
                    Timber.w("AudioRecord not initialized at $rate Hz — trying next rate")
                }
            } catch (e: Exception) {
                Timber.w(e, "Exception opening AudioRecord at $rate Hz")
            }
        }
        return Pair(0, null)
    }

    private fun stopMonitoring() {
        isMonitoring = false
        monitoringJob?.cancel()
        if (wavWriter?.isOpen() == true) finalizeCurrentRecording()
        echoCanceler?.release()
        echoCanceler = null
        Timber.d("Monitoring stopped")
    }

    // ─────────────────────────────────────────────────────────────────────────
    // Resampling helpers
    // ─────────────────────────────────────────────────────────────────────────

    /**
     * Calculate RMS energy of a frame (normalized 0–1).
     */
    private fun calculateRms(frame: ShortArray): Float {
        if (frame.isEmpty()) return 0f
        var sum = 0.0
        for (s in frame) {
            val n = s / 32768.0
            sum += n * n
        }
        return sqrt(sum / frame.size).toFloat()
    }

    /**
     * Resample [src] by [ratio] (src_rate / dst_rate) using linear interpolation.
     * ratio > 1 = downsample, ratio < 1 = upsample.
     */
    private fun resample(src: ShortArray, ratio: Double): ShortArray {
        if (src.isEmpty()) return ShortArray(0)
        val outLen = (src.size / ratio).toInt().coerceAtLeast(1)
        val out = ShortArray(outLen)
        for (i in 0 until outLen) {
            val srcIdx = i * ratio
            val lo = srcIdx.toInt().coerceIn(0, src.size - 1)
            val hi = (lo + 1).coerceIn(0, src.size - 1)
            val frac = srcIdx - lo
            out[i] = (src[lo] * (1.0 - frac) + src[hi] * frac).toInt().toShort()
        }
        return out
    }



    // ─────────────────────────────────────────────────────────────────────────
    // Recording management
    // ─────────────────────────────────────────────────────────────────────────

    private fun startNewRecording() {
        val cryId = UUID.randomUUID().toString()
        currentRecordingId = cryId
        recordingStartTime = System.currentTimeMillis()

        val filePath = repository.generateRecordingFilePath(cryId)
        // WAV file is written at 16,000 Hz (standard for speech/cry research)
        wavWriter = WavWriter(File(filePath), sampleRate = WAV_SAMPLE_RATE)
        wavWriter?.open()

        // Flush pre-buffer (already at 16 kHz) to capture cry onset
        wavWriter?.write(preBuffer.readAll())
        preBuffer.clear()

        Timber.d("Recording started: $cryId  (WAV @ ${WAV_SAMPLE_RATE} Hz)")
    }

    /** Returns the saved cryId, or null if the recording was too short to keep. */
    private fun finalizeCurrentRecording(): String? {
        val cryId = currentRecordingId ?: return null
        val durationSeconds = wavWriter?.close() ?: 0f
        wavWriter = null
        currentRecordingId = null

        if (durationSeconds < 0.5f) {
            try { File(repository.generateRecordingFilePath(cryId)).delete() } catch (_: Exception) {}
            Timber.d("Recording too short (${durationSeconds}s) — discarded")
            return null
        }

        val filePath = repository.generateRecordingFilePath(cryId)
        val file = File(filePath)

        val recording = RecordingEntity(
            cryId              = cryId,
            timestamp          = recordingStartTime,
            durationSeconds    = durationSeconds,
            backgroundNoiseDb  = currentCryScore * 60f - 60f,  // rough dB proxy from score
            filePath           = filePath,
            fileSize           = file.length(),
            uploadStatus       = UploadStatus.PENDING,
            energyThresholdUsed = 0f,
            preBufferSeconds   = AudioConstants.PRE_BUFFER_SECONDS.toFloat(),
            sampleRate         = WAV_SAMPLE_RATE
        )

        lifecycleScope.launch {
            repository.saveRecording(recording)
            Timber.d("Recording saved: $cryId (${durationSeconds}s @ ${WAV_SAMPLE_RATE} Hz)")
            UploadWorker.enqueue(applicationContext)
        }

        return cryId
    }

    private fun repairIncompleteRecordings() {
        lifecycleScope.launch(Dispatchers.IO) {
            repository.getRecordingsDir().listFiles { f -> f.extension == "wav" }?.forEach { file ->
                if (file.length() > 44) WavWriter.repairWavFile(file)
            }
        }
    }

    // ─────────────────────────────────────────────────────────────────────────
    // Notifications
    // ─────────────────────────────────────────────────────────────────────────

    private fun createNotificationChannels() {
        val manager = getSystemService(NotificationManager::class.java)
        manager.createNotificationChannel(
            NotificationChannel(CHANNEL_MONITORING, "Cry Monitoring", NotificationManager.IMPORTANCE_LOW).apply {
                description = "Ongoing baby cry monitoring"
                setShowBadge(false)
            }
        )
        manager.createNotificationChannel(
            NotificationChannel(CHANNEL_ALERT, "Cry Alerts", NotificationManager.IMPORTANCE_HIGH).apply {
                description = "Alerts when a baby cry is detected"
                enableVibration(true)
                setShowBadge(true)
            }
        )
        manager.createNotificationChannel(
            NotificationChannel(CHANNEL_UPLOAD, "Upload Notifications", NotificationManager.IMPORTANCE_DEFAULT).apply {
                description = "Notifies when a recording is successfully uploaded to Google Drive"
                setShowBadge(true)
            }
        )
    }

    private fun buildMonitoringNotification(text: String, state: String): Notification {
        val openAppIntent = PendingIntent.getActivity(
            this, 0,
            Intent(this, MainActivity::class.java),
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        )
        return NotificationCompat.Builder(this, CHANNEL_MONITORING)
            .setContentTitle("BabyCry Research")
            .setContentText(text)
            .setSmallIcon(R.drawable.ic_microphone)
            .setContentIntent(openAppIntent)
            .setOngoing(true)
            .setSilent(true)
            .build()
    }

    private fun updateMonitoringNotification(text: String, state: String) {
        val manager = getSystemService(NotificationManager::class.java)
        manager.notify(NOTIF_MONITORING, buildMonitoringNotification(text, state))
    }

    private fun showCryDetectedNotification() {
        val openAppIntent = PendingIntent.getActivity(
            this, 10,
            Intent(this, MainActivity::class.java),
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        )
        val notification = NotificationCompat.Builder(this, CHANNEL_ALERT)
            .setContentTitle("🔴 Baby Cry Detected!")
            .setContentText("Recording in progress... Tap to open app.")
            .setSmallIcon(R.drawable.ic_microphone)
            .setContentIntent(openAppIntent)
            .setAutoCancel(true)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setVibrate(longArrayOf(0, 300, 100, 300))
            .build()
        try {
            NotificationManagerCompat.from(this).notify(NOTIF_CRY_ALERT, notification)
        } catch (e: SecurityException) {
            Timber.w("Notification permission not granted")
        }
    }

    private fun showAnnotationPromptNotification(cryId: String) {
        val annotateIntent = PendingIntent.getActivity(
            this, cryId.hashCode(),
            Intent(this, AnnotationActivity::class.java).apply {
                putExtra(AnnotationActivity.EXTRA_CRY_ID, cryId)
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
            },
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        )
        val notification = NotificationCompat.Builder(this, CHANNEL_ALERT)
            .setContentTitle("✅ Cry Recording Saved")
            .setContentText("Tap to label this cry and help the research!")
            .setSmallIcon(R.drawable.ic_recordings)
            .setContentIntent(annotateIntent)
            .addAction(R.drawable.ic_recordings, "Label Now", annotateIntent)
            .setAutoCancel(true)
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .build()
        try {
            NotificationManagerCompat.from(this).notify(cryId.hashCode(), notification)
        } catch (e: SecurityException) {
            Timber.w("Notification permission not granted")
        }
    }

    // ─────────────────────────────────────────────────────────────────────────
    // Broadcast
    // ─────────────────────────────────────────────────────────────────────────

    private fun broadcastState(stateStr: String, score: Float) {
        sendBroadcast(Intent(ACTION_STATE_CHANGED).apply {
            putExtra(EXTRA_STATE, stateStr)
            putExtra(EXTRA_NOISE_DB, score)
            putExtra(EXTRA_CRY_SCORE, score)
            currentRecordingId?.let { putExtra(EXTRA_RECORDING_ID, it) }
        })
    }

    private fun broadcastScore(score: Float) {
        // Map internal enum state to the string constant the UI expects
        val stateStr = when (state) {
            State.WARMING_UP -> STATE_CALIBRATING
            State.MONITORING -> STATE_MONITORING
            State.RECORDING  -> STATE_RECORDING
        }
        sendBroadcast(Intent(ACTION_STATE_CHANGED).apply {
            putExtra(EXTRA_STATE, stateStr)
            putExtra(EXTRA_CRY_SCORE, score)
            putExtra(EXTRA_NOISE_DB, score)
        })
    }

    private fun broadcastAmplitude(amplitude: Float) {
        sendBroadcast(Intent(ACTION_STATE_CHANGED).apply {
            putExtra(EXTRA_AMPLITUDE, amplitude)
            // Also include current state so the receiver can update status dot
            val stateStr = when (state) {
                State.WARMING_UP -> STATE_CALIBRATING
                State.MONITORING -> STATE_MONITORING
                State.RECORDING  -> STATE_RECORDING
            }
            putExtra(EXTRA_STATE, stateStr)
        })
    }

    // ─────────────────────────────────────────────────────────────────────────
    // Wake lock
    // ─────────────────────────────────────────────────────────────────────────

    private fun acquireWakeLock() {
        val pm = getSystemService(Context.POWER_SERVICE) as PowerManager
        wakeLock = pm.newWakeLock(
            PowerManager.PARTIAL_WAKE_LOCK,
            "BabyCryApp::MonitoringWakeLock"
        ).apply { acquire() }
    }

    override fun onDestroy() {
        stopMonitoring()
        wakeLock?.release()
        super.onDestroy()
    }

    override fun onBind(intent: Intent): IBinder? {
        super.onBind(intent)
        return null
    }
}
