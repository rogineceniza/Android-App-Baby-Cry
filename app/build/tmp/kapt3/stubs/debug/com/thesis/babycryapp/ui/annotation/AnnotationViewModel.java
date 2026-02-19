package com.thesis.babycryapp.ui.annotation;

import androidx.lifecycle.ViewModel;
import com.thesis.babycryapp.data.local.CryType;
import com.thesis.babycryapp.data.local.RecordingEntity;
import com.thesis.babycryapp.data.repository.RecordingRepository;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.StateFlow;
import timber.log.Timber;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@\u00a2\u0006\u0002\u0010\u0010J\u000e\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ(\u0010\u0015\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u000fH\u0086@\u00a2\u0006\u0002\u0010\u0019J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@\u00a2\u0006\u0002\u0010\u0010R\u0016\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001c"}, d2 = {"Lcom/thesis/babycryapp/ui/annotation/AnnotationViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/thesis/babycryapp/data/repository/RecordingRepository;", "(Lcom/thesis/babycryapp/data/repository/RecordingRepository;)V", "_recording", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/thesis/babycryapp/data/local/RecordingEntity;", "recording", "Lkotlinx/coroutines/flow/StateFlow;", "getRecording", "()Lkotlinx/coroutines/flow/StateFlow;", "deleteAfterUpload", "", "cryId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "formatTimestamp", "timestamp", "", "loadRecording", "saveAnnotation", "type", "Lcom/thesis/babycryapp/data/local/CryType;", "customNote", "(Ljava/lang/String;Lcom/thesis/babycryapp/data/local/CryType;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uploadNow", "", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class AnnotationViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.thesis.babycryapp.data.repository.RecordingRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.thesis.babycryapp.data.local.RecordingEntity> _recording = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.thesis.babycryapp.data.local.RecordingEntity> recording = null;
    
    @javax.inject.Inject()
    public AnnotationViewModel(@org.jetbrains.annotations.NotNull()
    com.thesis.babycryapp.data.repository.RecordingRepository repository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.thesis.babycryapp.data.local.RecordingEntity> getRecording() {
        return null;
    }
    
    public final void loadRecording(@org.jetbrains.annotations.NotNull()
    java.lang.String cryId) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object saveAnnotation(@org.jetbrains.annotations.NotNull()
    java.lang.String cryId, @org.jetbrains.annotations.NotNull()
    com.thesis.babycryapp.data.local.CryType type, @org.jetbrains.annotations.Nullable()
    java.lang.String customNote, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object uploadNow(@org.jetbrains.annotations.NotNull()
    java.lang.String cryId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Boolean> $completion) {
        return null;
    }
    
    /**
     * Delete the local WAV file and DB record after a successful upload.
     * Keeps Drive clean (already uploaded) and phone storage free.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object deleteAfterUpload(@org.jetbrains.annotations.NotNull()
    java.lang.String cryId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String formatTimestamp(long timestamp) {
        return null;
    }
}