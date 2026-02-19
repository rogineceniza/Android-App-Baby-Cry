package com.thesis.babycryapp.service

import com.thesis.babycryapp.util.AudioConstants
import kotlin.math.sqrt

/**
 * Circular buffer for storing audio frames for the pre-buffer.
 * When a cry is detected, we flush this buffer to capture the onset.
 */
class CircularAudioBuffer(private val maxFrames: Int) {
    private val buffer = ArrayDeque<ShortArray>()

    @Synchronized
    fun write(frame: ShortArray) {
        buffer.addLast(frame.copyOf())
        while (buffer.size > maxFrames) {
            buffer.removeFirst()
        }
    }

    @Synchronized
    fun readAll(): ShortArray {
        val totalSamples = buffer.sumOf { it.size }
        val result = ShortArray(totalSamples)
        var offset = 0
        for (frame in buffer) {
            frame.copyInto(result, offset)
            offset += frame.size
        }
        return result
    }

    @Synchronized
    fun clear() = buffer.clear()

    @Synchronized
    fun size() = buffer.size
}

/**
 * Core cry detection logic using:
 * 1. Short-time energy threshold
 * 2. Spectral ratio check (optional, 300-2000 Hz band)
 */
class CryDetector(
    private val enableFrequencyCheck: Boolean = true
) {
    enum class DetectionState {
        MONITORING,      // Listening, no cry
        CRY_CANDIDATE,   // Possible cry, confirming
        RECORDING        // Confirmed cry, recording
    }

    // Noise floor estimation (adaptive)
    private var noiseFloorRms = 0.005f
    private var noiseFrameCount = 0
    private var isCalibrating = true
    private val calibrationFrames = AudioConstants.NOISE_CALIBRATION_MS / AudioConstants.FRAME_DURATION_MS

    // State machine
    var state = DetectionState.MONITORING
        private set

    private var cryStartTime = 0L
    private var lastCryTime = 0L
    private var currentThreshold = 0f

    // Callbacks
    var onCryConfirmed: (() -> Unit)? = null
    var onSilenceDetected: (() -> Unit)? = null
    var onCalibrationComplete: ((noiseDb: Float) -> Unit)? = null

    /**
     * Process a single audio frame. Returns true if frame contains cry energy.
     */
    fun processFrame(frame: ShortArray): Boolean {
        val energy = calculateRmsEnergy(frame)
        val now = System.currentTimeMillis()

        // Adaptive noise floor calibration
        if (isCalibrating) {
            updateNoiseFloor(energy)
            noiseFrameCount++
            if (noiseFrameCount >= calibrationFrames) {
                isCalibrating = false
                currentThreshold = noiseFloorRms * AudioConstants.ENERGY_MULTIPLIER
                val noiseDb = 20f * Math.log10(noiseFloorRms.toDouble()).toFloat()
                onCalibrationComplete?.invoke(noiseDb)
            }
            return false
        }

        // Determine if frame has cry energy
        var isCryFrame = energy > currentThreshold

        // Optional: frequency check
        if (isCryFrame && enableFrequencyCheck) {
            val spectralRatio = calculateSpectralRatio(frame)
            isCryFrame = spectralRatio >= AudioConstants.MIN_SPECTRAL_RATIO
        }

        // Update noise floor slowly during monitoring (adaptive)
        if (state == DetectionState.MONITORING && !isCryFrame) {
            updateNoiseFloor(energy)
            currentThreshold = noiseFloorRms * AudioConstants.ENERGY_MULTIPLIER
        }

        // State machine
        when (state) {
            DetectionState.MONITORING -> {
                if (isCryFrame) {
                    cryStartTime = now
                    state = DetectionState.CRY_CANDIDATE
                }
            }
            DetectionState.CRY_CANDIDATE -> {
                if (isCryFrame) {
                    if (now - cryStartTime >= AudioConstants.MIN_CRY_DURATION_MS) {
                        // Confirmed cry!
                        state = DetectionState.RECORDING
                        lastCryTime = now
                        onCryConfirmed?.invoke()
                    }
                } else {
                    // False alarm
                    state = DetectionState.MONITORING
                }
            }
            DetectionState.RECORDING -> {
                if (isCryFrame) {
                    lastCryTime = now
                } else if (now - lastCryTime >= AudioConstants.SILENCE_TIMEOUT_MS) {
                    // Silence detected - stop recording
                    state = DetectionState.MONITORING
                    onSilenceDetected?.invoke()
                }
            }
        }

        return isCryFrame
    }

    /**
     * Calculate RMS (Root Mean Square) energy of a frame.
     * Normalized to [-1, 1] range.
     */
    fun calculateRmsEnergy(frame: ShortArray): Float {
        if (frame.isEmpty()) return 0f
        var sum = 0.0
        for (sample in frame) {
            val normalized = sample / 32768.0
            sum += normalized * normalized
        }
        return sqrt(sum / frame.size).toFloat()
    }

    /**
     * Calculate ratio of energy in 300-2000 Hz band vs total energy.
     * Uses a simplified DFT for the target frequency bins only.
     */
    private fun calculateSpectralRatio(frame: ShortArray): Float {
        val n = frame.size
        if (n == 0) return 0f

        val binLow = AudioConstants.CRY_FREQ_LOW * n / AudioConstants.SAMPLE_RATE
        val binHigh = AudioConstants.CRY_FREQ_HIGH * n / AudioConstants.SAMPLE_RATE

        var bandEnergy = 0.0
        var totalEnergy = 0.0

        // Compute DFT magnitude for each bin
        for (k in 0 until n / 2) {
            var real = 0.0
            var imag = 0.0
            for (i in 0 until n) {
                val angle = 2.0 * Math.PI * k * i / n
                real += frame[i] * Math.cos(angle)
                imag -= frame[i] * Math.sin(angle)
            }
            val magnitude = real * real + imag * imag
            totalEnergy += magnitude
            if (k in binLow..binHigh) {
                bandEnergy += magnitude
            }
        }

        return if (totalEnergy > 0) (bandEnergy / totalEnergy).toFloat() else 0f
    }

    private fun updateNoiseFloor(energy: Float) {
        // Exponential moving average: slow update to track ambient noise
        noiseFloorRms = noiseFloorRms * 0.95f + energy * 0.05f
    }

    fun getCurrentThreshold() = currentThreshold
    fun getNoiseFloorDb() = 20f * Math.log10(noiseFloorRms.toDouble()).toFloat()
    fun isCalibrating() = isCalibrating

    fun reset() {
        state = DetectionState.MONITORING
        cryStartTime = 0L
        lastCryTime = 0L
        isCalibrating = true
        noiseFrameCount = 0
        noiseFloorRms = 0.005f
    }

    fun forceStopRecording() {
        if (state == DetectionState.RECORDING) {
            state = DetectionState.MONITORING
            onSilenceDetected?.invoke()
        }
    }
}
