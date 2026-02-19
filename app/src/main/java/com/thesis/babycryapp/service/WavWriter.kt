package com.thesis.babycryapp.service

import com.thesis.babycryapp.util.AudioConstants
import timber.log.Timber
import java.io.File
import java.io.FileOutputStream
import java.io.RandomAccessFile
import java.nio.ByteBuffer
import java.nio.ByteOrder

/**
 * Writes mono PCM-16 audio to a WAV file with a correct 44-byte header.
 *
 * @param outputFile  Destination file (created if it does not exist).
 * @param sampleRate  Sample rate to embed in the WAV header (default 16,000 Hz).
 *
 * Crash recovery: if the app is killed mid-recording the header sizes will be
 * zero.  Call [repairWavFile] on startup to retroactively fix any such files.
 */
class WavWriter(
    private val outputFile: File,
    private val sampleRate: Int = AudioConstants.SAMPLE_RATE   // 16,000 Hz default
) {
    private var outputStream: FileOutputStream? = null
    private var dataByteCount = 0L
    private var isOpen = false

    private val numChannels  = AudioConstants.NUM_CHANNELS      // 1 (mono)
    private val bitsPerSample = AudioConstants.BITS_PER_SAMPLE  // 16

    // ── Public API ────────────────────────────────────────────────────────────

    /**
     * Opens the file and writes a placeholder WAV header (sizes = 0).
     * The header is finalized with correct sizes when [close] is called.
     */
    fun open() {
        try {
            outputStream = FileOutputStream(outputFile)
            writePlaceholderHeader()
            isOpen = true
            dataByteCount = 0L
            Timber.d("WavWriter opened: ${outputFile.name}  (${sampleRate} Hz)")
        } catch (e: Exception) {
            Timber.e(e, "Failed to open WavWriter")
            throw e
        }
    }

    /** Appends [samples] (PCM-16, mono) to the file. */
    fun write(samples: ShortArray) {
        if (!isOpen || samples.isEmpty()) return
        try {
            val bytes = ByteArray(samples.size * 2)
            val buffer = ByteBuffer.wrap(bytes).order(ByteOrder.LITTLE_ENDIAN)
            for (sample in samples) buffer.putShort(sample)
            outputStream?.write(bytes)
            dataByteCount += bytes.size
        } catch (e: Exception) {
            Timber.e(e, "Error writing audio data")
        }
    }

    /**
     * Flushes, closes the file, and rewrites the WAV header with correct sizes.
     * @return Duration of the recording in seconds.
     */
    fun close(): Float {
        if (!isOpen) return 0f
        return try {
            outputStream?.flush()
            outputStream?.close()
            outputStream = null
            isOpen = false

            finalizeHeader()

            val bytesPerSecond = sampleRate * numChannels * (bitsPerSample / 8)
            val durationSeconds = dataByteCount.toFloat() / bytesPerSecond
            Timber.d("WavWriter closed: ${outputFile.name}, duration: $durationSeconds s")
            durationSeconds
        } catch (e: Exception) {
            Timber.e(e, "Error closing WavWriter")
            0f
        }
    }

    fun isOpen() = isOpen

    // ── Companion — crash recovery ────────────────────────────────────────────

    companion object {
        /**
         * Repairs a WAV file whose header sizes were never written (e.g. after a crash).
         * Safe to call on any WAV file; a no-op if the file is already valid.
         */
        fun repairWavFile(file: File): Boolean {
            return try {
                val fileSize = file.length()
                if (fileSize < 44) return false

                val dataSize = fileSize - 44
                val raf = RandomAccessFile(file, "rw")

                // RIFF chunk size (offset 4)
                raf.seek(4)
                raf.write(intToLE((fileSize - 8).toInt()))

                // data chunk size (offset 40)
                raf.seek(40)
                raf.write(intToLE(dataSize.toInt()))

                raf.close()
                Timber.d("Repaired WAV: ${file.name}")
                true
            } catch (e: Exception) {
                Timber.e(e, "Failed to repair WAV: ${file.name}")
                false
            }
        }

        private fun intToLE(value: Int): ByteArray =
            ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(value).array()
    }

    // ── Private helpers ───────────────────────────────────────────────────────

    private fun writePlaceholderHeader() {
        outputStream?.write(buildWavHeader(0))
    }

    private fun finalizeHeader() {
        val raf = RandomAccessFile(outputFile, "rw")
        raf.seek(0)
        raf.write(buildWavHeader(dataByteCount.toInt()))
        raf.close()
    }

    /**
     * Builds a standard 44-byte PCM WAV header.
     * @param dataChunkSize  Number of bytes in the audio data chunk.
     */
    private fun buildWavHeader(dataChunkSize: Int): ByteArray {
        val byteRate   = sampleRate * numChannels * bitsPerSample / 8
        val blockAlign = numChannels * bitsPerSample / 8

        return ByteBuffer.allocate(44).order(ByteOrder.LITTLE_ENDIAN).apply {
            // RIFF chunk
            put("RIFF".toByteArray(Charsets.US_ASCII))
            putInt(36 + dataChunkSize)          // total file size - 8
            put("WAVE".toByteArray(Charsets.US_ASCII))

            // fmt sub-chunk
            put("fmt ".toByteArray(Charsets.US_ASCII))
            putInt(16)                          // PCM fmt chunk size
            putShort(1)                         // PCM format
            putShort(numChannels.toShort())
            putInt(sampleRate)
            putInt(byteRate)
            putShort(blockAlign.toShort())
            putShort(bitsPerSample.toShort())

            // data sub-chunk
            put("data".toByteArray(Charsets.US_ASCII))
            putInt(dataChunkSize)
        }.array()
    }
}
