package com.thesis.babycryapp.ui.main;

import android.Manifest;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.provider.Settings;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.navigation.fragment.NavHostFragment;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.thesis.babycryapp.R;
import com.thesis.babycryapp.data.remote.GoogleDriveHelper;
import com.thesis.babycryapp.databinding.ActivityMainBinding;
import com.thesis.babycryapp.service.CryDetectionService;
import com.thesis.babycryapp.worker.UploadWorker;
import dagger.hilt.android.AndroidEntryPoint;
import timber.log.Timber;
import javax.inject.Inject;

@dagger.hilt.android.AndroidEntryPoint()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0002J\u0012\u0010\u0019\u001a\u00020\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0014J\b\u0010\u001c\u001a\u00020\u0018H\u0014J\b\u0010\u001d\u001a\u00020\u0018H\u0014J\b\u0010\u001e\u001a\u00020\u0018H\u0002J\b\u0010\u001f\u001a\u00020\u0018H\u0002J\b\u0010 \u001a\u00020\u0018H\u0002J\b\u0010!\u001a\u00020\u0018H\u0002J\b\u0010\"\u001a\u00020\u0018H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014\u00a8\u0006#"}, d2 = {"Lcom/thesis/babycryapp/ui/main/MainActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lcom/thesis/babycryapp/databinding/ActivityMainBinding;", "driveHelper", "Lcom/thesis/babycryapp/data/remote/GoogleDriveHelper;", "getDriveHelper", "()Lcom/thesis/babycryapp/data/remote/GoogleDriveHelper;", "setDriveHelper", "(Lcom/thesis/babycryapp/data/remote/GoogleDriveHelper;)V", "permissionLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "", "", "stateReceiver", "Landroid/content/BroadcastReceiver;", "viewModel", "Lcom/thesis/babycryapp/ui/main/MainViewModel;", "getViewModel", "()Lcom/thesis/babycryapp/ui/main/MainViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "checkBatteryOptimizationThenStart", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onPause", "onResume", "reinitializeDrive", "requestPermissionsAndStartMonitoring", "setupNavigation", "showPermissionDeniedDialog", "startMonitoringService", "app_debug"})
public final class MainActivity extends androidx.appcompat.app.AppCompatActivity {
    private com.thesis.babycryapp.databinding.ActivityMainBinding binding;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy viewModel$delegate = null;
    @javax.inject.Inject()
    public com.thesis.babycryapp.data.remote.GoogleDriveHelper driveHelper;
    @org.jetbrains.annotations.NotNull()
    private final android.content.BroadcastReceiver stateReceiver = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.activity.result.ActivityResultLauncher<java.lang.String[]> permissionLauncher = null;
    
    public MainActivity() {
        super();
    }
    
    private final com.thesis.babycryapp.ui.main.MainViewModel getViewModel() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.thesis.babycryapp.data.remote.GoogleDriveHelper getDriveHelper() {
        return null;
    }
    
    public final void setDriveHelper(@org.jetbrains.annotations.NotNull()
    com.thesis.babycryapp.data.remote.GoogleDriveHelper p0) {
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void reinitializeDrive() {
    }
    
    private final void requestPermissionsAndStartMonitoring() {
    }
    
    private final void checkBatteryOptimizationThenStart() {
    }
    
    private final void startMonitoringService() {
    }
    
    private final void setupNavigation() {
    }
    
    private final void showPermissionDeniedDialog() {
    }
    
    @java.lang.Override()
    protected void onResume() {
    }
    
    @java.lang.Override()
    protected void onPause() {
    }
}