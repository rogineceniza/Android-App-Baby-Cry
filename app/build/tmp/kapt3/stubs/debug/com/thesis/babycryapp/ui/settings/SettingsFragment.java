package com.thesis.babycryapp.ui.settings;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SeekBar;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.api.services.drive.DriveScopes;
import com.google.android.gms.common.api.Scope;
import com.thesis.babycryapp.databinding.FragmentSettingsBinding;
import com.thesis.babycryapp.service.CryDetectionService;
import com.thesis.babycryapp.ui.auth.LoginActivity;
import com.thesis.babycryapp.util.DetectionPrefs;
import dagger.hilt.android.AndroidEntryPoint;
import timber.log.Timber;

@dagger.hilt.android.AndroidEntryPoint()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0002J\b\u0010\u0011\u001a\u00020\u000eH\u0002J$\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u000eH\u0016J\u001a\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\b\u0010\u001d\u001a\u00020\u000eH\u0002J\u0010\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0004H\u0002J\u0010\u0010 \u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020!H\u0002J\u0010\u0010\"\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0004H\u0002J\u0010\u0010#\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020!H\u0002J\u0010\u0010$\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020!H\u0002J\u0010\u0010%\u001a\u00020!2\u0006\u0010\u0010\u001a\u00020\u0004H\u0002J\b\u0010&\u001a\u00020\u000eH\u0002J\b\u0010\'\u001a\u00020\u000eH\u0002J\b\u0010(\u001a\u00020\u000eH\u0002J\u0010\u0010)\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0002J\u0010\u0010*\u001a\u00020!2\u0006\u0010\u0010\u001a\u00020\u0004H\u0002J\u0010\u0010+\u001a\u00020!2\u0006\u0010\u0010\u001a\u00020\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\u00068BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006,"}, d2 = {"Lcom/thesis/babycryapp/ui/settings/SettingsFragment;", "Landroidx/fragment/app/Fragment;", "()V", "TAPS_NEEDED", "", "_binding", "Lcom/thesis/babycryapp/databinding/FragmentSettingsBinding;", "binding", "getBinding", "()Lcom/thesis/babycryapp/databinding/FragmentSettingsBinding;", "suppressSave", "", "tapCount", "applyDevVisibility", "", "confirmFromProgress", "p", "loadSlidersFromPrefs", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroyView", "onViewCreated", "view", "performSignOut", "progressFromConfirm", "v", "progressFromRms", "", "progressFromSilence", "progressFromZcrMax", "progressFromZcrMin", "rmsFromProgress", "setupAccountSection", "setupDevSettings", "setupTapToUnlock", "silenceFromProgress", "zcrMaxFromProgress", "zcrMinFromProgress", "app_debug"})
public final class SettingsFragment extends androidx.fragment.app.Fragment {
    @org.jetbrains.annotations.Nullable()
    private com.thesis.babycryapp.databinding.FragmentSettingsBinding _binding;
    private int tapCount = 0;
    private final int TAPS_NEEDED = 7;
    private boolean suppressSave = false;
    
    public SettingsFragment() {
        super();
    }
    
    private final com.thesis.babycryapp.databinding.FragmentSettingsBinding getBinding() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public android.view.View onCreateView(@org.jetbrains.annotations.NotNull()
    android.view.LayoutInflater inflater, @org.jetbrains.annotations.Nullable()
    android.view.ViewGroup container, @org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
        return null;
    }
    
    @java.lang.Override()
    public void onViewCreated(@org.jetbrains.annotations.NotNull()
    android.view.View view, @org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void setupAccountSection() {
    }
    
    private final void performSignOut() {
    }
    
    private final void setupTapToUnlock() {
    }
    
    private final void applyDevVisibility() {
    }
    
    private final void setupDevSettings() {
    }
    
    private final void loadSlidersFromPrefs() {
    }
    
    private final float rmsFromProgress(int p) {
        return 0.0F;
    }
    
    private final int progressFromRms(float v) {
        return 0;
    }
    
    private final float zcrMinFromProgress(int p) {
        return 0.0F;
    }
    
    private final int progressFromZcrMin(float v) {
        return 0;
    }
    
    private final float zcrMaxFromProgress(int p) {
        return 0.0F;
    }
    
    private final int progressFromZcrMax(float v) {
        return 0;
    }
    
    private final int confirmFromProgress(int p) {
        return 0;
    }
    
    private final int progressFromConfirm(int v) {
        return 0;
    }
    
    private final int silenceFromProgress(int p) {
        return 0;
    }
    
    private final int progressFromSilence(int v) {
        return 0;
    }
    
    @java.lang.Override()
    public void onDestroyView() {
    }
}