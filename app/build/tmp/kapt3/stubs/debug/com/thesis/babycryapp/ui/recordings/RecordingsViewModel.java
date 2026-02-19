package com.thesis.babycryapp.ui.recordings;

import androidx.lifecycle.ViewModel;
import com.thesis.babycryapp.data.local.RecordingEntity;
import com.thesis.babycryapp.data.local.UploadStatus;
import com.thesis.babycryapp.data.repository.RecordingRepository;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bJ\u000e\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bR\u001d\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2 = {"Lcom/thesis/babycryapp/ui/recordings/RecordingsViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/thesis/babycryapp/data/repository/RecordingRepository;", "(Lcom/thesis/babycryapp/data/repository/RecordingRepository;)V", "recordings", "Lkotlinx/coroutines/flow/StateFlow;", "", "Lcom/thesis/babycryapp/data/local/RecordingEntity;", "getRecordings", "()Lkotlinx/coroutines/flow/StateFlow;", "deleteRecording", "", "recording", "uploadRecordingNow", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class RecordingsViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.thesis.babycryapp.data.repository.RecordingRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.thesis.babycryapp.data.local.RecordingEntity>> recordings = null;
    
    @javax.inject.Inject()
    public RecordingsViewModel(@org.jetbrains.annotations.NotNull()
    com.thesis.babycryapp.data.repository.RecordingRepository repository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.thesis.babycryapp.data.local.RecordingEntity>> getRecordings() {
        return null;
    }
    
    public final void deleteRecording(@org.jetbrains.annotations.NotNull()
    com.thesis.babycryapp.data.local.RecordingEntity recording) {
    }
    
    /**
     * Immediately upload recording to Drive (updates status in DB).
     */
    public final void uploadRecordingNow(@org.jetbrains.annotations.NotNull()
    com.thesis.babycryapp.data.local.RecordingEntity recording) {
    }
}