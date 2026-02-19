package com.thesis.babycryapp.ui.annotation;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.thesis.babycryapp.data.local.CryType;
import com.thesis.babycryapp.databinding.ActivityAnnotationBinding;
import com.thesis.babycryapp.ui.main.MainActivity;
import dagger.hilt.android.AndroidEntryPoint;
import timber.log.Timber;
import java.io.File;

@dagger.hilt.android.AndroidEntryPoint()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 (2\u00020\u0001:\u0001(B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\b\u0010\u0017\u001a\u00020\u0014H\u0002J\u0010\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0006H\u0002J\b\u0010\u001a\u001a\u00020\u0014H\u0002J\u0012\u0010\u001b\u001a\u00020\u00142\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0014J\b\u0010\u001e\u001a\u00020\u0014H\u0014J\b\u0010\u001f\u001a\u00020\u0014H\u0002J\b\u0010 \u001a\u00020\u0014H\u0002J\b\u0010!\u001a\u00020\u0014H\u0002J\b\u0010\"\u001a\u00020\u0014H\u0002J\b\u0010#\u001a\u00020\u0014H\u0002J\b\u0010$\u001a\u00020\u0014H\u0002J\u0010\u0010%\u001a\u00020\u00142\u0006\u0010&\u001a\u00020\'H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006)"}, d2 = {"Lcom/thesis/babycryapp/ui/annotation/AnnotationActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lcom/thesis/babycryapp/databinding/ActivityAnnotationBinding;", "cryId", "", "hasLoaded", "", "isPlaying", "labelSelected", "mediaPlayer", "Landroid/media/MediaPlayer;", "viewModel", "Lcom/thesis/babycryapp/ui/annotation/AnnotationViewModel;", "getViewModel", "()Lcom/thesis/babycryapp/ui/annotation/AnnotationViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "highlightSelectedButton", "", "type", "Lcom/thesis/babycryapp/data/local/CryType;", "loadRecordingOnce", "markLabelSelected", "label", "navigateToMain", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "resetCryTypeButtons", "setupAnnotationButtons", "setupCustomDescriptionField", "setupPlayback", "setupToolbar", "setupUploadButton", "togglePlayback", "file", "Ljava/io/File;", "Companion", "app_debug"})
public final class AnnotationActivity extends androidx.appcompat.app.AppCompatActivity {
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_CRY_ID = "cry_id";
    private com.thesis.babycryapp.databinding.ActivityAnnotationBinding binding;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy viewModel$delegate = null;
    @org.jetbrains.annotations.Nullable()
    private android.media.MediaPlayer mediaPlayer;
    private boolean isPlaying = false;
    @org.jetbrains.annotations.NotNull()
    private java.lang.String cryId = "";
    private boolean hasLoaded = false;
    private boolean labelSelected = false;
    @org.jetbrains.annotations.NotNull()
    public static final com.thesis.babycryapp.ui.annotation.AnnotationActivity.Companion Companion = null;
    
    public AnnotationActivity() {
        super();
    }
    
    private final com.thesis.babycryapp.ui.annotation.AnnotationViewModel getViewModel() {
        return null;
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void setupToolbar() {
    }
    
    /**
     * Load recording info exactly once — avoids re-triggering UI on every state update
     */
    private final void loadRecordingOnce() {
    }
    
    private final void setupAnnotationButtons() {
    }
    
    private final void setupCustomDescriptionField() {
    }
    
    private final void resetCryTypeButtons() {
    }
    
    private final void highlightSelectedButton(com.thesis.babycryapp.data.local.CryType type) {
    }
    
    /**
     * Called whenever a valid label is set (type button OR custom text saved).
     * - Shows the green "Labeled: …" banner
     * - Hides the orange warning banner
     * - Enables the Upload button
     */
    private final void markLabelSelected(java.lang.String label) {
    }
    
    private final void setupUploadButton() {
    }
    
    private final void setupPlayback() {
    }
    
    private final void togglePlayback(java.io.File file) {
    }
    
    private final void navigateToMain() {
    }
    
    @java.lang.Override()
    protected void onDestroy() {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2 = {"Lcom/thesis/babycryapp/ui/annotation/AnnotationActivity$Companion;", "", "()V", "EXTRA_CRY_ID", "", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}