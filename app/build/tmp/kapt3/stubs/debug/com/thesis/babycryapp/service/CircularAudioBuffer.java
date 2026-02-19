package com.thesis.babycryapp.service;

import com.thesis.babycryapp.util.AudioConstants;

/**
 * Circular buffer for storing audio frames for the pre-buffer.
 * When a cry is detected, we flush this buffer to capture the onset.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0017\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\u0007J\u0006\u0010\u000b\u001a\u00020\u0003J\u000e\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0007R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2 = {"Lcom/thesis/babycryapp/service/CircularAudioBuffer;", "", "maxFrames", "", "(I)V", "buffer", "Lkotlin/collections/ArrayDeque;", "", "clear", "", "readAll", "size", "write", "frame", "app_debug"})
public final class CircularAudioBuffer {
    private final int maxFrames = 0;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.collections.ArrayDeque<short[]> buffer = null;
    
    public CircularAudioBuffer(int maxFrames) {
        super();
    }
    
    @kotlin.jvm.Synchronized()
    public final synchronized void write(@org.jetbrains.annotations.NotNull()
    short[] frame) {
    }
    
    @kotlin.jvm.Synchronized()
    @org.jetbrains.annotations.NotNull()
    public final synchronized short[] readAll() {
        return null;
    }
    
    @kotlin.jvm.Synchronized()
    public final synchronized void clear() {
    }
    
    @kotlin.jvm.Synchronized()
    public final synchronized int size() {
        return 0;
    }
}