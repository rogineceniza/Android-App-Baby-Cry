package com.thesis.babycryapp.service;

import com.thesis.babycryapp.util.AudioConstants;
import timber.log.Timber;
import java.io.File;
import java.io.FileOutputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/**
 * Writes mono PCM-16 audio to a WAV file with a correct 44-byte header.
 *
 * @param outputFile  Destination file (created if it does not exist).
 * @param sampleRate  Sample rate to embed in the WAV header (default 16,000 Hz).
 *
 * Crash recovery: if the app is killed mid-recording the header sizes will be
 * zero.  Call [repairWavFile] on startup to retroactively fix any such files.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0017\n\u0002\b\u0003\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005H\u0002J\u0006\u0010\u0012\u001a\u00020\u0013J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\u0016\u001a\u00020\u0015J\u000e\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0019J\b\u0010\u001a\u001a\u00020\u0015H\u0002R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001c"}, d2 = {"Lcom/thesis/babycryapp/service/WavWriter;", "", "outputFile", "Ljava/io/File;", "sampleRate", "", "(Ljava/io/File;I)V", "bitsPerSample", "dataByteCount", "", "isOpen", "", "numChannels", "outputStream", "Ljava/io/FileOutputStream;", "buildWavHeader", "", "dataChunkSize", "close", "", "finalizeHeader", "", "open", "write", "samples", "", "writePlaceholderHeader", "Companion", "app_debug"})
public final class WavWriter {
    @org.jetbrains.annotations.NotNull()
    private final java.io.File outputFile = null;
    private final int sampleRate = 0;
    @org.jetbrains.annotations.Nullable()
    private java.io.FileOutputStream outputStream;
    private long dataByteCount = 0L;
    private boolean isOpen = false;
    private final int numChannels = 1;
    private final int bitsPerSample = 16;
    @org.jetbrains.annotations.NotNull()
    public static final com.thesis.babycryapp.service.WavWriter.Companion Companion = null;
    
    public WavWriter(@org.jetbrains.annotations.NotNull()
    java.io.File outputFile, int sampleRate) {
        super();
    }
    
    /**
     * Opens the file and writes a placeholder WAV header (sizes = 0).
     * The header is finalized with correct sizes when [close] is called.
     */
    public final void open() {
    }
    
    /**
     * Appends [samples] (PCM-16, mono) to the file.
     */
    public final void write(@org.jetbrains.annotations.NotNull()
    short[] samples) {
    }
    
    /**
     * Flushes, closes the file, and rewrites the WAV header with correct sizes.
     * @return Duration of the recording in seconds.
     */
    public final float close() {
        return 0.0F;
    }
    
    public final boolean isOpen() {
        return false;
    }
    
    private final void writePlaceholderHeader() {
    }
    
    private final void finalizeHeader() {
    }
    
    /**
     * Builds a standard 44-byte PCM WAV header.
     * @param dataChunkSize  Number of bytes in the audio data chunk.
     */
    private final byte[] buildWavHeader(int dataChunkSize) {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n\u00a8\u0006\u000b"}, d2 = {"Lcom/thesis/babycryapp/service/WavWriter$Companion;", "", "()V", "intToLE", "", "value", "", "repairWavFile", "", "file", "Ljava/io/File;", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        /**
         * Repairs a WAV file whose header sizes were never written (e.g. after a crash).
         * Safe to call on any WAV file; a no-op if the file is already valid.
         */
        public final boolean repairWavFile(@org.jetbrains.annotations.NotNull()
        java.io.File file) {
            return false;
        }
        
        private final byte[] intToLE(int value) {
            return null;
        }
    }
}